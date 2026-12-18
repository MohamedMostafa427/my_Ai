package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.n;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzahe implements n {
    private static final zzahe zza = new zzahe();
    private final n zzb = Suppliers.b(new zzahg());

    public static String zza() {
        return zza.get().zza();
    }

    public static String zzb() {
        return zza.get().zzb();
    }

    public static String zzc() {
        return zza.get().zzc();
    }

    @Override // com.google.common.base.n
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final zzahf get() {
        return (zzahf) this.zzb.get();
    }
}
