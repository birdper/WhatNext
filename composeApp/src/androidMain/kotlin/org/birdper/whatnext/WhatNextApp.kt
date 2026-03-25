package org.birdper.whatnext

import android.app.Application
import org.birdper.whatnext.db.getDatabaseBuilder
import org.birdper.whatnext.di.AppDatabase
import org.birdper.whatnext.di.getRoomDatabase

class WhatNextApp : Application() {
    val database: AppDatabase by lazy {
        val builder = getDatabaseBuilder(this)
        getRoomDatabase(builder)
    }
}