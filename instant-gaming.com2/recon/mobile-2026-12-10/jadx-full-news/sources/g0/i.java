package g0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class i extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class f13435b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Constructor f13436c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f13437d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f13438e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f13439f = false;

    i() {
    }

    private static boolean h(Object obj, String str, int i10, boolean z10) throws NoSuchMethodException {
        j();
        try {
            return ((Boolean) f13437d.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static Typeface i(Object obj) throws NoSuchMethodException {
        j();
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f13435b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f13438e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static void j() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f13439f) {
            return;
        }
        f13439f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        f13436c = constructor;
        f13435b = cls;
        f13437d = method2;
        f13438e = method;
    }

    private static Object k() throws NoSuchMethodException {
        j();
        try {
            return f13436c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // g0.m
    public Typeface a(Context context, f0.e.c cVar, Resources resources, int i10) throws NoSuchMethodException {
        Object objK = k();
        for (f0.e.d dVar : cVar.a()) {
            File fileD = n.d(context);
            if (fileD == null) {
                return null;
            }
            try {
                if (!n.b(fileD, resources, dVar.b())) {
                    return null;
                }
                if (!h(objK, fileD.getPath(), dVar.e(), dVar.f())) {
                    return null;
                }
                fileD.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileD.delete();
            }
        }
        return i(objK);
    }
}
