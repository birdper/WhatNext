package org.birdper.whatnext

import android.app.Application
import org.birdper.whatnext.data.db.AppDatabase
import org.birdper.whatnext.data.db.getDatabaseBuilder
import org.birdper.whatnext.data.db.getRoomDatabase

class WhatNextApp : Application() {
    val database: AppDatabase by lazy {
        val builder = getDatabaseBuilder(this)
        getRoomDatabase(builder)
    }
}