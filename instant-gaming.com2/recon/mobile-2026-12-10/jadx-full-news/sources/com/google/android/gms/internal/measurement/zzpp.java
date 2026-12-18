package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.AssetManager;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzpp {
    private static final Object zza = new Object();
    private static volatile Map zzb;
    private final String zzc;

    zzpp(Context context, zzpr zzprVar) {
        this.zzc = zzprVar.zzb() ? zzlg.zzb(context, zzprVar.zza(), false) : zzprVar.zza();
        zzprVar.zzc();
        zzprVar.zzf();
        zzprVar.zzd();
        zzprVar.zze();
    }

    static Map zza(Context context) {
        Map mapC;
        Map map = zzb;
        if (map != null) {
            return map;
        }
        synchronized (zza) {
            mapC = zzb;
            if (mapC == null) {
                ImmutableMap.a aVarA = ImmutableMap.a();
                try {
                    String[] list = context.getAssets().list("phenotype");
                    if (list != null) {
                        for (String str : list) {
                            if (str.endsWith("_package_metadata.binarypb")) {
                                try {
                                    AssetManager assets = context.getAssets();
                                    StringBuilder sb = new StringBuilder(str.length() + 10);
                                    sb.append("phenotype/");
                                    sb.append(str);
                                    InputStream inputStreamOpen = assets.open(sb.toString());
                                    try {
                                        zzpp zzppVar = new zzpp(context, zzpr.zzh(inputStreamOpen, zzadf.zza()));
                                        aVarA.f(zzppVar.zzc, zzppVar);
                                        if (inputStreamOpen != null) {
                                            inputStreamOpen.close();
                                        }
                                    } catch (Throwable th) {
                                        if (inputStreamOpen != null) {
                                            try {
                                                inputStreamOpen.close();
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (zzaeh unused) {
                                    new StringBuilder(str.length() + 45);
                                }
                            }
                        }
                    }
                } catch (IOException unused2) {
                }
                mapC = aVarA.c();
                zzb = mapC;
            }
        }
        return mapC;
    }
}
