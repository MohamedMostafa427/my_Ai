package com.google.android.gms.internal.measurement;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zzqs {
    private final boolean zza = true;
    private final String zzb;
    private final zzacr zzc;
    private final ImmutableMap zzd;
    private final zzqr zze;

    private zzqs(zznd zzndVar, zzqr zzqrVar) {
        zzndVar.zzi();
        this.zzb = zzndVar.zzd();
        this.zzc = zzndVar.zzg();
        zzndVar.zze();
        zzndVar.zzf();
        Map mapZzh = zzndVar.zzh();
        if (mapZzh != null) {
            ImmutableSet.p(mapZzh.keySet());
        } else {
            ImmutableSet.t();
        }
        zzmw zzmwVarZzc = zzndVar.zzc();
        ImmutableMap.a aVarB = ImmutableMap.b(zzmwVarZzc.zzf() + 3);
        zzmwVarZzc.zzc(aVarB);
        aVarB.f("__phenotype_server_token", zzndVar.zze()).f("__phenotype_snapshot_token", zzndVar.zzd()).f("__phenotype_configuration_version", Long.valueOf(zzndVar.zzf()));
        this.zzd = aVarB.b();
        this.zze = zzqrVar;
    }

    static zzqs zza(zzqv zzqvVar, zzqr zzqrVar) {
        return new zzqs(zzqvVar, zzqrVar);
    }

    static zzqs zzb(zzqv zzqvVar, zzqs zzqsVar) {
        return new zzqs(zzqvVar, zzqsVar.zze);
    }

    static zzqs zzc(zznd zzndVar, zzqr zzqrVar) {
        return new zzqs(zzndVar, zzqrVar);
    }

    final String zzd() {
        return this.zzb;
    }

    final zzacr zze() {
        return this.zzc;
    }

    final ImmutableMap zzf() {
        return this.zzd;
    }

    public final boolean zzg() {
        return this.zze.zzc() == 3;
    }

    public final boolean zzh() {
        return this.zza;
    }

    final zzmd zzi() {
        return this.zze.zza();
    }

    public final boolean zzj() {
        return this.zze.zzb() == 17;
    }

    public final boolean zzk() {
        int iZzb = this.zze.zzb() - 2;
        return iZzb == 15 || iZzb == 16;
    }

    private zzqs(zzqv zzqvVar, zzqr zzqrVar) {
        zzqv.zzi().equals(zzqvVar);
        this.zzb = zzqvVar.zza();
        this.zzc = zzqvVar.zzb();
        zzqvVar.zzc();
        zzqvVar.zzd();
        ImmutableSet.t();
        ImmutableMap.a aVarB = ImmutableMap.b(zzqvVar.zzf() + 3);
        for (zzqx zzqxVar : zzqvVar.zze()) {
            int iZzp = zzqxVar.zzp();
            int i10 = iZzp - 1;
            if (iZzp == 0) {
                throw null;
            }
            if (i10 == 0) {
                aVarB.f(zzqxVar.zza(), Long.valueOf(zzqxVar.zzb()));
            } else if (i10 == 1) {
                aVarB.f(zzqxVar.zza(), Boolean.valueOf(zzqxVar.zzc()));
            } else if (i10 == 2) {
                aVarB.f(zzqxVar.zza(), Double.valueOf(zzqxVar.zzd()));
            } else if (i10 == 3) {
                aVarB.f(zzqxVar.zza(), zzqxVar.zze());
            } else if (i10 == 4) {
                aVarB.f(zzqxVar.zza(), zzqxVar.zzf().zzm());
            }
        }
        aVarB.f("__phenotype_server_token", zzqvVar.zzc());
        aVarB.f("__phenotype_snapshot_token", zzqvVar.zza());
        aVarB.f("__phenotype_configuration_version", Long.valueOf(zzqvVar.zzd()));
        this.zzd = aVarB.b();
        this.zze = zzqrVar;
    }
}
