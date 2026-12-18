package com.google.android.gms.internal.measurement;

import android.os.Process;
import com.google.common.base.n;
import com.google.common.util.concurrent.z;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzqi implements zzqm {
    private static boolean zza;
    private final n zzb;
    private final int zzc;
    private final n zzd;

    public zzqi(n nVar, int i10) {
        zzqh zzqhVar = zzqh.zza;
        this.zzb = nVar;
        this.zzc = Math.max(5, 10);
        this.zzd = zzqhVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzqm
    public final void zza() {
        synchronized (zzqi.class) {
            try {
                if (!zza) {
                    Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.measurement.zzqg
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zzb();
                        }
                    };
                    long j10 = this.zzc;
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    z zVar = (z) this.zzb.get();
                    zzpx.zza(zVar.schedule((Runnable) new zzqf(this, runnable, zVar, j10, timeUnit), j10, timeUnit));
                    zza = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ void zzb() {
        if (((Boolean) this.zzd.get()).booleanValue()) {
            Process.killProcess(Process.myPid());
            System.exit(0);
        }
    }
}
