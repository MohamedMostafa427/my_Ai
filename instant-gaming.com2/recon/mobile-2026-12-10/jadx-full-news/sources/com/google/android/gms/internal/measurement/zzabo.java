package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzabo extends RuntimeException {
    private zzabo(String str, String str2) {
        super(str);
    }

    public static zzabo zza(String str, String str2, int i10, int i11) {
        return new zzabo(zze(str, str2, i10, i11), str2);
    }

    public static zzabo zzb(String str, String str2, int i10) {
        return new zzabo(zze(str, str2, i10, i10 + 1), str2);
    }

    public static zzabo zzc(String str, String str2, int i10) {
        return new zzabo(zze(str, str2, i10, -1), str2);
    }

    public static zzabo zzd(String str, String str2) {
        return new zzabo(str, str2);
    }

    private static String zze(String str, String str2, int i10, int i11) {
        if (i11 < 0) {
            i11 = str2.length();
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(": ");
        if (i10 > 8) {
            sb.append("...");
            sb.append((CharSequence) str2, i10 - 5, i10);
        } else {
            sb.append((CharSequence) str2, 0, i10);
        }
        sb.append('[');
        sb.append(str2.substring(i10, i11));
        sb.append(']');
        if (str2.length() - i11 > 8) {
            sb.append((CharSequence) str2, i11, i11 + 5);
            sb.append("...");
        } else {
            sb.append((CharSequence) str2, i11, str2.length());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}
