package com.google.android.gms.internal.measurement;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcl extends Handler {
    public zzcl() {
        Looper.getMainLooper();
    }

    public zzcl(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
