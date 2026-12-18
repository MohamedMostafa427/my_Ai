package com.google.android.gms.internal.measurement;

import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzaas extends zzaag {
    public static final /* synthetic */ int zza = 0;
    private static final Set zzb;
    private static final zzzq zzc;
    private static final zzaaq zzd;
    private final String zze;
    private final Level zzf;
    private final Set zzg;
    private final zzzq zzh;
    private final int zzi;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(zzxx.zza, zzyw.zza, zzyx.zza)));
        zzb = setUnmodifiableSet;
        zzc = zzzt.zza(setUnmodifiableSet).zzc();
        zzd = new zzaaq(null);
    }

    /* synthetic */ zzaas(String str, String str2, boolean z10, int i10, Level level, Set set, zzzq zzzqVar, byte[] bArr) {
        super(str2);
        this.zze = zzaal.zza("", str2, true);
        this.zzi = 2;
        this.zzf = level;
        this.zzg = set;
        this.zzh = zzzqVar;
    }

    public static zzaaq zze() {
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    public static void zzi(zzzd zzzdVar, String str, int i10, Level level, Set set, zzzq zzzqVar) {
        StringBuilder sb;
        Boolean bool = (Boolean) zzzdVar.zzl().zzd(zzyx.zza);
        if (bool == null || !bool.booleanValue()) {
            zzaaa zzaaaVarZzh = zzaaa.zzh(zzaad.zzj(), zzzdVar.zzl());
            boolean z10 = zzzdVar.zze().intValue() < level.intValue();
            if (z10) {
                sb = new StringBuilder();
                if (zzze.zza(2, zzzdVar.zzg(), sb)) {
                    sb.append(" ");
                }
                if (z10) {
                    zzyy.zza(zzzdVar, sb);
                    int i11 = zzaae.zza;
                    zzzc zzzcVar = new zzzc("[CONTEXT ", " ]", sb);
                    zzaaaVarZzh.zza(zzzqVar, zzzcVar);
                    zzzcVar.zzb();
                } else {
                    zzyy.zza(zzzdVar, sb);
                    int i12 = zzaae.zza;
                    zzzc zzzcVar2 = new zzzc("[CONTEXT ", " ]", sb);
                    zzaaaVarZzh.zza(zzzqVar, zzzcVar2);
                    zzzcVar2.zzb();
                }
            } else {
                int i13 = zzaae.zza;
                if (zzzdVar.zzh() == null && zzaaaVarZzh.zzb() <= set.size() && set.containsAll(zzaaaVarZzh.zzc())) {
                    zzzh.zza(zzzdVar.zzj());
                } else {
                    sb = new StringBuilder();
                    if (zzze.zza(2, zzzdVar.zzg(), sb)) {
                        sb.append(" ");
                    }
                    if (z10 || zzzdVar.zzh() == null) {
                        zzyy.zza(zzzdVar, sb);
                        int i14 = zzaae.zza;
                        zzzc zzzcVar3 = new zzzc("[CONTEXT ", " ]", sb);
                        zzaaaVarZzh.zza(zzzqVar, zzzcVar3);
                        zzzcVar3.zzb();
                    } else {
                        sb.append("(REDACTED) ");
                        sb.append(zzzdVar.zzh().zzb());
                    }
                }
            }
            zzaal.zzb(zzzdVar.zze());
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzzf
    public final boolean zzb(Level level) {
        String str = this.zze;
        int iZzb = zzaal.zzb(level);
        return Log.isLoggable(str, iZzb) || Log.isLoggable("all", iZzb);
    }

    @Override // com.google.android.gms.internal.measurement.zzzf
    public final void zzc(zzzd zzzdVar) {
        zzi(zzzdVar, this.zze, 2, this.zzf, this.zzg, this.zzh);
    }
}
