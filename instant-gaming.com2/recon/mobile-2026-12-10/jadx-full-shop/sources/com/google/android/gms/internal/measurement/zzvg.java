package com.google.android.gms.internal.measurement;

import com.google.common.base.j;
import com.google.common.util.concurrent.h;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
