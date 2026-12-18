package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.common.util.concurrent.e0;
import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.t;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
