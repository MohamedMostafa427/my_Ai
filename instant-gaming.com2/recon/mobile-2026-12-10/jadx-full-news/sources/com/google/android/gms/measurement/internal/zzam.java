package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
enum zzam {
    UNSET('0'),
    REMOTE_DEFAULT('1'),
    REMOTE_DELEGATION('2'),
    MANIFEST('3'),
    INITIALIZATION('4'),
    API('5'),
    CHILD_ACCOUNT('6'),
    TCF('7'),
    REMOTE_ENFORCED_DEFAULT('8'),
    FAILSAFE('9');

    private final char zzk;

    zzam(char c10) {
        this.zzk = c10;
    }

    public static zzam zza(char c10) {
        for (zzam zzamVar : values()) {
            if (zzamVar.zzk == c10) {
                return zzamVar;
            }
        }
        return UNSET;
    }

    final /* synthetic */ char zzb() {
        return this.zzk;
    }
}
