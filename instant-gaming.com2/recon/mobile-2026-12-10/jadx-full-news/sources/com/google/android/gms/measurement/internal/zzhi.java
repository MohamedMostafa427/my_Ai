package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class zzhi implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.zzbs zza;
    final /* synthetic */ ServiceConnection zzb;
    final /* synthetic */ zzhj zzc;

    zzhi(zzhj zzhjVar, com.google.android.gms.internal.measurement.zzbs zzbsVar, ServiceConnection serviceConnection) {
        this.zza = zzbsVar;
        this.zzb = serviceConnection;
        Objects.requireNonNull(zzhjVar);
        this.zzc = zzhjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleZze;
        zzhj zzhjVar = this.zzc;
        zzhk zzhkVar = zzhjVar.zza;
        zzic zzicVar = zzhkVar.zza;
        zzicVar.zzaX().zzg();
        Bundle bundle = new Bundle();
        String strZza = zzhjVar.zza();
        bundle.putString("package_name", strZza);
        try {
            bundleZze = this.zza.zze(bundle);
            if (bundleZze == null) {
                zzicVar.zzaW().zzb().zza("Install Referrer Service returned a null response");
                bundleZze = null;
            }
        } catch (Exception e10) {
            zzhkVar.zza.zzaW().zzb().zzb("Exception occurred while retrieving the Install Referrer", e10.getMessage());
        }
        zzic zzicVar2 = zzhkVar.zza;
        zzicVar2.zzaX().zzg();
        zzic.zzL();
        if (bundleZze != null) {
            long j10 = bundleZze.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j10 == 0) {
                zzicVar2.zzaW().zze().zza("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleZze.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    zzicVar2.zzaW().zzb().zza("No referrer defined in Install Referrer response");
                } else {
                    zzicVar2.zzaW().zzk().zzb("InstallReferrer API result", string);
                    Bundle bundleZzi = zzicVar2.zzk().zzi(Uri.parse("?".concat(string)));
                    if (bundleZzi == null) {
                        zzicVar2.zzaW().zzb().zza("No campaign params defined in Install Referrer result");
                    } else {
                        List listAsList = Arrays.asList(((String) zzfy.zzbb.zzb(null)).split(","));
                        Iterator<String> it = bundleZzi.keySet().iterator();
                        while (it.hasNext()) {
                            if (listAsList.contains(it.next())) {
                                long j11 = bundleZze.getLong("referrer_click_timestamp_server_seconds", 0L) * 1000;
                                if (j11 <= 0) {
                                    break;
                                }
                                bundleZzi.putLong("click_timestamp", j11);
                                break;
                            }
                        }
                        if (j10 == zzicVar2.zzd().zzd.zza()) {
                            zzicVar2.zzaW().zzk().zza("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (zzicVar2.zzB()) {
                            zzicVar2.zzd().zzd.zzb(j10);
                            zzicVar2.zzaW().zzk().zzb("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            bundleZzi.putString("_cis", "referrer API v2");
                            zzicVar2.zzj().zzH("auto", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleZzi, strZza);
                        }
                    }
                }
            }
        }
        ConnectionTracker.getInstance().unbindService(zzicVar2.zzaZ(), this.zzb);
    }
}
