package com.google.android.gms.internal.cloudmessaging;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class zzv extends Handler {
    public zzv() {
        Looper.getMainLooper();
    }

    public zzv(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }

    public zzv(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        Looper.getMainLooper();
    }
}
