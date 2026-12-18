package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.facebook.internal.t;
import com.google.common.base.Optional;
import com.google.common.base.Suppliers;
import com.google.common.base.j;
import com.google.common.base.n;
import com.google.common.util.concurrent.z;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzlk {
    public static final /* synthetic */ int zza = 0;
    private static final Object zzb = new Object();
    private static final AtomicReference zzc = new AtomicReference();
    private static volatile zzlk zzd = null;
    private static volatile zzlk zze = null;
    private static final n zzf = Suppliers.a(zzlp.zza);
    private final zzoh zzg = new zzol();
    private final Context zzh;
    private final n zzi;
    private final n zzj;
    private final n zzk;
    private final n zzl;
    private final zzrf zzm;
    private final n zzn;
    private final zzqe zzo;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface zza {
        Optional zza();
    }

    /* synthetic */ zzlk(Context context, n nVar, n nVar2, final n nVar3, n nVar4, n nVar5, byte[] bArr) {
        Context applicationContext = context.getApplicationContext();
        j.j(applicationContext);
        j.j(nVar);
        j.j(nVar2);
        j.j(nVar3);
        j.j(nVar4);
        j.j(nVar5);
        n nVarA = Suppliers.a(nVar);
        n nVarA2 = Suppliers.a(nVar2);
        n nVarA3 = Suppliers.a(new n() { // from class: com.google.android.gms.internal.measurement.zzlq
            @Override // com.google.common.base.n
            public final /* synthetic */ Object get() {
                int i10 = zzlk.zza;
                return (zzqm) ((Optional) nVar3.get()).f();
            }
        });
        n nVarA4 = Suppliers.a(nVar4);
        n nVarA5 = Suppliers.a(nVar5);
        this.zzh = applicationContext;
        this.zzi = nVarA;
        this.zzj = nVarA2;
        this.zzk = nVarA3;
        this.zzl = nVarA4;
        this.zzm = new zzrf(applicationContext, nVarA, nVarA4, nVarA2);
        this.zzn = nVarA5;
        this.zzo = new zzqe(applicationContext, nVarA, nVarA3, nVarA2);
    }

    public static void zza(Context context) {
        Context applicationContext;
        if (zzc.get() != null) {
            return;
        }
        try {
            applicationContext = context.getApplicationContext();
        } catch (NullPointerException unused) {
            zzl();
            zzlz.zza(Level.WARNING, (Executor) zzf.get(), "context.getApplicationContext() yielded NullPointerException", new Object[0]);
            applicationContext = null;
        }
        if (applicationContext != null) {
            t.a(zzc, null, applicationContext);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzlk zzb() {
        boolean z10;
        zzlk zzlkVar;
        zzls.zza();
        zzls.zzc();
        Context context = (Context) zzc.get();
        if (context == null) {
            zzls.zzb();
            throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
        }
        zzlk zzlkVar2 = zzd;
        if (zzlkVar2 != null) {
            return zzlkVar2;
        }
        final Context context2 = context.getApplicationContext();
        try {
            kotlin.jvm.internal.j.f(context2, "context");
            kotlin.jvm.internal.j.f(zza.class, "singletonEntryPoint");
            Object applicationContext = context2.getApplicationContext();
            kotlin.jvm.internal.j.e(applicationContext, "getApplicationContext(...)");
            if (!(applicationContext instanceof zzagp)) {
                Class<?> cls = applicationContext.getClass();
                new StringBuilder(String.valueOf(cls).length() + 72);
                cls.toString();
                throw new IllegalStateException("Given application context does not implement GeneratedComponentManager: ".concat(String.valueOf(cls)));
            }
            try {
                Object objCast = zza.class.cast(((zzagp) applicationContext).zza());
                kotlin.jvm.internal.j.c(objCast);
                Optional optionalZza = ((zza) objCast).zza();
                z10 = true;
                try {
                    if (optionalZza.c()) {
                        return (zzlk) optionalZza.b();
                    }
                } catch (IllegalStateException unused) {
                }
            } catch (ClassCastException e10) {
                throw new IllegalStateException("Failed to get an entry point. Did you mark your interface with @SingletonEntryPoint?", e10);
            }
        } catch (IllegalStateException unused2) {
            z10 = false;
        }
        synchronized (zzb) {
            try {
                if (zzd != null) {
                    zzlkVar = zzd;
                } else {
                    Optional optionalA = Optional.a();
                    boolean z11 = context2 instanceof zza;
                    if (z11) {
                        optionalA = ((zza) context2).zza();
                    }
                    zzlkVar = (zzlk) optionalA.e(new n() { // from class: com.google.android.gms.internal.measurement.zzll
                        @Override // com.google.common.base.n
                        public final /* synthetic */ Object get() {
                            int i10 = zzlk.zza;
                            zzlj zzljVar = new zzlj(null);
                            zzljVar.zza(context2);
                            return zzljVar.zzb();
                        }
                    });
                    zzd = zzlkVar;
                    if (!z10 && !z11) {
                        zzlz.zza(Level.CONFIG, zzlkVar.zzg(), "Application doesn't implement PhenotypeApplication interface, falling back to globally set context. See go/phenotype-flag#process-stable-init for more info.", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzlkVar;
    }

    public static boolean zzl() {
        zzls.zzb();
        if (zzc.get() == null) {
            zzls.zzd();
        }
        return false;
    }

    public final Context zzc() {
        return this.zzh;
    }

    public final zzrf zzd() {
        return this.zzm;
    }

    public final Optional zze() {
        return (Optional) this.zzn.get();
    }

    public final zzqe zzf() {
        return this.zzo;
    }

    public final z zzg() {
        return (z) this.zzi.get();
    }

    public final zzmj zzh() {
        return (zzmj) this.zzj.get();
    }

    public final zzru zzi() {
        return (zzru) this.zzl.get();
    }

    public final zzqm zzj() {
        return (zzqm) this.zzk.get();
    }

    public final zzoh zzk() {
        return this.zzg;
    }
}
