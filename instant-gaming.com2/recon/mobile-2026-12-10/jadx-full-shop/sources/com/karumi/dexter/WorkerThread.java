package com.karumi.dexter;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
