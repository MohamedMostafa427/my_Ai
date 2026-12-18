package com.google.android.gms.internal.fido;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzbl implements Serializable {
    zzbl() {
    }

    public static zzbl zzc() {
        return zzaz.zza;
    }

    public static zzbl zzd(Object obj) {
        return new zzbn(obj);
    }

    public abstract Object zza();

    public abstract boolean zzb();
}
