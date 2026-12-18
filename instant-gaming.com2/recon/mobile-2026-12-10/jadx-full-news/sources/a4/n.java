package a4;

import android.content.Context;
import android.os.Bundle;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.internal.m0;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f271a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f272b = n.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long[] f273c = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    private n() {
    }

    public static final int a(long j10) {
        if (m4.a.c(n.class)) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            try {
                long[] jArr = f273c;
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

    public static final void b(String activityName, o oVar, String str, Context context) {
        String string;
        if (m4.a.c(n.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(activityName, "activityName");
            kotlin.jvm.internal.k.f(context, "context");
            if (oVar == null || (string = oVar.toString()) == null) {
                string = "Unclassified";
            }
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", string);
            com.facebook.appevents.f.a aVar = com.facebook.appevents.f.f7579b;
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
            m0.a aVar = m0.f8180e;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String str = f272b;
            kotlin.jvm.internal.k.c(str);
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
            kotlin.jvm.internal.k.f(activityName, "activityName");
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
                f271a.c();
                jLongValue = 0;
            }
            long jF = mVar.f();
            if (jF < 0) {
                f271a.c();
                jF = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", mVar.c());
            kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
            String str2 = String.format(Locale.ROOT, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(a(jLongValue))}, 1));
            kotlin.jvm.internal.k.e(str2, "format(locale, format, *args)");
            bundle.putString("fb_mobile_time_between_sessions", str2);
            o oVarG = mVar.g();
            if (oVarG == null || (string = oVarG.toString()) == null) {
                string = "Unclassified";
            }
            bundle.putString("fb_mobile_launch_source", string);
            Long lE2 = mVar.e();
            bundle.putLong("_logTime", (lE2 != null ? lE2.longValue() : 0L) / ((long) 1000));
            com.facebook.appevents.f.f7579b.b(activityName, str, null).c("fb_mobile_deactivate_app", jF / 1000, bundle);
        } catch (Throwable th) {
            m4.a.b(th, n.class);
        }
    }
}
