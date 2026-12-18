package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.n;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzahb implements n {
    private static final zzahb zza = new zzahb();
    private final n zzb = Suppliers.b(new zzahd());

    public static boolean zza() {
        return zza.get().zza();
    }

    @Override // com.google.common.base.n
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzahc get() {
        return (zzahc) this.zzb.get();
    }
}
