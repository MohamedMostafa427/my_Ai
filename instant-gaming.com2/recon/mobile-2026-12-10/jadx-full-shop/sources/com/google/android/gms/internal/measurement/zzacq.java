package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zzacq extends zzacp {
    private final byte[] zzb;

    zzacq(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzacr
    final byte zza(int i10) {
        return this.zzb[i10];
    }

    @Override // com.google.android.gms.internal.measurement.zzacr
    public final int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.measurement.zzacr
    public final zzacr zzc(int i10, int i11) {
        byte[] bArr = this.zzb;
        int iZzn = zzacr.zzn(0, i11, bArr.length);
        return iZzn == 0 ? zzacr.zza : new zzacm(bArr, 0, iZzn);
    }

    @Override // com.google.android.gms.internal.measurement.zzacr
    protected final void zzd(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.zzb, 0, bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.measurement.zzacr
    final void zze(zzacj zzacjVar) {
        byte[] bArr = this.zzb;
        zzacjVar.zza(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.zzacr
    protected final boolean zzf(zzacr zzacrVar) {
        boolean z10 = zzacrVar instanceof zzacq;
        if (z10) {
            return Arrays.equals(this.zzb, ((zzacq) zzacrVar).zzb);
        }
        boolean z11 = zzacrVar instanceof zzacm;
        if (!z11) {
            return zzacrVar.zzf(this);
        }
        byte[] bArr = this.zzb;
        int iZzb = zzacrVar.zzb();
        int length = bArr.length;
        if (length > iZzb) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb.append("Length too large: ");
            sb.append(length);
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length <= zzacrVar.zzb()) {
            if (z10) {
                return zzacr.zzo(bArr, 0, ((zzacq) zzacrVar).zzb, 0, length);
            }
            if (!z11) {
                return zzacrVar.zzc(0, length).equals(zzc(0, length));
            }
            zzacm zzacmVar = (zzacm) zzacrVar;
            return zzacr.zzo(bArr, 0, zzacmVar.zzh(), zzacmVar.zzi(), length);
        }
        int iZzb2 = zzacrVar.zzb();
        StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 27 + String.valueOf(iZzb2).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(length);
        sb2.append(", ");
        sb2.append(iZzb2);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.measurement.zzacr
    protected final int zzg(int i10, int i11, int i12) {
        return zzaed.zzb(i10, this.zzb, 0, i12);
    }

    final /* synthetic */ byte[] zzh() {
        return this.zzb;
    }
}
