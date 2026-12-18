package e2;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f13083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f13084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f13085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f13086d;

    public static void a(String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            c.a(j(str), i10);
        } else {
            b(j(str), i10);
        }
    }

    private static void b(String str, int i10) {
        try {
            if (f13085c == null) {
                f13085c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f13085c.invoke(null, Long.valueOf(f13083a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            g("asyncTraceBegin", e10);
        }
    }

    public static void c(String str) {
        b.a(j(str));
    }

    public static void d(String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            c.b(j(str), i10);
        } else {
            e(j(str), i10);
        }
    }

    private static void e(String str, int i10) {
        try {
            if (f13086d == null) {
                f13086d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f13086d.invoke(null, Long.valueOf(f13083a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            g("asyncTraceEnd", e10);
        }
    }

    public static void f() {
        b.b();
    }

    private static void g(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static boolean h() {
        return Build.VERSION.SDK_INT >= 29 ? c.c() : i();
    }

    private static boolean i() {
        try {
            if (f13084b == null) {
                f13083a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f13084b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f13084b.invoke(null, Long.valueOf(f13083a))).booleanValue();
        } catch (Exception e10) {
            g("isTagEnabled", e10);
            return false;
        }
    }

    private static String j(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
