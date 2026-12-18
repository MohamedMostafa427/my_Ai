package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzagr {
    private static final zzph zza;
    private static final zzom zzb;
    private static volatile String zzc;
    private static final zzog zzd;

    static {
        zzpj zzpjVar = new zzpj(zzagq.zza);
        zzpjVar.zza();
        zzph zzphVarZzb = zzpjVar.zzb();
        zza = zzphVarZzb;
        zzog zzogVar = new zzog("com.google.android.gms.measurement", zzphVarZzb);
        zzd = zzogVar;
        zzb = zzogVar.zzd("__phenotype_server_token", "");
        zzc = null;
    }

    private zzagr() {
    }

    public static String zza() {
        return (String) zzb.get();
    }

    public static String zzb(Context context) {
        String strZzb;
        String str = zzc;
        if (str != null) {
            return str;
        }
        synchronized (zzagr.class) {
            try {
                strZzb = zzc;
                if (strZzb == null) {
                    strZzb = zzlg.zzb(context, "com.google.android.gms.measurement", false);
                    zzc = strZzb;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strZzb;
    }

    public static zzog zzc() {
        return zzd;
    }
}
