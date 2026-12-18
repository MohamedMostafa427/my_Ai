package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaaf {
    private final zzabn zza;
    private final String zzb;

    public zzaaf(zzabn zzabnVar, String str) {
        zzabr.zza(zzabnVar, "parser");
        this.zza = zzabnVar;
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzaaf) {
            zzaaf zzaafVar = (zzaaf) obj;
            if (this.zza.equals(zzaafVar.zza) && this.zzb.equals(zzaafVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zzb;
        return str.hashCode() ^ this.zza.hashCode();
    }

    public final zzabn zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
