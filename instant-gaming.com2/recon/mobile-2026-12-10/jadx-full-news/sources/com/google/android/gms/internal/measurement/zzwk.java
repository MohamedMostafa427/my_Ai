package com.google.android.gms.internal.measurement;

import androidx.collection.t;
import com.google.common.base.j;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class zzwk extends zzwl {
    static final zzwl zza;
    static final zzwl zzb;

    static {
        zzwl zzwlVarZzb = new zzwk(null, new t(0)).zzb();
        zza = zzwlVarZzb;
        zzwk zzwkVar = new zzwk(zzwlVarZzb, new t(), null);
        boolean z10 = !zzwkVar.zzh();
        Boolean bool = Boolean.TRUE;
        j.q(z10, "Can't mutate after handing to trace");
        j.j(bool);
        zzwj zzwjVar = zzwl.zza;
        j.q(!zzwkVar.zzd(zzwjVar), "Key already present");
        zzwkVar.zzg().put(zzwjVar, bool);
        zzb = zzwkVar.zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private zzwk(zzwl zzwlVar, t tVar) {
        super(null, tVar, 0 == true ? 1 : 0);
    }

    /* synthetic */ zzwk(zzwl zzwlVar, t tVar, byte[] bArr) {
        super(zzwlVar, tVar, null);
    }
}
