package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.base.j;
import com.google.common.base.n;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.t;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzqe {
    private final Context zza;
    private final n zzb;
    private final n zzc;
    private final n zzd;
    private volatile int zze = 0;
    private final CopyOnWriteArrayList zzf = new CopyOnWriteArrayList();
    private final Object zzg = new Object();
    private volatile ListenableFuture zzh = null;

    public zzqe(Context context, n nVar, n nVar2, n nVar3) {
        this.zza = context;
        this.zzb = nVar;
        this.zzc = nVar2;
        this.zzd = nVar3;
    }

    public final ListenableFuture zza(zzabz zzabzVar, boolean z10, zzqc zzqcVar) {
        final ListenableFuture listenableFutureM;
        final zzqm zzqmVar = (zzqm) this.zzc.get();
        if (zzqmVar == null && !z10) {
            return t.h();
        }
        int iZza = zzabzVar.zza();
        j.d(true);
        int i10 = 1 << iZza;
        if ((this.zze & i10) == 0) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.zzf;
            synchronized (copyOnWriteArrayList) {
                try {
                    int i11 = this.zze;
                    if ((i11 & i10) == 0) {
                        copyOnWriteArrayList.add(zzqcVar);
                        this.zze = i10 | i11;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ListenableFuture listenableFuture = this.zzh;
        if (listenableFuture != null) {
            return listenableFuture;
        }
        synchronized (this.zzg) {
            try {
                listenableFutureM = this.zzh;
                if (listenableFutureM == null) {
                    if (zzqmVar == null) {
                        zzqmVar = zzqb.zza;
                    }
                    Context context = this.zza;
                    if (zzky.zzb(context)) {
                        zzpz zzpzVar = zzpz.zza;
                        n nVar = this.zzb;
                        listenableFutureM = t.m(zzky.zzd(context, Executors.callable(zzpzVar, null), (Executor) nVar.get()), new i() { // from class: com.google.android.gms.internal.measurement.zzqa
                            @Override // com.google.common.util.concurrent.i
                            public final /* synthetic */ ListenableFuture apply(Object obj) {
                                return this.zza.zzb(zzqmVar, (Void) obj);
                            }
                        }, (Executor) nVar.get());
                        this.zzh = listenableFutureM;
                    } else {
                        listenableFutureM = (ListenableFuture) j.j(((zzmj) this.zzd.get()).zze(new zzqd(this, zzqmVar)));
                        this.zzh = listenableFutureM;
                    }
                    listenableFutureM.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzpy
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            try {
                                t.d(listenableFutureM);
                            } catch (Exception unused) {
                            }
                        }
                    }, (Executor) this.zzb.get());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listenableFutureM;
    }

    final /* synthetic */ ListenableFuture zzb(zzqm zzqmVar, Void r10) {
        return (ListenableFuture) j.j(((zzmj) this.zzd.get()).zze(new zzqd(this, zzqmVar)));
    }

    final /* synthetic */ CopyOnWriteArrayList zzc() {
        return this.zzf;
    }
}
