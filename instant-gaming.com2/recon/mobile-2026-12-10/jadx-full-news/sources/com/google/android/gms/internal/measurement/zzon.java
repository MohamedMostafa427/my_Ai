package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
