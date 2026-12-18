package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zzls {
    private static final Object zza = new Object();
    private static volatile boolean zzb = false;
    private static volatile zzlr zzc = null;
    private static volatile boolean zzd = false;
    private static volatile zzlr zze;

    static void zza() {
        zzd = true;
    }

    static boolean zzb() {
        synchronized (zza) {
        }
        return false;
    }

    static void zzc() {
        if (zze == null) {
            zze = new zzlr(null);
        }
    }

    static void zzd() {
        if (zzc == null) {
            zzc = new zzlr(null);
        }
    }
}
