package com.google.android.gms.internal.measurement;

import com.google.android.apps.common.proguard.SideEffectFree;
import com.google.common.base.j;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpo {
    private final AtomicReferenceArray zza;
    private final zzog zzb;

    public zzpo(zzog zzogVar, int i10) {
        this.zzb = zzogVar;
        this.zza = new AtomicReferenceArray(i10);
    }

    @SideEffectFree
    public final zzom zza(int i10, String str, boolean z10) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(i10);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzomVarZza = this.zzb.zza(str, z10);
        return !b.a(atomicReferenceArray, i10, null, zzomVarZza) ? (zzom) j.j((zzom) atomicReferenceArray.get(i10)) : zzomVarZza;
    }

    @SideEffectFree
    public final zzom zzb(int i10, String str, long j10) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(i10);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzomVarZzb = this.zzb.zzb(str, j10);
        return !b.a(atomicReferenceArray, i10, null, zzomVarZzb) ? (zzom) j.j((zzom) atomicReferenceArray.get(i10)) : zzomVarZzb;
    }

    @SideEffectFree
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

    @SideEffectFree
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
