package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.h;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzwx implements h {
    final /* synthetic */ zzws zza;
    final /* synthetic */ h zzb;

    zzwx(zzws zzwsVar, h hVar) {
        this.zza = zzwsVar;
        this.zzb = hVar;
    }

    @Override // com.google.common.util.concurrent.h
    public final ListenableFuture call() {
        zzws zzwsVar = this.zza;
        k.c(zzwsVar);
        zzwq zzwqVarZzd = zzvy.zzd();
        zzws zzwsVarZzc = zzvy.zzc(zzwqVarZzd, zzwsVar);
        try {
            ListenableFuture listenableFutureCall = this.zzb.call();
            zzvy.zzc(zzwqVarZzd, zzwsVarZzc);
            k.e(listenableFutureCall, "wrapInTrace(...)");
            return listenableFutureCall;
        } catch (Throwable th) {
            try {
                zzvu.zza(th);
                throw th;
            } catch (Throwable th2) {
                zzvy.zzc(zzwqVarZzd, zzwsVarZzc);
                throw th2;
            }
        }
    }

    public final String toString() {
        h hVar = this.zzb;
        StringBuilder sb = new StringBuilder(hVar.toString().length() + 14);
        sb.append("propagating=[");
        sb.append(hVar);
        sb.append("]");
        return sb.toString();
    }
}
