package com.google.android.gms.internal.measurement;

import com.google.common.collect.ImmutableList;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zzvp extends zzww {
    private final ImmutableList zza;
    private final ImmutableList zzb;
    private final UUID zzc;
    private final long zzd;

    /* synthetic */ zzvp(ImmutableList immutableList, ImmutableList immutableList2, UUID uuid, long j10, byte[] bArr) {
        this.zza = immutableList;
        this.zzb = immutableList2;
        this.zzc = uuid;
        this.zzd = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzww) {
            zzww zzwwVar = (zzww) obj;
            if (this.zza.equals(zzwwVar.zza()) && this.zzb.equals(zzwwVar.zzb()) && this.zzc.equals(zzwwVar.zzc()) && this.zzd == zzwwVar.zzd()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode();
        long j10 = this.zzd;
        return (iHashCode * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final ImmutableList zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final ImmutableList zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final UUID zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final long zzd() {
        return this.zzd;
    }
}
