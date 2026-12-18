package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.base.Optional;
import com.google.common.util.concurrent.ExecutionSequencer;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.a0;
import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.t;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzui implements zzuv {
    private final String zza;
    private final ListenableFuture zzb;
    private final zztv zzc;
    private final Executor zzd;
    private final zzru zze;
    private final Optional zzf;
    private final zzwb zzg;
    private final Object zzh = new Object();
    private final ExecutionSequencer zzi = ExecutionSequencer.d();
    private ListenableFuture zzj = null;

    zzui(String str, ListenableFuture listenableFuture, zztv zztvVar, Executor executor, zzru zzruVar, Optional optional, zzwb zzwbVar) {
        this.zza = str;
        this.zzb = t.i(listenableFuture);
        this.zzc = zztvVar;
        this.zzd = a0.c(executor);
        this.zze = zzruVar;
        this.zzf = optional;
        this.zzg = zzwbVar;
    }

    public static zzuw zza() {
        return zztx.zza;
    }

    private final Object zzm(Uri uri) throws IOException {
        try {
            try {
                zzwb zzwbVar = this.zzg;
                String str = this.zza;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 5);
                sb.append("Read ");
                sb.append(str);
                zzwi zzwiVarZza = zzwbVar.zza(sb.toString(), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
                try {
                    InputStream inputStream = (InputStream) this.zze.zza(uri, zzst.zzb());
                    try {
                        zztv zztvVar = this.zzc;
                        zzafc zzafcVar = (zzafc) ((zzve) zztvVar).zzb().zzcj().zza(inputStream, ((zzve) zztvVar).zzc());
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        zzwiVarZza.close();
                        return zzafcVar;
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        zzwiVarZza.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (FileNotFoundException e10) {
                if (this.zze.zzc(uri)) {
                    throw e10;
                }
                return this.zzc.zza();
            }
        } catch (IOException e11) {
            throw zzux.zza(this.zze, uri, e11, this.zza);
        }
    }

    private final void zzn(Uri uri, Object obj) throws IOException {
        Uri uriZza = zzuz.zza(uri, ".tmp");
        try {
            zzwb zzwbVar = this.zzg;
            String str = this.zza;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 6);
            sb.append("Write ");
            sb.append(str);
            zzwi zzwiVarZza = zzwbVar.zza(sb.toString(), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
            try {
                zzse zzseVar = new zzse();
                try {
                    zzru zzruVar = this.zze;
                    zzsw zzswVarZzb = zzsw.zzb();
                    zzswVarZzb.zzc(zzseVar);
                    OutputStream outputStream = (OutputStream) zzruVar.zza(uriZza, zzswVarZzb);
                    try {
                        ((zzafc) obj).zzce(outputStream);
                        zzseVar.zzc();
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        zzwiVarZza.close();
                        this.zze.zzd(uriZza, uri);
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e10) {
                    throw zzux.zza(this.zze, uri, e10, this.zza);
                }
            } catch (Throwable th3) {
                try {
                    zzwiVarZza.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e11) {
            zzru zzruVar2 = this.zze;
            if (zzruVar2.zzc(uriZza)) {
                try {
                    zzruVar2.zzb(uriZza);
                } catch (IOException e12) {
                    e11.addSuppressed(e12);
                }
            }
            throw e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c A[Catch: all -> 0x0013, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:13:0x0016, B:14:0x0018, B:16:0x001c, B:17:0x0033, B:18:0x0035), top: B:25:0x0003, inners: #0 }] */
    @Override // com.google.android.gms.internal.measurement.zzuv
    public final ListenableFuture zzb(final i iVar, final Executor executor, zzuu zzuuVar) {
        final ListenableFuture listenableFuture;
        synchronized (this.zzh) {
            ListenableFuture listenableFuture2 = this.zzj;
            if (listenableFuture2 == null || !listenableFuture2.isDone()) {
                if (this.zzj == null) {
                    this.zzj = t.i(this.zzi.e(zzxa.zzb(new h() { // from class: com.google.android.gms.internal.measurement.zzub
                        @Override // com.google.common.util.concurrent.h
                        public final /* synthetic */ ListenableFuture call() {
                            return this.zza.zzf();
                        }
                    }), this.zzd));
                }
                listenableFuture = this.zzj;
            } else {
                try {
                    t.d(this.zzj);
                } catch (ExecutionException unused) {
                    this.zzj = null;
                }
                if (this.zzj == null) {
                    this.zzj = t.i(this.zzi.e(zzxa.zzb(new h() { // from class: com.google.android.gms.internal.measurement.zzub
                        @Override // com.google.common.util.concurrent.h
                        public final /* synthetic */ ListenableFuture call() {
                            return this.zza.zzf();
                        }
                    }), this.zzd));
                }
                listenableFuture = this.zzj;
            }
            throw th;
        }
        return this.zzi.e(zzxa.zzb(new h() { // from class: com.google.android.gms.internal.measurement.zztz
            @Override // com.google.common.util.concurrent.h
            public final /* synthetic */ ListenableFuture call() {
                final zzui zzuiVar = this.zza;
                final ListenableFuture listenableFutureM = t.m(listenableFuture, new i() { // from class: com.google.android.gms.internal.measurement.zzua
                    @Override // com.google.common.util.concurrent.i
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return zzuiVar.zze(obj);
                    }
                }, a0.a());
                final ListenableFuture listenableFutureM2 = t.m(listenableFutureM, iVar, executor);
                return t.m(listenableFutureM2, zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zzuc
                    @Override // com.google.common.util.concurrent.i
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return zzuiVar.zzg(listenableFutureM, listenableFutureM2, obj);
                    }
                }), a0.a());
            }
        }), a0.a());
    }

    @Override // com.google.android.gms.internal.measurement.zzuv
    public final String zzc() {
        return this.zza;
    }

    final /* synthetic */ ListenableFuture zzd() {
        return t.i(t.m(this.zzb, zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zzug
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zzk((Uri) obj);
            }
        }), this.zzd));
    }

    final /* synthetic */ ListenableFuture zze(Object obj) {
        ListenableFuture listenableFuture;
        synchronized (this.zzh) {
            listenableFuture = this.zzj;
        }
        return listenableFuture;
    }

    final /* synthetic */ ListenableFuture zzf() {
        try {
            return t.g(zzm((Uri) t.d(this.zzb)));
        } catch (IOException e10) {
            zzty zztyVar = new zzty(this, null);
            Optional optional = this.zzf;
            if (optional.c()) {
                return ((e10 instanceof zzsg) || (e10.getCause() instanceof zzsg)) ? t.f(e10) : t.m(((zztf) optional.b()).zza(e10, zztyVar), zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zzue
                    @Override // com.google.common.util.concurrent.i
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return this.zza.zzi((Void) obj);
                    }
                }), this.zzd);
            }
            return t.f(e10);
        }
    }

    final /* synthetic */ ListenableFuture zzg(ListenableFuture listenableFuture, final ListenableFuture listenableFuture2, Object obj) {
        if (t.d(listenableFuture).equals(t.d(listenableFuture2))) {
            return t.g(obj);
        }
        ListenableFuture listenableFutureM = t.m(listenableFuture2, zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zzud
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture apply(Object obj2) {
                return this.zza.zzh(listenableFuture2, obj2);
            }
        }), this.zzd);
        synchronized (this.zzh) {
        }
        return listenableFutureM;
    }

    final /* synthetic */ ListenableFuture zzh(ListenableFuture listenableFuture, Object obj) throws IOException {
        zzn((Uri) t.d(this.zzb), obj);
        synchronized (this.zzh) {
            this.zzj = listenableFuture;
        }
        return t.g(obj);
    }

    final /* synthetic */ ListenableFuture zzi(Void r10) {
        return t.g(zzm((Uri) t.d(this.zzb)));
    }

    final /* synthetic */ ListenableFuture zzj(Object obj) throws IOException {
        zzn((Uri) t.d(this.zzb), obj);
        return t.h();
    }

    final /* synthetic */ ListenableFuture zzk(Uri uri) {
        Uri uriZza = zzuz.zza(uri, ".bak");
        try {
            zzru zzruVar = this.zze;
            if (zzruVar.zzc(uriZza)) {
                zzruVar.zzd(uriZza, uri);
            }
            return t.h();
        } catch (IOException e10) {
            return t.f(e10);
        }
    }

    final /* synthetic */ ListenableFuture zzl(ListenableFuture listenableFuture) {
        return t.m(listenableFuture, zzxa.zzc(new i() { // from class: com.google.android.gms.internal.measurement.zzuf
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zzj(obj);
            }
        }), this.zzd);
    }
}
