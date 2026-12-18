package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f4980a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f4981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f4982c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        if (f4980a) {
            try {
                return a.a(view);
            } catch (NoSuchMethodError unused) {
                f4980a = false;
            }
        }
        return view.getAlpha();
    }

    public abstract void d(View view, int i10, int i11, int i12, int i13);

    public void e(View view, float f10) {
        if (f4980a) {
            try {
                a.b(view, f10);
                return;
            } catch (NoSuchMethodError unused) {
                f4980a = false;
            }
        }
        view.setAlpha(f10);
    }

    public void f(View view, int i10) {
        if (!f4982c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f4981b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f4982c = true;
        }
        Field field = f4981b;
        if (field != null) {
            try {
                f4981b.setInt(view, i10 | (field.getInt(view) & (-13)));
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
