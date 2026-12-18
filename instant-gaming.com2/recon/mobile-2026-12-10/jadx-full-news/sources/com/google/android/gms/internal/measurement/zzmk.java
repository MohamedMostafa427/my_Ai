package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzmk extends RuntimeException {
    private final int zza;

    public zzmk(int i10, String str, Throwable th) {
        String strValueOf;
        if (str != null) {
            StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 2 + str.length());
            sb.append(i10);
            sb.append(": ");
            sb.append(str);
            strValueOf = sb.toString();
        } else {
            strValueOf = String.valueOf(i10);
        }
        super(strValueOf, th);
        this.zza = i10;
    }

    public final int zza() {
        return this.zza;
    }
}
