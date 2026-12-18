package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import com.google.common.base.Suppliers;
import com.google.common.base.j;
import com.google.common.base.n;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.t;
import com.google.common.util.concurrent.z;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzrf {
    private static final Object zza = new Object();
    private static final Object zzb = new Object();
    private final Context zzc;
    private final n zzd;
    private final n zze;
    private final n zzf;
    private final n zzg;
    private final n zzh;
    private final Uri zzi;
    private volatile zzni zzj;
    private final Uri zzk;
    private volatile zznk zzl;

    public zzrf(Context context, final n nVar, n nVar2, n nVar3) {
        this.zzc = context;
        this.zze = nVar;
        this.zzd = nVar3;
        this.zzf = nVar2;
        zzrz zzrzVarZza = zzsa.zza(context);
        zzrzVarZza.zzb("phenotype_storage_info");
        zzrzVarZza.zzc("storage-info.pb");
        this.zzi = zzrzVarZza.zzd();
        zzrz zzrzVarZza2 = zzsa.zza(context);
        zzrzVarZza2.zzb("phenotype_storage_info");
        zzrzVarZza2.zzc("device-encrypted-storage-info.pb");
        if (zzky.zza()) {
            zzrzVarZza2.zza();
        }
        this.zzk = zzrzVarZza2.zzd();
        this.zzg = Suppliers.a(new n() { // from class: com.google.android.gms.internal.measurement.zzre
            @Override // com.google.common.base.n
            public final /* synthetic */ Object get() {
                return this.zza.zzd();
            }
        });
        this.zzh = Suppliers.a(new n() { // from class: com.google.android.gms.internal.measurement.zzqy
            @Override // com.google.common.base.n
            public final /* synthetic */ Object get() {
                return ((z) j.j((z) nVar.get())).schedule((Callable) zzrd.zza, 10000L, TimeUnit.MILLISECONDS);
            }
        });
    }

    private final zzni zzg() {
        zzni zzniVarZzp;
        zzni zzniVar = this.zzj;
        if (zzniVar != null) {
            return zzniVar;
        }
        synchronized (zza) {
            try {
                zzniVarZzp = this.zzj;
                if (zzniVarZzp == null) {
                    zzniVarZzp = zzni.zzp();
                    if (zzky.zzc(this.zzc)) {
                        zzss zzssVarZzb = zzss.zzb(zzniVarZzp);
                        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                        try {
                            try {
                                zzni zzniVar2 = (zzni) ((zzru) this.zzf.get()).zza(this.zzi, zzssVarZzb);
                                StrictMode.setThreadPolicy(threadPolicy);
                                zzniVarZzp = zzniVar2;
                            } catch (Throwable th) {
                                StrictMode.setThreadPolicy(threadPolicy);
                                throw th;
                            }
                        } catch (IOException unused) {
                            StrictMode.setThreadPolicy(threadPolicy);
                        }
                        this.zzj = zzniVarZzp;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zzniVarZzp;
    }

    public final ListenableFuture zza() {
        if (zzky.zzb(this.zzc) || zzg().zze() + TimeUnit.HOURS.toMillis(24L) >= System.currentTimeMillis()) {
            return t.h();
        }
        return com.google.common.util.concurrent.n.o(t.i((ListenableFuture) this.zzh.get())).q(new i() { // from class: com.google.android.gms.internal.measurement.zzrc
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zzf((Void) obj);
            }
        }, (z) j.j((z) this.zze.get()));
    }

    public final boolean zzb(boolean z10, zzabz zzabzVar) {
        zzni zzniVarZzg = zzg();
        return zzniVarZzg.zzc() && zzniVarZzg.zzi().contains(zzabzVar);
    }

    public final zzqn zzc(boolean z10) {
        zzni zzniVarZzg = zzg();
        return new zzqn(zzniVarZzg.zzc(), ImmutableList.t(zzniVarZzg.zzi()), zzniVarZzg.zzb(), zzniVarZzg.zzd(), (zzniVarZzg.zzj() && zzniVarZzg.zzk().zzb() == ((long) Build.VERSION.SDK_INT)) ? zzniVarZzg.zzk().zza() : "", ImmutableList.t(zzniVarZzg.zzf()), ImmutableList.t(zzniVarZzg.zzh()), zzniVarZzg.zza(), zzniVarZzg.zzm(), zzniVarZzg.zzl(), zzniVarZzg.zzn());
    }

    final /* synthetic */ ListenableFuture zzd() {
        z zVar = (z) j.j((z) this.zze.get());
        final com.google.common.util.concurrent.n nVarP = com.google.common.util.concurrent.n.o(((zzmj) j.j((zzmj) this.zzd.get())).zzd()).n(zzmk.class, zzqz.zza, zVar).p(new com.google.common.base.c() { // from class: com.google.android.gms.internal.measurement.zzra
            @Override // com.google.common.base.c
            public final /* synthetic */ Object apply(Object obj) {
                this.zza.zze((zzno) obj);
                return null;
            }
        }, zVar);
        nVarP.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzrb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    t.d(nVarP);
                } catch (Exception unused) {
                }
            }
        }, zVar);
        return nVarP;
    }

    final /* synthetic */ Void zze(zzno zznoVar) {
        zzse zzseVar = new zzse();
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().build());
        try {
            try {
                synchronized (zza) {
                    zzru zzruVar = (zzru) this.zzf.get();
                    Uri uri = this.zzi;
                    zzsv zzsvVarZzb = zzsv.zzb(zznoVar.zza());
                    zzsvVarZzb.zzc(zzseVar);
                    zzruVar.zza(uri, zzsvVarZzb);
                    this.zzj = zznoVar.zza();
                }
                synchronized (zzb) {
                    zzru zzruVar2 = (zzru) this.zzf.get();
                    Uri uri2 = this.zzk;
                    zzsv zzsvVarZzb2 = zzsv.zzb(zznoVar.zzb());
                    zzsvVarZzb2.zzc(zzseVar);
                    zzruVar2.zza(uri2, zzsvVarZzb2);
                    this.zzl = zznoVar.zzb();
                }
                StrictMode.setThreadPolicy(threadPolicy);
                return null;
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicy);
            throw th;
        }
    }

    final /* synthetic */ ListenableFuture zzf(Void r10) {
        return t.i((ListenableFuture) this.zzg.get());
    }
}
