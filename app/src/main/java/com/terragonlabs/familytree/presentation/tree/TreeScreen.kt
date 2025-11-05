package com.terragonlabs.familytree.presentation.tree

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.terragonlabs.familytree.domain.model.TreeLayout
import com.terragonlabs.familytree.domain.model.TreeNode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TreeScreen(
    personId: String?,
    viewModel: TreeViewModel = hiltViewModel(),
    onNavigateToPerson: (String) -> Unit,
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var showLayoutMenu by remember { mutableStateOf(false) }

    LaunchedEffect(personId) {
        viewModel.loadTree(personId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Family Tree") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showLayoutMenu = true }) {
                        Icon(Icons.Default.ViewModule, contentDescription = "Change Layout")
                    }
                    IconButton(onClick = { viewModel.resetView() }) {
                        Icon(Icons.Default.CenterFocusStrong, contentDescription = "Reset View")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                uiState.error != null -> {
                    ErrorMessage(
                        message = uiState.error ?: "Unknown error",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                else -> {
                    TreeCanvas(
                        uiState = uiState,
                        onScaleChange = viewModel::updateScale,
                        onOffsetChange = viewModel::updateOffset,
                        onPersonClick = onNavigateToPerson
                    )
                }
            }

            // Zoom controls
            Column(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FloatingActionButton(
                    onClick = { viewModel.updateScale(uiState.scale + 0.2f) },
                    containerColor = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Zoom In")
                }
                FloatingActionButton(
                    onClick = { viewModel.updateScale(uiState.scale - 0.2f) },
                    containerColor = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(Icons.Default.Remove, contentDescription = "Zoom Out")
                }
            }

            // Layout menu
            if (showLayoutMenu) {
                LayoutSelectionDialog(
                    currentLayout = uiState.layout,
                    onLayoutSelected = { layout ->
                        viewModel.changeLayout(layout)
                        showLayoutMenu = false
                    },
                    onDismiss = { showLayoutMenu = false }
                )
            }
        }
    }
}

@Composable
fun TreeCanvas(
    uiState: TreeUiState,
    onScaleChange: (Float) -> Unit,
    onOffsetChange: (Float, Float) -> Unit,
    onPersonClick: (String) -> Unit
) {
    var scale by remember { mutableStateOf(uiState.scale) }
    var offsetX by remember { mutableStateOf(uiState.offsetX) }
    var offsetY by remember { mutableStateOf(uiState.offsetY) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    scale = (scale * zoom).coerceIn(0.5f, 3f)
                    offsetX += pan.x
                    offsetY += pan.y
                    onScaleChange(scale)
                    onOffsetChange(offsetX, offsetY)
                }
            }
    ) {
        Canvas(
            modifier = Modifier.fillMaxSize()
        ) {
            val centerX = size.width / 2
            val centerY = size.height / 2

            // Draw connection lines
            uiState.treeNodes.forEach { node ->
                node.children.forEach { child ->
                    drawLine(
                        color = Color.Gray,
                        start = Offset(
                            centerX + (node.x + offsetX) * scale,
                            centerY + (node.y + offsetY) * scale
                        ),
                        end = Offset(
                            centerX + (child.x + offsetX) * scale,
                            centerY + (child.y + offsetY) * scale
                        ),
                        strokeWidth = 2f * scale
                    )
                }
            }
        }

        // Draw person nodes
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            uiState.treeNodes.forEach { node ->
                PersonNode(
                    node = node,
                    scale = scale,
                    offsetX = offsetX,
                    offsetY = offsetY,
                    onClick = { onPersonClick(node.person.id) }
                )
            }
        }
    }
}

@Composable
fun PersonNode(
    node: TreeNode,
    scale: Float,
    offsetX: Float,
    offsetY: Float,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .offset(
                x = (node.x + offsetX).dp * scale,
                y = (node.y + offsetY).dp * scale
            )
            .width(120.dp * scale)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp * scale)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(24.dp * scale)
                )
            }
            Text(
                text = node.person.fullName,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                maxLines = 2
            )
            Text(
                text = node.person.lifeSpan,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun LayoutSelectionDialog(
    currentLayout: TreeLayout,
    onLayoutSelected: (TreeLayout) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Select Tree Layout") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TreeLayout.values().forEach { layout ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onLayoutSelected(layout) }
                            .padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = layout.name.replace("_", " ").lowercase()
                                .replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.bodyLarge
                        )
                        if (layout == currentLayout) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Selected",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
fun ErrorMessage(message: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Error,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(48.dp)
        )
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error
        )
    }
}
