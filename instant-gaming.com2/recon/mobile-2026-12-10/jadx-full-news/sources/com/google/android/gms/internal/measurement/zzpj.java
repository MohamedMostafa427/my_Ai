package com.google.android.gms.internal.measurement;

import com.google.common.collect.ImmutableSet;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzpj {
    private final com.google.common.base.c zza;
    private final ImmutableSet zzb = ImmutableSet.t();
    private boolean zzc = false;

    public zzpj(com.google.common.base.c cVar) {
        this.zza = cVar;
    }

    public final zzpj zza() {
        this.zzc = true;
        return this;
    }

    public final zzph zzb() {
        return new zzpi(new zzon(this.zza, false, false, this.zzc, false, this.zzb), null);
    }
}
