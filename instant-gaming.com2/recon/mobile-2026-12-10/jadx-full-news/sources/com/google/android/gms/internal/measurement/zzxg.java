package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import com.google.common.base.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class zzxg extends p {
    zzxg() {
    }

    @Override // com.google.common.base.p
    public final long read() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}
