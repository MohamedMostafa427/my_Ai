package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.n;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzahq implements n {
    private static final zzahq zza = new zzahq();
    private final n zzb = Suppliers.b(new zzahs());

    public static boolean zza() {
        return zza.get().zza();
    }

    @Override // com.google.common.base.n
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzahr get() {
        return (zzahr) this.zzb.get();
    }
}
