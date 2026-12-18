package l0;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f15441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f15442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f15443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f15444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f15445e;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f15441a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f15442b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f15443c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f15444d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f15445e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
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
