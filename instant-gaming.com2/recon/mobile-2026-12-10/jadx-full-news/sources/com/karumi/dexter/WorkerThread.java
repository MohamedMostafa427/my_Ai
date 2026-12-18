package com.karumi.dexter;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class WorkerThread implements Thread {
    private final Handler handler;
    private boolean wasLooperNull;

    WorkerThread() {
        this.wasLooperNull = false;
        if (Looper.myLooper() == null) {
            this.wasLooperNull = true;
            Looper.prepare();
        }
        this.handler = new Handler();
    }

    @Override // com.karumi.dexter.Thread
    public void execute(Runnable runnable) {
        this.handler.post(runnable);
    }

    @Override // com.karumi.dexter.Thread
    public void loop() {
        if (this.wasLooperNull) {
            Looper.loop();
        }
    }
}
