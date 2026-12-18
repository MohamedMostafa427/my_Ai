package com.google.android.gms.internal.measurement;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaaq implements zzaai {
    private final String zza;
    private final Level zzb;
    private final Set zzc;
    private final zzzq zzd;
    private final int zze;

    private zzaaq(String str, boolean z10, int i10, Level level, boolean z11, Set set, zzzq zzzqVar) {
        this.zza = "";
        this.zze = 2;
        this.zzb = level;
        this.zzc = set;
        this.zzd = zzzqVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzaai
    public final zzzf zza(String str) {
        return new zzaas(this.zza, str, true, 2, this.zzb, this.zzc, this.zzd, null);
    }

    public final zzaaq zzb(boolean z10) {
        Set set = this.zzc;
        zzzq zzzqVar = this.zzd;
        return new zzaaq(this.zza, true, 2, Level.OFF, false, set, zzzqVar);
    }

    private zzaaq() {
        this("", true, 2, Level.ALL, false, zzaas.zzb, zzaas.zzc);
    }

    /* synthetic */ zzaaq(byte[] bArr) {
        this("", true, 2, Level.ALL, false, zzaas.zzb, zzaas.zzc);
    }
}
