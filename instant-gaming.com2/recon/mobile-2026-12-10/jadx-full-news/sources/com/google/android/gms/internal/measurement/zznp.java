package com.google.android.gms.internal.measurement;

import com.google.common.base.Optional;
import com.google.common.base.j;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class zznp implements zzom {
    private final String zza;
    private final zzph zzb;

    zznp(String str, String str2, zzph zzphVar) {
        this.zza = str2;
        this.zzb = zzphVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzom, com.google.common.base.n
    public final Object get() {
        return j.j(zzb(zzlk.zzb()));
    }

    protected Object zza() {
        return null;
    }

    protected final Object zzaA(zznw zznwVar, final zzlk zzlkVar, String str) {
        zzpg zzpgVarZza;
        Object objZza;
        String strZza;
        int iZzf = zznwVar.zzf();
        if (iZzf == -1 || iZzf < zznwVar.zzg().zza()) {
            synchronized (zznwVar) {
                try {
                    int iZzf2 = zznwVar.zzf();
                    Object objZzd = null;
                    if (iZzf2 == -1) {
                        zzlk.zzl();
                        j.j(zzlkVar);
                        zzpgVarZza = this.zzb.zza(zzlkVar, "");
                        zznwVar.zzj(zzpgVarZza.zzc());
                    } else {
                        zzpgVarZza = null;
                    }
                    int iZza = zznwVar.zzg().zza();
                    if (iZzf2 < iZza) {
                        zzlk.zzl();
                        j.j(zzlkVar);
                        Optional optionalZza = zzlf.zza(zzlkVar.zzc());
                        if (!optionalZza.c() || (strZza = ((zzle) optionalZza.b()).zza(zzlg.zza("com.google.android.gms.measurement"), null, null, this.zza)) == null) {
                            objZza = null;
                        } else {
                            try {
                                objZza = zzc(strZza);
                            } catch (IOException | IllegalArgumentException unused) {
                                "Invalid Phenotype flag value for flag ".concat(this.zza);
                                objZza = null;
                            }
                        }
                        if (zzpgVarZza == null) {
                            zzpgVarZza = this.zzb.zza(zzlkVar, "");
                        }
                        final String strZzb = zzpgVarZza.zzb();
                        if (!zzlkVar.zzc().getPackageName().equals("com.android.vending") && !strZzb.startsWith("com.google.android.gms.measurement#")) {
                            zzpx.zza(zzlkVar.zzg().submit(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzpn
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    Map mapZza = zzpp.zza(zzlkVar.zzc());
                                    String str2 = strZzb;
                                    if (mapZza.containsKey(str2)) {
                                        return;
                                    }
                                    new StringBuilder(String.valueOf(str2).length() + 173);
                                }
                            }));
                        }
                        Object objZza2 = zzpgVarZza.zza(this.zza, false);
                        if (objZza2 != null) {
                            try {
                                objZzd = zzd(objZza2);
                            } catch (IOException | ClassCastException unused2) {
                                "Invalid Phenotype flag value for flag ".concat(this.zza);
                            }
                        }
                        if (true != optionalZza.c()) {
                            objZza = objZzd;
                        }
                        if (objZza == null) {
                            objZza = zza();
                        }
                        if (objZza != null) {
                            zznwVar.zzh(objZza);
                            zznwVar.zzi(iZza);
                        }
                        return objZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zznwVar.zze();
    }

    protected abstract Object zzb(zzlk zzlkVar);

    protected abstract Object zzc(String str);

    protected abstract Object zzd(Object obj);
}
