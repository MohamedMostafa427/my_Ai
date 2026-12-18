package com.google.android.gms.internal.measurement;

import androidx.recyclerview.widget.RecyclerView;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.a0;
import com.google.common.util.concurrent.e0;
import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.t;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzvm {
    private final zzvg zza;
    private final AtomicLong zzb = new AtomicLong(zzi(RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION));
    private final AtomicReference zzc = new AtomicReference(null);
    private final AtomicReference zzd = new AtomicReference(null);
    private final Executor zze = a0.c(a0.a());
    private final e0 zzf;

    public zzvm(h hVar, Executor executor) {
        e0 e0VarN = e0.n();
        this.zzf = e0VarN;
        zzvg zzvgVar = new zzvg(hVar, executor);
        this.zza = zzvgVar;
        e0VarN.addListener(zzvgVar, a0.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final ListenableFuture zzd(int i10) {
        AtomicReference atomicReference;
        zzvl zzvlVar;
        Executor executorZzb;
        AtomicLong atomicLong = this.zzb;
        if (((int) (atomicLong.get() >>> 32)) > i10) {
            return t.e();
        }
        zzvl zzvlVar2 = new zzvl(i10);
        do {
            atomicReference = this.zzc;
            zzvlVar = (zzvl) atomicReference.get();
            if (zzvlVar != null && zzvlVar.zza() > i10) {
                return t.e();
            }
        } while (!com.facebook.internal.t.a(atomicReference, zzvlVar, zzvlVar2));
        if (((int) (atomicLong.get() >>> 32)) > i10) {
            zzvlVar2.cancel(true);
            com.facebook.internal.t.a(atomicReference, zzvlVar2, null);
            return zzvlVar2;
        }
        zzvg zzvgVar = this.zza;
        h hVarZza = zzvgVar.zza();
        if (hVarZza == null || (executorZzb = zzvgVar.zzb()) == null) {
            zzvlVar2.setFuture(this.zzf);
            return zzvlVar2;
        }
        zzvlVar2.setFuture(t.k(zzxa.zzb(hVarZza), executorZzb));
        return zzvlVar2;
    }

    private static long zzi(int i10, int i11) {
        return (((long) i11) & 4294967295L) | (i10 << 32);
    }

    public final ListenableFuture zza() {
        AtomicLong atomicLong;
        long j10;
        final int i10;
        e0 e0Var = this.zzf;
        if (e0Var.isDone()) {
            return e0Var;
        }
        do {
            atomicLong = this.zzb;
            j10 = atomicLong.get();
            i10 = (int) (j10 >>> 32);
        } while (!atomicLong.compareAndSet(j10, zzi(i10, ((int) j10) + 1)));
        AtomicReference atomicReference = this.zzd;
        final e0 e0VarN = e0.n();
        ListenableFuture listenableFuture = (ListenableFuture) atomicReference.getAndSet(e0VarN);
        e0VarN.setFuture(listenableFuture == null ? t.k(zzxa.zzb(new h() { // from class: com.google.android.gms.internal.measurement.zzvi
            @Override // com.google.common.util.concurrent.h
            public final /* synthetic */ ListenableFuture call() {
                return this.zza.zzd(i10);
            }
        }), a0.a()) : t.c(listenableFuture, Throwable.class, zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zzvh
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zzc(i10, (Throwable) obj);
            }
        }), this.zze));
        final zzvk zzvkVar = new zzvk(this, i10, null);
        e0VarN.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzvj
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzb(e0VarN, zzvkVar);
            }
        }, a0.a());
        return zzvkVar;
    }

    final /* synthetic */ void zzb(e0 e0Var, zzvk zzvkVar) {
        try {
            Object objD = t.d(e0Var);
            e0 e0Var2 = this.zzf;
            e0Var2.set(objD);
            zzvkVar.setFuture(e0Var2);
        } catch (Throwable unused) {
            zzvkVar.setFuture(e0Var);
        }
    }

    final /* synthetic */ ListenableFuture zzc(int i10, Throwable th) {
        return zzd(i10);
    }

    final /* synthetic */ boolean zze() {
        AtomicLong atomicLong;
        long j10;
        int i10;
        int i11;
        boolean z10;
        do {
            atomicLong = this.zzb;
            j10 = atomicLong.get();
            i10 = (int) j10;
            long j11 = j10 >>> 32;
            if (i10 == Integer.MIN_VALUE) {
                StringBuilder sb = new StringBuilder(String.valueOf(j10).length() + 13);
                sb.append("Refcount is: ");
                sb.append(j10);
                throw new AssertionError(sb.toString());
            }
            i11 = (int) j11;
            z10 = i10 == -2147483647;
            if (z10) {
                i11++;
            }
        } while (!atomicLong.compareAndSet(j10, zzi(i11, i10 - 1)));
        return z10;
    }

    final /* synthetic */ zzvg zzf() {
        return this.zza;
    }

    final /* synthetic */ AtomicReference zzg() {
        return this.zzc;
    }
}
