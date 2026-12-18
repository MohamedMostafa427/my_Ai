package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zzaeo {
    zzaeo() {
    }

    public static final List zza(Object obj, long j10) {
        zzaef zzaefVar = (zzaef) zzagg.zzm(obj, j10);
        if (zzaefVar.zza()) {
            return zzaefVar;
        }
        int size = zzaefVar.size();
        zzaef zzaefVarZzg = zzaefVar.zzg(size == 0 ? 10 : size + size);
        zzagg.zzn(obj, j10, zzaefVarZzg);
        return zzaefVarZzg;
    }
}
