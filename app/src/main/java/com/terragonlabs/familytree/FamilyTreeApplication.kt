package com.terragonlabs.familytree

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class FamilyTreeApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}
