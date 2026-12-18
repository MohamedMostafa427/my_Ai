package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.i;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzwy implements i {
    final /* synthetic */ zzws zza;
    final /* synthetic */ i zzb;

    zzwy(zzws zzwsVar, i iVar) {
        this.zza = zzwsVar;
        this.zzb = iVar;
    }

    @Override // com.google.common.util.concurrent.i
    public final ListenableFuture apply(Object obj) {
        zzws zzwsVar = this.zza;
        k.c(zzwsVar);
        zzwq zzwqVarZzd = zzvy.zzd();
        zzws zzwsVarZzc = zzvy.zzc(zzwqVarZzd, zzwsVar);
        try {
            ListenableFuture listenableFutureApply = this.zzb.apply(obj);
            if (listenableFutureApply == null) {
                throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
            }
            zzvy.zzc(zzwqVarZzd, zzwsVarZzc);
            return listenableFutureApply;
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
        i iVar = this.zzb;
        StringBuilder sb = new StringBuilder(iVar.toString().length() + 14);
        sb.append("propagating=[");
        sb.append(iVar);
        sb.append("]");
        return sb.toString();
    }
}
