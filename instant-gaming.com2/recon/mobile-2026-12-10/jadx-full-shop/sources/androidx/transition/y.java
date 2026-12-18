package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b0 f5085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property f5086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Property f5087c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(y.b(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            y.e(view, f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f5085a = new k0();
        } else {
            f5085a = new j0();
        }
        f5086b = new a(Float.class, "translationAlpha");
        f5087c = new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        f5085a.a(view);
    }

    static float b(View view) {
        return f5085a.b(view);
    }

    static void c(View view) {
        f5085a.c(view);
    }

    static void d(View view, int i10, int i11, int i12, int i13) {
        f5085a.d(view, i10, i11, i12, i13);
    }

    static void e(View view, float f10) {
        f5085a.e(view, f10);
    }

    static void f(View view, int i10) {
        f5085a.f(view, i10);
    }

    static void g(View view, Matrix matrix) {
        f5085a.g(view, matrix);
    }

    static void h(View view, Matrix matrix) {
        f5085a.h(view, matrix);
    }
}
