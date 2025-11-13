package com.example.tp6

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class LogWorker(context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {
        Log.d("WorkManager", "Bonjour depuis WorkManager !")
        return Result.success()
    }
}
