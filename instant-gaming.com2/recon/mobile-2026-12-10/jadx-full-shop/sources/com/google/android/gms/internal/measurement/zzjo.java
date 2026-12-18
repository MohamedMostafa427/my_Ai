package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "FlagCreator", doNotParcelTypeDefaultValues = true)
@SafeParcelable.Reserved({1})
public final class zzjo extends AbstractSafeParcelable implements Comparable<zzjo> {
    public static final Parcelable.Creator<zzjo> CREATOR = new zzjp();

    @SafeParcelable.Field(id = 2)
    public final String zza;

    @SafeParcelable.Field(id = 3)
    final long zzb;

    @SafeParcelable.Field(id = 4)
    final boolean zzc;

    @SafeParcelable.Field(id = 5)
    final double zzd;

    @SafeParcelable.Field(id = 6)
    final String zze;

    @SafeParcelable.Field(id = 7)
    final byte[] zzf;

    @SafeParcelable.Field(id = 8)
    public final int zzg;

    @SafeParcelable.Field(id = 9)
    public final int zzh;

    @SafeParcelable.Field(getter = "getFlagOverrideSource", id = 10)
    private final int zzi;

    @SafeParcelable.Constructor
    zzjo(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) long j10, @SafeParcelable.Param(id = 4) boolean z10, @SafeParcelable.Param(id = 5) double d10, @SafeParcelable.Param(id = 6) String str2, @SafeParcelable.Param(id = 7) byte[] bArr, @SafeParcelable.Param(id = 8) int i10, @SafeParcelable.Param(id = 9) int i11, @SafeParcelable.Param(id = 10) int i12) {
        this.zza = str;
        this.zzb = j10;
        this.zzc = z10;
        this.zzd = d10;
        this.zze = str2;
        this.zzf = bArr;
        this.zzg = i10;
        this.zzh = i11;
        this.zzi = i12;
    }

    private static int zzg(int i10, int i11) {
        if (i10 < i11) {
            return -1;
        }
        return i10 != i11 ? 1 : 0;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(zzjo zzjoVar) {
        zzjo zzjoVar2 = zzjoVar;
        int iCompareTo = this.zza.compareTo(zzjoVar2.zza);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i10 = this.zzg;
        int iZzg = zzg(i10, zzjoVar2.zzg);
        if (iZzg != 0) {
            return iZzg;
        }
        int i11 = 0;
        if (i10 == 1) {
            long j10 = this.zzb;
            long j11 = zzjoVar2.zzb;
            if (j10 < j11) {
                return -1;
            }
            return j10 == j11 ? 0 : 1;
        }
        if (i10 == 2) {
            boolean z10 = this.zzc;
            if (z10 == zzjoVar2.zzc) {
                return 0;
            }
            return z10 ? 1 : -1;
        }
        if (i10 == 3) {
            return Double.compare(this.zzd, zzjoVar2.zzd);
        }
        if (i10 == 4) {
            String str = this.zze;
            String str2 = zzjoVar2.zze;
            if (str == str2) {
                return 0;
            }
            if (str == null) {
                return -1;
            }
            if (str2 == null) {
                return 1;
            }
            return str.compareTo(str2);
        }
        if (i10 != 5) {
            StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 20);
            sb.append("Invalid enum value: ");
            sb.append(i10);
            throw new AssertionError(sb.toString());
        }
        byte[] bArr = this.zzf;
        byte[] bArr2 = zzjoVar2.zzf;
        if (bArr == bArr2) {
            return 0;
        }
        if (bArr == null) {
            return -1;
        }
        if (bArr2 == null) {
            return 1;
        }
        while (true) {
            int length = bArr2.length;
            int length2 = bArr.length;
            if (i11 >= Math.min(length2, length)) {
                return zzg(length2, length);
            }
            int i12 = bArr[i11] - bArr2[i11];
            if (i12 != 0) {
                return i12;
            }
            i11++;
        }
    }

    public final boolean equals(Object obj) {
        int i10;
        if (obj instanceof zzjo) {
            zzjo zzjoVar = (zzjo) obj;
            if (zzkl.zza(this.zza, zzjoVar.zza) && (i10 = this.zzg) == zzjoVar.zzg && this.zzh == zzjoVar.zzh && this.zzi == zzjoVar.zzi) {
                if (i10 == 1) {
                    return this.zzb == zzjoVar.zzb;
                }
                if (i10 == 2) {
                    return this.zzc == zzjoVar.zzc;
                }
                if (i10 == 3) {
                    return this.zzd == zzjoVar.zzd;
                }
                if (i10 == 4) {
                    return zzkl.zza(this.zze, zzjoVar.zze);
                }
                if (i10 == 5) {
                    return Arrays.equals(this.zzf, zzjoVar.zzf);
                }
                StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 20);
                sb.append("Invalid enum value: ");
                sb.append(i10);
                throw new AssertionError(sb.toString());
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        zzf(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        boolean zZzb = zzjp.zzb(str);
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        if (!zZzb) {
            SafeParcelWriter.writeString(parcel, 2, str, false);
        }
        long j10 = this.zzb;
        if (j10 != 0) {
            SafeParcelWriter.writeLong(parcel, 3, j10);
        }
        if (this.zzc) {
            SafeParcelWriter.writeBoolean(parcel, 4, true);
        }
        double d10 = this.zzd;
        if (d10 != 0.0d) {
            SafeParcelWriter.writeDouble(parcel, 5, d10);
        }
        String str2 = this.zze;
        if (!zzjp.zzb(str2)) {
            SafeParcelWriter.writeString(parcel, 6, str2, false);
        }
        byte[] bArr = this.zzf;
        if (!zzjp.zzb(bArr)) {
            SafeParcelWriter.writeByteArray(parcel, 7, bArr, false);
        }
        int i11 = this.zzg;
        if (!zzjp.zza(i11)) {
            SafeParcelWriter.writeInt(parcel, 8, i11);
        }
        int i12 = this.zzh;
        if (!zzjp.zza(i12)) {
            SafeParcelWriter.writeInt(parcel, 9, i12);
        }
        int i13 = this.zzi;
        if (!zzjp.zza(i13)) {
            SafeParcelWriter.writeInt(parcel, 10, i13);
        }
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final long zza() {
        if (this.zzg == 1) {
            return this.zzb;
        }
        throw new IllegalArgumentException("Not a long type");
    }

    public final boolean zzb() {
        if (this.zzg == 2) {
            return this.zzc;
        }
        throw new IllegalArgumentException("Not a boolean type");
    }

    public final double zzc() {
        if (this.zzg == 3) {
            return this.zzd;
        }
        throw new IllegalArgumentException("Not a double type");
    }

    public final String zzd() {
        if (this.zzg == 4) {
            return (String) Preconditions.checkNotNull(this.zze);
        }
        throw new IllegalArgumentException("Not a String type");
    }

    public final byte[] zze() {
        if (this.zzg == 5) {
            return (byte[]) Preconditions.checkNotNull(this.zzf);
        }
        throw new IllegalArgumentException("Not a bytes type");
    }

    final void zzf(StringBuilder sb) {
        sb.append("Flag(");
        String str = this.zza;
        sb.append(str);
        sb.append(", ");
        int i10 = this.zzg;
        if (i10 == 1) {
            sb.append(this.zzb);
        } else if (i10 == 2) {
            sb.append(this.zzc);
        } else if (i10 == 3) {
            sb.append(this.zzd);
        } else if (i10 == 4) {
            sb.append("'");
            sb.append((String) Preconditions.checkNotNull(this.zze));
            sb.append("'");
        } else {
            if (i10 != 5) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 16 + String.valueOf(i10).length());
                sb2.append("Invalid type: ");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(i10);
                throw new AssertionError(sb2.toString());
            }
            sb.append("'");
            sb.append(Base64.encodeToString((byte[]) Preconditions.checkNotNull(this.zzf), 3));
            sb.append("'");
        }
        sb.append(", ");
        sb.append(i10);
        sb.append(", ");
        sb.append(this.zzh);
        sb.append(", ");
        sb.append(this.zzi);
        sb.append(")");
    }
}
