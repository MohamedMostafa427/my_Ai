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
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f14343a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f14344b = Process.myUid();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ScheduledExecutorService f14345c = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f14346d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Runnable f14347e = new Runnable() { // from class: k4.a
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
            j.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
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
                    if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == f14344b) {
                        Thread thread = Looper.getMainLooper().getThread();
                        j.e(thread, "getMainLooper().thread");
                        String strG = i.g(thread);
                        if (!j.a(strG, f14346d) && i.k(thread)) {
                            f14346d = strG;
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
            f14345c.scheduleWithFixedDelay(f14347e, 0L, 500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }
}
