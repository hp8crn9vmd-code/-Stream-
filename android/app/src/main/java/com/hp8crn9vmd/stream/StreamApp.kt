package com.hp8crn9vmd.stream

import android.app.Application
import com.hp8crn9vmd.stream.dex.ActivationToken
import com.hp8crn9vmd.stream.dex.VdmDesktop

/** Старт процесса: токен активации с ПК должен существовать до первой команды ManualAccessLauncher, экрана для него больше нет. */
class StreamApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // onCreate зовётся в каждом процессе приложения (main, :delegated), флаг VDM-хоста нужен в каждом
        VdmDesktop.loadOptIn(this)
        // current() создаёт токен через синхронный commit(): не на главном потоке
        Thread({
            try {
                ActivationToken(this).current()
            } catch (e: Exception) {
                AppLog.e("токен активации не создан", e)
            }
        }, "activation-token").start()
    }
}
