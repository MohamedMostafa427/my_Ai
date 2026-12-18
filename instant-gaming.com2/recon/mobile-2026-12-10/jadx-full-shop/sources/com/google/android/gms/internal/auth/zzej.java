package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class zzej {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    /* synthetic */ zzej(zzei zzeiVar) {
    }

    public static int zzb(int i10) {
        return (i10 >>> 1) ^ (-(i10 & 1));
    }

    public static long zzc(long j10) {
        return (j10 >>> 1) ^ (-(1 & j10));
    }
}
