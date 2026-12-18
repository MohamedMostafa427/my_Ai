package a4;

import android.os.Bundle;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.internal.n0;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f266a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f267b = n.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long[] f268c = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    private n() {
    }

    public static final int a(long j10) {
        if (m4.a.c(n.class)) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            try {
                long[] jArr = f268c;
                if (i10 >= jArr.length || jArr[i10] >= j10) {
                    break;
                }
                i10++;
            } catch (Throwable th) {
                m4.a.b(th, n.class);
                return 0;
            }
        }
        return i10;
    }

    public static final void b(String activityName, o oVar, String str) {
        String string;
        if (m4.a.c(n.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(activityName, "activityName");
            if (oVar == null || (string = oVar.toString()) == null) {
                string = "Unclassified";
            }
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", string);
            com.facebook.appevents.f.a aVar = com.facebook.appevents.f.f7592b;
            com.facebook.appevents.f fVarB = aVar.b(activityName, str, null);
            fVarB.d("fb_mobile_activate_app", bundle);
            if (aVar.d() != AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) {
                fVarB.a();
            }
        } catch (Throwable th) {
            m4.a.b(th, n.class);
        }
    }

    private final void c() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            n0.a aVar = n0.f8195e;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String str = f267b;
            kotlin.jvm.internal.j.c(str);
            aVar.b(loggingBehavior, str, "Clock skew detected");
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final void d(String activityName, m mVar, String str) {
        long jLongValue;
        String string;
        if (m4.a.c(n.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(activityName, "activityName");
            if (mVar == null) {
                return;
            }
            Long lB = mVar.b();
            if (lB != null) {
                jLongValue = lB.longValue();
            } else {
                Long lE = mVar.e();
                jLongValue = 0 - (lE != null ? lE.longValue() : 0L);
            }
            if (jLongValue < 0) {
                f266a.c();
                jLongValue = 0;
            }
            long jF = mVar.f();
            if (jF < 0) {
                f266a.c();
                jF = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", mVar.c());
            kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
            String str2 = String.format(Locale.ROOT, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(a(jLongValue))}, 1));
            kotlin.jvm.internal.j.e(str2, "format(locale, format, *args)");
            bundle.putString("fb_mobile_time_between_sessions", str2);
            o oVarG = mVar.g();
            if (oVarG == null || (string = oVarG.toString()) == null) {
                string = "Unclassified";
            }
            bundle.putString("fb_mobile_launch_source", string);
            Long lE2 = mVar.e();
            bundle.putLong("_logTime", (lE2 != null ? lE2.longValue() : 0L) / ((long) 1000));
            com.facebook.appevents.f.f7592b.b(activityName, str, null).c("fb_mobile_deactivate_app", jF / 1000, bundle);
        } catch (Throwable th) {
            m4.a.b(th, n.class);
        }
    }
}
