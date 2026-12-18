package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zzacg {
    public int zza;
    public long zzb;
    public Object zzc;
    public final zzadf zzd;
    public int zze;

    zzacg() {
        int i10 = zzadf.zzb;
        int i11 = zzacf.zza;
        this.zzd = zzadf.zza;
    }

    static /* synthetic */ String zza(int i10, int i11, byte b10, String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i11).length() + b10 + String.valueOf(i10).length());
        sb.append(str);
        sb.append(i11);
        sb.append(str2);
        sb.append(i10);
        return sb.toString();
    }

    zzacg(zzadf zzadfVar) {
        zzadfVar.getClass();
        this.zzd = zzadfVar;
    }
}
