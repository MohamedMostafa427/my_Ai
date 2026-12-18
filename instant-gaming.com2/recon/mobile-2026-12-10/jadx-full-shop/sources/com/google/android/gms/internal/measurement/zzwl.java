package com.google.android.gms.internal.measurement;

import androidx.collection.t;
import com.google.common.base.j;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class zzwl {
    private static final zzwj zza = zzwj.zza(Boolean.class);
    private final zzwl zzb;
    private final t zzc;
    private boolean zzd = false;

    /* synthetic */ zzwl(zzwl zzwlVar, t tVar, byte[] bArr) {
        if (zzwlVar != null) {
            j.d(zzwlVar.zzd);
        }
        this.zzb = zzwlVar;
        this.zzc = tVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static zzwl zza(zzwl zzwlVar, zzwl zzwlVar2) {
        if (zzwlVar.zzc()) {
            return zzwlVar2;
        }
        if (zzwlVar2.zzc()) {
            return zzwlVar;
        }
        ImmutableSet<zzwl> immutableSetV = ImmutableSet.v(zzwlVar, zzwlVar2);
        if (immutableSetV.isEmpty()) {
            return zzwk.zza;
        }
        if (immutableSetV.size() == 1) {
            return (zzwl) immutableSetV.iterator().next();
        }
        int size = 0;
        for (zzwl zzwlVar3 : immutableSetV) {
            do {
                size += zzwlVar3.zzc.size();
                zzwlVar3 = zzwlVar3.zzb;
            } while (zzwlVar3 != null);
        }
        if (size == 0) {
            return zzwk.zza;
        }
        t tVar = new t(size);
        for (zzwl zzwlVar4 : immutableSetV) {
            do {
                int i10 = 0;
                while (true) {
                    t tVar2 = zzwlVar4.zzc;
                    if (i10 >= tVar2.size()) {
                        break;
                    }
                    j.g(tVar.put((zzwj) tVar2.g(i10), tVar2.k(i10)) == null, "Duplicate bindings: %s", tVar2.g(i10));
                    i10++;
                }
                zzwlVar4 = zzwlVar4.zzb;
            } while (zzwlVar4 != null);
        }
        return new zzwk(null, tVar, 0 == true ? 1 : 0).zzb();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanExtras<");
        for (zzwl zzwlVar = this; zzwlVar != null; zzwlVar = zzwlVar.zzb) {
            for (int i10 = 0; i10 < zzwlVar.zzc.size(); i10++) {
                sb.append("[");
                sb.append(this.zzc.k(i10));
                sb.append("], ");
            }
        }
        sb.append(">");
        return sb.toString();
    }

    final zzwl zzb() {
        if (this.zzd) {
            throw new IllegalStateException("Already frozen");
        }
        this.zzd = true;
        zzwl zzwlVar = this.zzb;
        return (zzwlVar == null || !this.zzc.isEmpty()) ? this : zzwlVar;
    }

    public final boolean zzc() {
        return this == zzwk.zza;
    }

    final boolean zzd(zzwj zzwjVar) {
        if (this.zzc.containsKey(zzwjVar)) {
            return true;
        }
        zzwl zzwlVar = this.zzb;
        return zzwlVar != null && zzwlVar.zzd(zzwjVar);
    }

    final boolean zze() {
        return this.zzd;
    }

    final /* synthetic */ t zzg() {
        return this.zzc;
    }

    final /* synthetic */ boolean zzh() {
        return this.zzd;
    }
}
