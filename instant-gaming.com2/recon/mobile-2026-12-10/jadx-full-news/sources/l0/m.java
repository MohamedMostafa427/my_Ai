package l0;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f15425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f15426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f15427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f15428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f15429e;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f15425a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f15426b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f15427c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f15428d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f15429e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception unused) {
            }
        }
    }

    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }
}
