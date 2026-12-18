package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.n;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaif implements n {
    private static final zzaif zza = new zzaif();
    private final n zzb = Suppliers.b(new zzaih());

    public static boolean zza() {
        zza.get().zza();
        return true;
    }

    public static boolean zzb() {
        return zza.get().zzb();
    }

    public static boolean zzc() {
        return zza.get().zzc();
    }

    public static boolean zzd() {
        return zza.get().zzd();
    }

    public static boolean zze() {
        return zza.get().zze();
    }

    public static boolean zzf() {
        return zza.get().zzf();
    }

    public static boolean zzg() {
        return zza.get().zzg();
    }

    @Override // com.google.common.base.n
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final zzaig get() {
        return (zzaig) this.zzb.get();
    }
}
