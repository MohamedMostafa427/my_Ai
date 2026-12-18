package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.a0;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.t;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class zzus implements zzth {
    final /* synthetic */ zzut zza;

    /* synthetic */ zzus(zzut zzutVar, byte[] bArr) {
        Objects.requireNonNull(zzutVar);
        this.zza = zzutVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzth
    public final ListenableFuture zza(final i iVar, final Executor executor) {
        return zzuy.zza(t.m(t.i(this.zza.zzg().zza()), zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zzur
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zza.zzf().zzb(iVar, executor, null);
            }
        }), a0.a()));
    }
}
