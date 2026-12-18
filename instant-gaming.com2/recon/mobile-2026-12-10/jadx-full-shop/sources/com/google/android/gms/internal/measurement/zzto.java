package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.a0;
import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.k;
import com.google.common.util.concurrent.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzto implements i {
    public static final /* synthetic */ int zza = 0;
    private final List zzb;
    private final Executor zzc;

    private zzto(List list, Executor executor) {
        this.zzb = list;
        this.zzc = executor;
    }

    public static zzto zza(List list, Executor executor) {
        return new zzto(list, executor);
    }

    @Override // com.google.common.util.concurrent.i
    public final /* bridge */ /* synthetic */ ListenableFuture apply(Object obj) {
        List list = this.zzb;
        zzth zzthVar = (zzth) obj;
        final int size = list.size();
        final ArrayList arrayList = new ArrayList(size);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((zztj) it.next()).zza());
        }
        return t.m(zzthVar.zza(zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zztn
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture apply(Object obj2) {
                return this.zza.zzb(arrayList, size, (zzafc) obj2);
            }
        }), a0.a()), zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zztk
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture apply(Object obj2) {
                return this.zza.zzc(size, arrayList, obj2);
            }
        }), a0.a());
    }

    final /* synthetic */ ListenableFuture zzb(final List list, final int i10, final zzafc zzafcVar) {
        return t.n(list).b(zzxa.zzb(new h() { // from class: com.google.android.gms.internal.measurement.zztl
            @Override // com.google.common.util.concurrent.h
            public final /* synthetic */ ListenableFuture call() {
                return this.zza.zzd(zzafcVar, i10, list);
            }
        }), this.zzc);
    }

    final /* synthetic */ ListenableFuture zzc(int i10, List list, Object obj) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            if (((Boolean) t.d((Future) list.get(i11))).booleanValue()) {
                arrayList.add(((zztj) this.zzb.get(i11)).zzb());
            }
        }
        return t.o(arrayList).a(k.b(null), a0.a());
    }

    final /* synthetic */ ListenableFuture zzd(zzafc zzafcVar, int i10, List list) {
        ListenableFuture listenableFutureG = t.g(zzafcVar);
        for (int i11 = 0; i11 < i10; i11++) {
            if (((Boolean) t.d((Future) list.get(i11))).booleanValue()) {
                final zztj zztjVar = (zztj) this.zzb.get(i11);
                listenableFutureG = t.m(listenableFutureG, zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zztm
                    @Override // com.google.common.util.concurrent.i
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return zztjVar.zzc();
                    }
                }), a0.a());
            }
        }
        return listenableFutureG;
    }
}
