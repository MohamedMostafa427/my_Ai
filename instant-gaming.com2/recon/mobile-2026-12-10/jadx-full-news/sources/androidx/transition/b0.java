package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f4985a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f4986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f4987c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {
        static float a(View view) {
            return view.getTransitionAlpha();
        }

        static void b(View view, float f10) {
            view.setTransitionAlpha(f10);
        }
    }

    b0() {
    }

    public float b(View view) {
        if (f4985a) {
            try {
                return a.a(view);
            } catch (NoSuchMethodError unused) {
                f4985a = false;
            }
        }
        return view.getAlpha();
    }

    public abstract void d(View view, int i10, int i11, int i12, int i13);

    public void e(View view, float f10) {
        if (f4985a) {
            try {
                a.b(view, f10);
                return;
            } catch (NoSuchMethodError unused) {
                f4985a = false;
            }
        }
        view.setAlpha(f10);
    }

    public void f(View view, int i10) {
        if (!f4987c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f4986b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f4987c = true;
        }
        Field field = f4986b;
        if (field != null) {
            try {
                f4986b.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract void g(View view, Matrix matrix);

    public abstract void h(View view, Matrix matrix);

    public void a(View view) {
    }

    public void c(View view) {
    }
}
