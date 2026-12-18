package kotlin.jvm.internal;

import java.util.List;
import java.util.Map;
import m8.p;
import m8.q;
import m8.r;
import m8.t;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o {
    public static List a(Object obj) {
        if ((obj instanceof n8.a) && !(obj instanceof n8.b)) {
            k(obj, "kotlin.collections.MutableList");
        }
        return d(obj);
    }

    public static Map b(Object obj) {
        if ((obj instanceof n8.a) && !(obj instanceof n8.c)) {
            k(obj, "kotlin.collections.MutableMap");
        }
        return e(obj);
    }

    public static Object c(Object obj, int i10) {
        if (obj != null && !g(obj, i10)) {
            k(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    public static List d(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            throw j(e10);
        }
    }

    public static Map e(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            throw j(e10);
        }
    }

    public static int f(Object obj) {
        if (obj instanceof h) {
            return ((h) obj).getArity();
        }
        if (obj instanceof m8.a) {
            return 0;
        }
        if (obj instanceof m8.l) {
            return 1;
        }
        if (obj instanceof p) {
            return 2;
        }
        if (obj instanceof q) {
            return 3;
        }
        if (obj instanceof r) {
            return 4;
        }
        return obj instanceof t ? 6 : -1;
    }

    public static boolean g(Object obj, int i10) {
        return (obj instanceof z7.c) && f(obj) == i10;
    }

    public static boolean h(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof n8.a) || (obj instanceof n8.c);
        }
        return false;
    }

    private static Throwable i(Throwable th) {
        return j.m(th, o.class.getName());
    }

    public static ClassCastException j(ClassCastException classCastException) {
        throw ((ClassCastException) i(classCastException));
    }

    public static void k(Object obj, String str) {
        l((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void l(String str) {
        throw j(new ClassCastException(str));
    }
}
