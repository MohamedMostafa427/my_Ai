package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.h;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        j.c(zzwsVar);
        zzwq zzwqVarZzd = zzvy.zzd();
        zzws zzwsVarZzc = zzvy.zzc(zzwqVarZzd, zzwsVar);
        try {
            ListenableFuture listenableFutureCall = this.zzb.call();
            zzvy.zzc(zzwqVarZzd, zzwsVarZzc);
            j.e(listenableFutureCall, "wrapInTrace(...)");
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
