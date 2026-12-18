package com.google.android.gms.internal.measurement;

import com.google.common.base.l;
import com.google.common.util.concurrent.ExecutionSequencer;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.a0;
import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.t;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class zzut {
    private final String zza;
    private final ListenableFuture zzb;
    private final zzuv zzc;
    private final zzvm zze;
    private final zzvm zzf = new zzvm(new zzul(this, null), a0.a());
    private final Object zzg = new Object();
    private List zzi = new ArrayList();
    private final ExecutionSequencer zzd = ExecutionSequencer.d();
    private final zzwb zzh = zzwb.zzb();

    zzut(zzuv zzuvVar, zzvc zzvcVar, ListenableFuture listenableFuture, boolean z10, String str) {
        this.zzc = zzuvVar;
        this.zzb = listenableFuture;
        this.zza = zzuvVar.zzc();
        final zzui zzuiVar = (zzui) zzuvVar;
        this.zze = new zzvm(new h() { // from class: com.google.android.gms.internal.measurement.zzuh
            @Override // com.google.common.util.concurrent.h
            public final /* synthetic */ ListenableFuture call() {
                return zzuiVar.zzd();
            }
        }, a0.a());
        zza(new i() { // from class: com.google.android.gms.internal.measurement.zzuq
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zzc((zzth) obj);
            }
        });
    }

    public final void zza(i iVar) {
        synchronized (this.zzg) {
            this.zzi.add(iVar);
        }
    }

    public final ListenableFuture zzb(final com.google.common.base.c cVar, final Executor executor) {
        final i iVarZzc = zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zzuo
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return t.g(cVar.apply(obj));
            }
        });
        l.c(zzxh.zza());
        zzwi zzwiVarZza = this.zzh.zza("Update ".concat(String.valueOf(this.zza)), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        try {
            final ListenableFuture listenableFutureZza = this.zzf.zza();
            ExecutionSequencer executionSequencer = this.zzd;
            executionSequencer.e(new h() { // from class: com.google.android.gms.internal.measurement.zzum
                @Override // com.google.common.util.concurrent.h
                public final /* synthetic */ ListenableFuture call() {
                    return listenableFutureZza;
                }
            }, a0.a());
            ListenableFuture listenableFutureE = executionSequencer.e(zzxa.zzb(new h() { // from class: com.google.android.gms.internal.measurement.zzun
                @Override // com.google.common.util.concurrent.h
                public final /* synthetic */ ListenableFuture call() {
                    final zzut zzutVar = this.zza;
                    final i iVar = iVarZzc;
                    final Executor executor2 = executor;
                    return t.m(listenableFutureZza, zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zzup
                        @Override // com.google.common.util.concurrent.i
                        public final /* synthetic */ ListenableFuture apply(Object obj) {
                            return zzutVar.zzd(iVar, executor2, obj);
                        }
                    }), a0.a());
                }
            }), a0.a());
            t.propagateCancellation(listenableFutureE, listenableFutureZza);
            t.i(this.zzb);
            ListenableFuture listenableFutureZza2 = zzuy.zza(listenableFutureE);
            zzwiVarZza.zza(listenableFutureZza2);
            zzwiVarZza.close();
            return listenableFutureZza2;
        } catch (Throwable th) {
            try {
                zzwiVarZza.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final /* synthetic */ ListenableFuture zzc(zzth zzthVar) {
        return this.zze.zza();
    }

    final /* synthetic */ ListenableFuture zzd(i iVar, Executor executor, Object obj) {
        return this.zzc.zzb(iVar, executor, null);
    }

    final /* synthetic */ String zze() {
        return this.zza;
    }

    final /* synthetic */ zzuv zzf() {
        return this.zzc;
    }

    final /* synthetic */ zzvm zzg() {
        return this.zze;
    }

    final /* synthetic */ Object zzh() {
        return this.zzg;
    }

    final /* synthetic */ zzwb zzi() {
        return this.zzh;
    }

    final /* synthetic */ List zzj() {
        return this.zzi;
    }

    final /* synthetic */ void zzk(List list) {
        this.zzi = list;
    }
}
