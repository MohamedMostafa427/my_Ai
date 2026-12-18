package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.common.util.concurrent.e0;
import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.t;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zzkv extends BroadcastReceiver {
    final /* synthetic */ AtomicBoolean zza;
    final /* synthetic */ Context zzb;
    final /* synthetic */ e0 zzc;
    final /* synthetic */ h zzd;
    final /* synthetic */ Executor zze;

    zzkv(AtomicBoolean atomicBoolean, Context context, e0 e0Var, h hVar, Executor executor) {
        this.zza = atomicBoolean;
        this.zzb = context;
        this.zzc = e0Var;
        this.zzd = hVar;
        this.zze = executor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.zza.compareAndSet(false, true)) {
            zzky.zzh(this.zzb, this);
            this.zzc.setFuture(t.k(this.zzd, this.zze));
        }
    }
}
