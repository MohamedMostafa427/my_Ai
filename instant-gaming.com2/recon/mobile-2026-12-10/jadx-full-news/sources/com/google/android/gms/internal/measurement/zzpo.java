package com.google.android.gms.internal.measurement;

import com.google.common.base.j;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzpo {
    private final AtomicReferenceArray zza;
    private final zzog zzb;

    public zzpo(zzog zzogVar, int i10) {
        this.zzb = zzogVar;
        this.zza = new AtomicReferenceArray(i10);
    }

    public final zzom zza(int i10, String str, boolean z10) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(i10);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzomVarZza = this.zzb.zza(str, z10);
        return !b.a(atomicReferenceArray, i10, null, zzomVarZza) ? (zzom) j.j((zzom) atomicReferenceArray.get(i10)) : zzomVarZza;
    }

    public final zzom zzb(int i10, String str, long j10) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(i10);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzomVarZzb = this.zzb.zzb(str, j10);
        return !b.a(atomicReferenceArray, i10, null, zzomVarZzb) ? (zzom) j.j((zzom) atomicReferenceArray.get(i10)) : zzomVarZzb;
    }

    public final zzom zzc(int i10, String str, double d10) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVarZzc = (zzom) atomicReferenceArray.get(2);
        if (zzomVarZzc == null) {
            zzomVarZzc = this.zzb.zzc("measurement.test.double_flag", -3.0d);
            if (!b.a(atomicReferenceArray, 2, null, zzomVarZzc)) {
                return (zzom) j.j((zzom) atomicReferenceArray.get(2));
            }
        }
        return zzomVarZzc;
    }

    public final zzom zzd(int i10, String str, String str2) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(i10);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzomVarZzd = this.zzb.zzd(str, str2);
        return !b.a(atomicReferenceArray, i10, null, zzomVarZzd) ? (zzom) j.j((zzom) atomicReferenceArray.get(i10)) : zzomVarZzd;
    }
}
