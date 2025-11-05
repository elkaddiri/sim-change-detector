package com.terragonlabs.familytree.domain.model

data class TreeNode(
    val person: Person,
    val level: Int,
    val x: Float,
    val y: Float,
    val parents: List<TreeNode> = emptyList(),
    val children: List<TreeNode> = emptyList(),
    val spouses: List<Person> = emptyList()
)

enum class TreeLayout {
    ANCESTOR,
    DESCENDANT,
    FAN_CHART,
    HOURGLASS
}

data class TreeSettings(
    val layout: TreeLayout = TreeLayout.ANCESTOR,
    val showPhotos: Boolean = true,
    val showDates: Boolean = true,
    val showSpouses: Boolean = true,
    val maxGenerations: Int = 5
)

data class FamilyTreeData(
    val rootPerson: Person,
    val nodes: List<TreeNode>,
    val relationships: List<Relationship>
)
