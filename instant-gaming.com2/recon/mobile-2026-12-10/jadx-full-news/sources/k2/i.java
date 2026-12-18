package k2;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.t;
import java.util.Iterator;
import n2.m0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f14298d = t.i("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ComponentName f14299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.a f14300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f14301c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14302a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            f14302a = iArr;
            try {
                iArr[NetworkType.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14302a[NetworkType.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14302a[NetworkType.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14302a[NetworkType.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14302a[NetworkType.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    i(Context context, androidx.work.a aVar, boolean z10) {
        this.f14300b = aVar;
        this.f14299a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f14301c = z10;
    }

    private static JobInfo.TriggerContentUri b(androidx.work.d.c cVar) {
        return new JobInfo.TriggerContentUri(cVar.a(), cVar.b() ? 1 : 0);
    }

    static int c(NetworkType networkType) {
        int i10 = a.f14302a[networkType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        t.e().a(f14298d, "API version too low. Cannot convert network type value " + networkType);
        return 1;
    }

    static void d(JobInfo.Builder builder, NetworkType networkType) {
        if (Build.VERSION.SDK_INT < 30 || networkType != NetworkType.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(c(networkType));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    JobInfo a(m0 m0Var, int i10) {
        String strL;
        androidx.work.d dVar = m0Var.f15716j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", m0Var.f15707a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", m0Var.g());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", m0Var.o());
        JobInfo.Builder extras = new JobInfo.Builder(i10, this.f14299a).setRequiresCharging(dVar.i()).setRequiresDeviceIdle(dVar.j()).setExtras(persistableBundle);
        NetworkRequest networkRequestD = dVar.d();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 28 || networkRequestD == null) {
            d(extras, dVar.f());
        } else {
            j.a(extras, networkRequestD);
        }
        if (!dVar.j()) {
            extras.setBackoffCriteria(m0Var.f15719m, m0Var.f15718l == BackoffPolicy.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(m0Var.c() - this.f14300b.currentTimeMillis(), 0L);
        if (i11 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!m0Var.f15723q && this.f14301c) {
            extras.setImportantWhileForeground(true);
        }
        if (dVar.g()) {
            Iterator it = dVar.c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(b((androidx.work.d.c) it.next()));
            }
            extras.setTriggerContentUpdateDelay(dVar.b());
            extras.setTriggerContentMaxDelay(dVar.a());
        }
        extras.setPersisted(false);
        int i12 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(dVar.h());
        extras.setRequiresStorageNotLow(dVar.k());
        boolean z10 = m0Var.f15717k > 0;
        boolean z11 = jMax > 0;
        if (i12 >= 31 && m0Var.f15723q && !z10 && !z11) {
            extras.setExpedited(true);
        }
        if (i12 >= 35 && (strL = m0Var.l()) != null) {
            extras.setTraceTag(strL);
        }
        return extras.build();
    }
}
