package com.google.android.gms.internal.measurement;

import com.google.common.base.j;
import com.google.common.util.concurrent.h;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class zzvg implements Runnable {
    private h zza;
    private Executor zzb;

    zzvg(h hVar, Executor executor) {
        this.zza = (h) j.j(hVar);
        this.zzb = (Executor) j.j(executor);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza = null;
        this.zzb = null;
    }

    final /* synthetic */ h zza() {
        return this.zza;
    }

    final /* synthetic */ Executor zzb() {
        return this.zzb;
    }
}
