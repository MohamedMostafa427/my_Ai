package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import com.google.common.base.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zzxg extends p {
    zzxg() {
    }

    @Override // com.google.common.base.p
    public final long read() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}
