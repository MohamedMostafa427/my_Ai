package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zztr {
    zztr() {
    }

    public static zztq zzh() {
        zztd zztdVar = new zztd();
        zztdVar.zzd(zztw.zza());
        zztdVar.zzf(false);
        zztdVar.zze(true);
        return zztdVar;
    }

    public abstract Uri zza();

    public abstract zzafc zzb();

    public abstract Optional zzc();

    public abstract ImmutableList zzd();

    public abstract zzuj zze();

    public abstract boolean zzf();

    abstract boolean zzg();
}
