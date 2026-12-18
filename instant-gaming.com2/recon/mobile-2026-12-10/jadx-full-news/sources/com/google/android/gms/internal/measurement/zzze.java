package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzze {
    public static /* synthetic */ boolean zza(int i10, zzyc zzycVar, StringBuilder sb) {
        if (i10 - 1 != 0 || zzycVar == zzyc.zza) {
            return false;
        }
        sb.append(zzycVar.zza());
        sb.append('.');
        sb.append(zzycVar.zzb());
        sb.append(':');
        sb.append(zzycVar.zzc());
        return true;
    }
}
