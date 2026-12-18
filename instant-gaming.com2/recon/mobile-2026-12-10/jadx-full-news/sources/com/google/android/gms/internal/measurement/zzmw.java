package com.google.android.gms.internal.measurement;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.Maps;
import com.google.common.collect.q;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzmw {
    private static final zzmw zza = new zzmw(ImmutableSortedSet.L());
    private final ImmutableSortedSet zzb;

    zzmw(ImmutableSortedSet immutableSortedSet) {
        this.zzb = immutableSortedSet;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0109  */
    public static zzmw zza(zzmw zzmwVar, ImmutableMap immutableMap) {
        long j10;
        if (immutableMap.isEmpty()) {
            return zzmwVar;
        }
        HashMap mapC = Maps.c(immutableMap);
        ImmutableSortedSet immutableSortedSet = zzmwVar.zzb;
        ImmutableSortedSet.a aVarK = ImmutableSortedSet.K();
        q it = immutableSortedSet.iterator();
        while (it.hasNext()) {
            zzmv zzmvVar = (zzmv) it.next();
            Object objRemove = mapC.remove(zzmvVar.zza());
            if (objRemove == null) {
                aVarK.a(zzmvVar);
            } else if (objRemove instanceof String) {
                aVarK.a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 4, 0L, objRemove));
            } else if (objRemove instanceof byte[]) {
                aVarK.a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 5, 0L, objRemove));
            } else if (objRemove instanceof Boolean) {
                aVarK.a(new zzmv(zzmvVar.zza, zzmvVar.zzb, ((Boolean) objRemove).booleanValue() ? 1 : 0, 0L, null));
            } else if (objRemove instanceof Long) {
                aVarK.a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 2, ((Long) objRemove).longValue(), null));
            } else {
                if (!(objRemove instanceof Double)) {
                    String strZza = zzmvVar.zza();
                    String string = objRemove.toString();
                    StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 46 + string.length());
                    sb.append("Cannot serialize override for existing flag ");
                    sb.append(strZza);
                    sb.append(": ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                aVarK.a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 3, Double.doubleToRawLongBits(((Double) objRemove).doubleValue()), null));
            }
        }
        for (String str : mapC.keySet()) {
            Object obj = mapC.get(str);
            int length = str.length();
            if (length > 19 || length == 0) {
                j10 = 0;
                break;
            }
            boolean z10 = false;
            long jCharAt = str.charAt(0) - '0';
            if (jCharAt < 1 || jCharAt > 9) {
                j10 = 0;
                break;
            }
            int i10 = 1;
            while (true) {
                if (i10 >= length) {
                    if (jCharAt >= 0 && jCharAt <= 2305843009213693951L) {
                        j10 = jCharAt;
                        break;
                    }
                    break;
                }
                int iCharAt = str.charAt(i10) - '0';
                if (!((iCharAt > 9) | (iCharAt < 0 ? true : z10))) {
                    jCharAt = (jCharAt * 10) + ((long) iCharAt);
                    i10++;
                    z10 = false;
                }
                j10 = 0;
                break;
            }
            String str2 = j10 == 0 ? str : null;
            if (obj instanceof String) {
                aVarK.a(new zzmv(j10, str2, 4, 0L, obj));
            } else if (obj instanceof byte[]) {
                aVarK.a(new zzmv(j10, str2, 5, 0L, obj));
            } else if (obj instanceof Boolean) {
                aVarK.a(new zzmv(j10, str2, ((Boolean) obj).booleanValue() ? 1 : 0, 0L, null));
            } else if (obj instanceof Long) {
                aVarK.a(new zzmv(j10, str2, 2, ((Long) obj).longValue(), null));
            } else {
                if (!(obj instanceof Double)) {
                    String strValueOf = String.valueOf(obj);
                    StringBuilder sb2 = new StringBuilder(str.length() + 28 + strValueOf.length());
                    sb2.append("Cannot serialize override ");
                    sb2.append(str);
                    sb2.append(": ");
                    sb2.append(strValueOf);
                    throw new IllegalStateException(sb2.toString());
                }
                aVarK.a(new zzmv(j10, str2, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
            }
        }
        return new zzmw(aVarK.m());
    }

    public static zzmw zzb() {
        return zza;
    }

    public static zzmw zzd(zzacv zzacvVar) throws zzaeh {
        long j10;
        String strZzl;
        zzmv zzmvVar;
        int iZzx = zzacvVar.zzx();
        if (iZzx < 0) {
            throw new zzaeh("Negative number of flags");
        }
        ImmutableSortedSet.a aVarK = ImmutableSortedSet.K();
        long j11 = 0;
        for (int i10 = 0; i10 < iZzx; i10++) {
            long jZzz = zzacvVar.zzz();
            int i11 = (int) jZzz;
            long j12 = jZzz >>> 3;
            if (j12 == 0) {
                j10 = 0;
                strZzl = zzacvVar.zzl();
            } else {
                long j13 = j12 + j11;
                if (j13 > 2305843009213693951L) {
                    throw new zzaeh("Flag name larger than max size");
                }
                j10 = j13;
                strZzl = null;
            }
            int i12 = i11 & 7;
            if (i12 == 0 || i12 == 1) {
                zzmvVar = new zzmv(j10, strZzl, i12, 0L, null);
            } else if (i12 == 2) {
                zzmvVar = new zzmv(j10, strZzl, i12, zzacvVar.zzz(), null);
            } else if (i12 == 3) {
                zzmvVar = new zzmv(j10, strZzl, i12, Double.doubleToRawLongBits(zzacvVar.zzd()), null);
            } else if (i12 == 4) {
                zzmvVar = new zzmv(j10, strZzl, i12, 0L, zzacvVar.zzl());
            } else {
                if (i12 != 5) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i12).length() + 23);
                    sb.append("Unrecognized flag type ");
                    sb.append(i12);
                    throw new zzaeh(sb.toString());
                }
                zzmvVar = new zzmv(j10, strZzl, i12, 0L, zzacvVar.zzo());
            }
            long j14 = zzmvVar.zza;
            if (j14 != 0) {
                j11 = j14;
            }
            aVarK.a(zzmvVar);
        }
        return new zzmw(aVarK.m());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzmw) {
            return this.zzb.equals(((zzmw) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final void zzc(ImmutableMap.a aVar) {
        q it = this.zzb.iterator();
        while (it.hasNext()) {
            zzmv zzmvVar = (zzmv) it.next();
            aVar.f(zzmvVar.zza(), zzmvVar.zzb());
        }
    }

    public final ImmutableSortedSet zze() {
        return this.zzb;
    }

    public final int zzf() {
        return this.zzb.size();
    }
}
