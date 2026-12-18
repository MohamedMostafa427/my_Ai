package com.google.android.gms.internal.measurement;

import com.google.common.collect.ImmutableSet;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
