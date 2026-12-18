package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.a0;
import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class zzul implements h {
    final /* synthetic */ zzut zza;
    private List zzb;

    /* synthetic */ zzul(zzut zzutVar, byte[] bArr) {
        Objects.requireNonNull(zzutVar);
        this.zza = zzutVar;
    }

    @Override // com.google.common.util.concurrent.h
    public final ListenableFuture call() {
        zzut zzutVar = this.zza;
        zzwi zzwiVarZza = zzutVar.zzi().zza("Initialize ".concat(String.valueOf(zzutVar.zze())), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        try {
            synchronized (zzutVar.zzh()) {
                try {
                    if (this.zzb == null) {
                        this.zzb = zzutVar.zzj();
                        zzutVar.zzk(Collections.EMPTY_LIST);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList(this.zzb.size());
            zzus zzusVar = new zzus(this.zza, null);
            Iterator it = this.zzb.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(((i) it.next()).apply(zzusVar));
                } catch (Exception e10) {
                    arrayList.add(t.f(e10));
                }
            }
            ListenableFuture listenableFutureA = t.o(arrayList).a(new Callable() { // from class: com.google.android.gms.internal.measurement.zzuk
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    this.zza.zza();
                    return null;
                }
            }, a0.a());
            zzwiVarZza.zza(listenableFutureA);
            zzwiVarZza.close();
            return listenableFutureA;
        } catch (Throwable th2) {
            try {
                zzwiVarZza.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    final /* synthetic */ Object zza() {
        synchronized (this.zza.zzh()) {
            this.zzb = null;
        }
        return null;
    }
}
