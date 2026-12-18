package com.google.android.gms.internal.measurement;

import com.google.common.base.j;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zznd {
    private static final zznd zza = new zznd(zzmw.zzb(), zzmq.zzi());
    private final zzmw zzb;
    private final zzmq zzc;

    private zznd(zzmw zzmwVar, zzmq zzmqVar) {
        this.zzb = (zzmw) j.j(zzmwVar);
        this.zzc = zzmqVar;
    }

    public static zznd zza() {
        return zza;
    }

    public static zznd zzb(zzacv zzacvVar, boolean z10) throws zzaeh {
        zzmw zzmwVar;
        int iZzr = zzacvVar.zzr();
        if (iZzr > 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzr).length() + 44);
            sb.append("Unsupported version: ");
            sb.append(iZzr);
            sb.append(". Current version is: 1");
            throw new zzaeh(sb.toString());
        }
        zzacvVar.zzr();
        int iZzD = zzacvVar.zzD(zzacvVar.zzp());
        zzmq zzmqVarZzh = zzmq.zzh(zzacvVar, zzadf.zza());
        zzacvVar.zzE(iZzD);
        zzmu zzmuVarZza = zzmu.zza();
        try {
            if (z10) {
                int iZzD2 = zzacvVar.zzD(zzacvVar.zzp());
                zzmwVar = (zzmw) zzmuVarZza.zzc(zzacvVar, zznb.zza);
                if (zzacvVar.zzF() != 0) {
                    throw new zzaeh("Unexpected bytes remaining after FlagsBlob parsing.");
                }
                zzacvVar.zzE(iZzD2);
            } else {
                zzmwVar = (zzmw) zzmuVarZza.zzb(zzacvVar.zzo(), zznc.zza);
            }
            zzmuVarZza.close();
            return new zznd(zzmwVar, zzmqVarZzh);
        } catch (Throwable th) {
            try {
                zzmuVarZza.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final zzmw zzc() {
        ImmutableMap immutableMapB;
        zzmq zzmqVar = this.zzc;
        if (zzmqVar.zze() <= 0) {
            return this.zzb;
        }
        zzmw zzmwVar = this.zzb;
        Collection<zzmi> collectionValues = zzmqVar.zzf().values();
        if (collectionValues == null) {
            immutableMapB = ImmutableMap.i();
        } else {
            ImmutableMap.a aVarA = ImmutableMap.a();
            for (zzmi zzmiVar : collectionValues) {
                int iZzq = zzmiVar.zzq();
                int i10 = iZzq - 1;
                if (iZzq == 0) {
                    throw null;
                }
                if (i10 == 0) {
                    aVarA.f(zzmiVar.zza(), Long.valueOf(zzmiVar.zzb()));
                } else if (i10 == 1) {
                    aVarA.f(zzmiVar.zza(), Boolean.valueOf(zzmiVar.zzc()));
                } else if (i10 == 2) {
                    aVarA.f(zzmiVar.zza(), Double.valueOf(zzmiVar.zzd()));
                } else if (i10 == 3) {
                    aVarA.f(zzmiVar.zza(), zzmiVar.zze());
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException("Could not serialize Flag for override: ".concat(String.valueOf(zzmiVar.zza())));
                    }
                    aVarA.f(zzmiVar.zza(), zzmiVar.zzf().zzm());
                }
            }
            immutableMapB = aVarA.b();
        }
        return zzmw.zza(zzmwVar, immutableMapB);
    }

    public final String zzd() {
        return this.zzc.zza();
    }

    public final String zze() {
        return this.zzc.zzc();
    }

    public final long zzf() {
        return this.zzc.zzd();
    }

    public final zzacr zzg() {
        return this.zzc.zzb();
    }

    public final Map zzh() {
        zzmq zzmqVar = this.zzc;
        if (zzmqVar.zze() == 0) {
            return null;
        }
        return zzmqVar.zzf();
    }

    public final boolean zzi() {
        if (this.zzb.zze().isEmpty()) {
            return zzmq.zzi().equals(this.zzc);
        }
        return false;
    }
}
