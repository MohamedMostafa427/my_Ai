package com.google.android.gms.internal.measurement;

import com.google.common.base.j;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class zzpi implements zzph {
    private volatile zzon zza;
    private zzpg zzb;

    /* synthetic */ zzpi(zzon zzonVar, byte[] bArr) {
        this.zza = zzonVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final zzpg zza(zzlk zzlkVar, String str) {
        j.d(true);
        zzon zzonVar = this.zza;
        zzon zzonVar2 = zzpg.zza;
        if (zzonVar != zzonVar2) {
            this.zzb = zzpg.zzd().zzc(zzlkVar, zzonVar, "").zza(zzlkVar, "");
            this.zza = zzonVar2;
        }
        return this.zzb;
    }
}
