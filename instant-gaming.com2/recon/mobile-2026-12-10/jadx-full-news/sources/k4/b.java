package k4;

import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.z;
import j4.i;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f14326a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f14327b = Process.myUid();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ScheduledExecutorService f14328c = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f14329d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Runnable f14330e = new Runnable() { // from class: k4.a
        @Override // java.lang.Runnable
        public final void run() {
            b.b();
        }
    };

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b() {
        if (m4.a.c(b.class)) {
            return;
        }
        try {
            Object systemService = z.m().getSystemService("activity");
            k.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            c((ActivityManager) systemService);
        } catch (Exception unused) {
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }

    public static final void c(ActivityManager activityManager) {
        if (m4.a.c(b.class) || activityManager == null) {
            return;
        }
        try {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == f14327b) {
                        Thread thread = Looper.getMainLooper().getThread();
                        k.e(thread, "getMainLooper().thread");
                        String strG = i.g(thread);
                        if (!k.a(strG, f14329d) && i.k(thread)) {
                            f14329d = strG;
                            InstrumentData.a.a(processErrorStateInfo.shortMsg, strG).g();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }

    public static final void d() {
        if (m4.a.c(b.class)) {
            return;
        }
        try {
            f14328c.scheduleWithFixedDelay(f14330e, 0L, 500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }
}
