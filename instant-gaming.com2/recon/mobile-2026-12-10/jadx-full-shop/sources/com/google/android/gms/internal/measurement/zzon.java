package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zzon {
    private final com.google.common.base.c zza;
    private final boolean zzb;
    private final ImmutableSet zzc;
    private volatile String zzd = null;

    zzon(com.google.common.base.c cVar, boolean z10, boolean z11, boolean z12, boolean z13, ImmutableSet immutableSet) {
        this.zza = cVar;
        this.zzb = z12;
        this.zzc = immutableSet;
    }

    final String zza(Context context) {
        String str = this.zzd;
        if (str != null) {
            return str;
        }
        String str2 = (String) this.zza.apply(context);
        this.zzd = str2;
        return str2;
    }

    final boolean zzb() {
        return this.zzb;
    }

    final ImmutableSet zzc() {
        return this.zzc;
    }
}
