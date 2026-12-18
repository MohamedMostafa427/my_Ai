package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zzach {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    static int zza(byte[] bArr, int i10, zzacg zzacgVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return zzb(b10, bArr, i11, zzacgVar);
        }
        zzacgVar.zza = b10;
        return i11;
    }

    static int zzb(int i10, byte[] bArr, int i11, zzacg zzacgVar) {
        byte b10 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b10 >= 0) {
            zzacgVar.zza = i13 | (b10 << 7);
            return i12;
        }
        int i14 = i13 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            zzacgVar.zza = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            zzacgVar.zza = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            zzacgVar.zza = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                zzacgVar.zza = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    static int zzc(byte[] bArr, int i10, zzacg zzacgVar) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            zzacgVar.zzb = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & 127)) << i13;
            b10 = b11;
            i12 = i14;
        }
        zzacgVar.zzb = j11;
        return i12;
    }

    static int zzd(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    static long zze(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    static int zzf(byte[] bArr, int i10, zzacg zzacgVar) {
        int iZza = zza(bArr, i10, zzacgVar);
        int i11 = zzacgVar.zza;
        if (i11 < 0) {
            throw new zzaeh("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 == 0) {
            zzacgVar.zzc = "";
            return iZza;
        }
        zzacgVar.zzc = zzagl.zzd(bArr, iZza, i11);
        return iZza + i11;
    }

    static int zzg(byte[] bArr, int i10, zzacg zzacgVar) {
        int iZza = zza(bArr, i10, zzacgVar);
        int i11 = zzacgVar.zza;
        if (i11 < 0) {
            throw new zzaeh("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - iZza) {
            throw new zzaeh("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i11 == 0) {
            zzacgVar.zzc = zzacr.zza;
            return iZza;
        }
        zzacgVar.zzc = zzacr.zzj(bArr, iZza, i11);
        return iZza + i11;
    }

    static int zzh(zzafp zzafpVar, byte[] bArr, int i10, int i11, zzacg zzacgVar) {
        Object objZza = zzafpVar.zza();
        int iZzj = zzj(objZza, zzafpVar, bArr, i10, i11, zzacgVar);
        zzafpVar.zzk(objZza);
        zzacgVar.zzc = objZza;
        return iZzj;
    }

    static int zzi(zzafp zzafpVar, byte[] bArr, int i10, int i11, int i12, zzacg zzacgVar) {
        Object objZza = zzafpVar.zza();
        int iZzk = zzk(objZza, zzafpVar, bArr, i10, i11, i12, zzacgVar);
        zzafpVar.zzk(objZza);
        zzacgVar.zzc = objZza;
        return iZzk;
    }

    static int zzj(Object obj, zzafp zzafpVar, byte[] bArr, int i10, int i11, zzacg zzacgVar) {
        int iZzb = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iZzb = zzb(i12, bArr, iZzb, zzacgVar);
            i12 = zzacgVar.zza;
        }
        int i13 = iZzb;
        if (i12 < 0 || i12 > i11 - i13) {
            throw new zzaeh("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = zzacgVar.zze + 1;
        zzacgVar.zze = i14;
        zzq(i14);
        int i15 = i13 + i12;
        zzafpVar.zzj(obj, bArr, i13, i15, zzacgVar);
        zzacgVar.zze--;
        zzacgVar.zzc = obj;
        return i15;
    }

    static int zzk(Object obj, zzafp zzafpVar, byte[] bArr, int i10, int i11, int i12, zzacg zzacgVar) {
        int i13 = zzacgVar.zze + 1;
        zzacgVar.zze = i13;
        zzq(i13);
        int iZzi = ((zzaff) zzafpVar).zzi(obj, bArr, i10, i11, i12, zzacgVar);
        zzacgVar.zze--;
        zzacgVar.zzc = obj;
        return iZzi;
    }

    static int zzl(int i10, byte[] bArr, int i11, int i12, zzaef zzaefVar, zzacg zzacgVar) {
        zzadv zzadvVar = (zzadv) zzaefVar;
        int iZza = zza(bArr, i11, zzacgVar);
        zzadvVar.zzh(zzacgVar.zza);
        while (iZza < i12) {
            int iZza2 = zza(bArr, iZza, zzacgVar);
            if (i10 != zzacgVar.zza) {
                break;
            }
            iZza = zza(bArr, iZza2, zzacgVar);
            zzadvVar.zzh(zzacgVar.zza);
        }
        return iZza;
    }

    static int zzm(byte[] bArr, int i10, zzaef zzaefVar, zzacg zzacgVar) {
        zzadv zzadvVar = (zzadv) zzaefVar;
        int iZza = zza(bArr, i10, zzacgVar);
        int i11 = zzacgVar.zza + iZza;
        while (iZza < i11) {
            iZza = zza(bArr, iZza, zzacgVar);
            zzadvVar.zzh(zzacgVar.zza);
        }
        if (iZza == i11) {
            return iZza;
        }
        throw new zzaeh("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int zzn(zzafp zzafpVar, int i10, byte[] bArr, int i11, int i12, zzaef zzaefVar, zzacg zzacgVar) {
        int iZzh = zzh(zzafpVar, bArr, i11, i12, zzacgVar);
        zzaefVar.add(zzacgVar.zzc);
        while (iZzh < i12) {
            int iZza = zza(bArr, iZzh, zzacgVar);
            if (i10 != zzacgVar.zza) {
                break;
            }
            iZzh = zzh(zzafpVar, bArr, iZza, i12, zzacgVar);
            zzaefVar.add(zzacgVar.zzc);
        }
        return iZzh;
    }

    static int zzo(int i10, byte[] bArr, int i11, int i12, zzaga zzagaVar, zzacg zzacgVar) {
        if ((i10 >>> 3) == 0) {
            throw new zzaeh("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iZzc = zzc(bArr, i11, zzacgVar);
            zzagaVar.zzk(i10, Long.valueOf(zzacgVar.zzb));
            return iZzc;
        }
        if (i13 == 1) {
            zzagaVar.zzk(i10, Long.valueOf(zze(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iZza = zza(bArr, i11, zzacgVar);
            int i14 = zzacgVar.zza;
            if (i14 < 0) {
                throw new zzaeh("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i14 > bArr.length - iZza) {
                throw new zzaeh("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i14 == 0) {
                zzagaVar.zzk(i10, zzacr.zza);
            } else {
                zzagaVar.zzk(i10, zzacr.zzj(bArr, iZza, i14));
            }
            return iZza + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new zzaeh("Protocol message contained an invalid tag (zero).");
            }
            zzagaVar.zzk(i10, Integer.valueOf(zzd(bArr, i11)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        zzaga zzagaVarZzb = zzaga.zzb();
        int i16 = zzacgVar.zze + 1;
        zzacgVar.zze = i16;
        zzq(i16);
        int i17 = 0;
        while (i11 < i12) {
            int iZza2 = zza(bArr, i11, zzacgVar);
            int i18 = zzacgVar.zza;
            if (i18 == i15) {
                i17 = i18;
                i11 = iZza2;
                break;
            }
            i11 = zzo(i18, bArr, iZza2, i12, zzagaVarZzb, zzacgVar);
            i17 = i18;
        }
        zzacgVar.zze--;
        if (i11 > i12 || i17 != i15) {
            throw new zzaeh("Failed to parse the message.");
        }
        zzagaVar.zzk(i10, zzagaVarZzb);
        return i11;
    }

    static int zzp(int i10, byte[] bArr, int i11, int i12, zzacg zzacgVar) {
        if ((i10 >>> 3) == 0) {
            throw new zzaeh("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return zzc(bArr, i11, zzacgVar);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return zza(bArr, i11, zzacgVar) + zzacgVar.zza;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new zzaeh("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = zza(bArr, i11, zzacgVar);
            i15 = zzacgVar.zza;
            if (i15 == i14) {
                break;
            }
            i11 = zzp(i15, bArr, i11, i12, zzacgVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw new zzaeh("Failed to parse the message.");
        }
        return i11;
    }

    private static void zzq(int i10) throws zzaeh {
        if (i10 >= zzb) {
            throw new zzaeh("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
