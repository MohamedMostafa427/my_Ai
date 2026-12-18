package a0;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends w.j {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a extends d {
        a() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setAlpha(a(f10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f89f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        SparseArray f90g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f91h;

        public b(String str, SparseArray sparseArray) {
            this.f89f = str.split(",")[1];
            this.f90g = sparseArray;
        }

        @Override // w.j
        public void c(int i10, float f10) {
            throw new RuntimeException("call of custom attribute setPoint");
        }

        @Override // w.j
        public void e(int i10) {
            int size = this.f90g.size();
            int iH = ((ConstraintAttribute) this.f90g.valueAt(0)).h();
            double[] dArr = new double[size];
            this.f91h = new float[iH];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iH);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = this.f90g.keyAt(i11);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f90g.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                constraintAttribute.f(this.f91h);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.f91h;
                    if (i12 < fArr.length) {
                        dArr2[i11][i12] = fArr[i12];
                        i12++;
                    }
                }
            }
            this.f17845a = w.b.a(i10, dArr, dArr2);
        }

        @Override // a0.d
        public void h(View view, float f10) {
            this.f17845a.e(f10, this.f91h);
            a0.a.b((ConstraintAttribute) this.f90g.valueAt(0), view, this.f91h);
        }

        public void i(int i10, ConstraintAttribute constraintAttribute) {
            this.f90g.append(i10, constraintAttribute);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c extends d {
        c() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setElevation(a(f10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class e extends d {
        e() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setPivotX(a(f10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class f extends d {
        f() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setPivotY(a(f10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class g extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f92f = false;

        g() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f10));
                return;
            }
            if (this.f92f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f92f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f10)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class h extends d {
        h() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setRotation(a(f10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class i extends d {
        i() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setRotationX(a(f10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class j extends d {
        j() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setRotationY(a(f10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class k extends d {
        k() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setScaleX(a(f10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class l extends d {
        l() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setScaleY(a(f10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class m extends d {
        m() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setTranslationX(a(f10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class n extends d {
        n() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setTranslationY(a(f10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class o extends d {
        o() {
        }

        @Override // a0.d
        public void h(View view, float f10) {
            view.setTranslationZ(a(f10));
        }
    }

    public static d f(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    public static d g(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return new i();
            case "rotationY":
                return new j();
            case "translationX":
                return new m();
            case "translationY":
                return new n();
            case "translationZ":
                return new o();
            case "progress":
                return new g();
            case "scaleX":
                return new k();
            case "scaleY":
                return new l();
            case "waveVariesBy":
                return new a();
            case "transformPivotX":
                return new e();
            case "transformPivotY":
                return new f();
            case "rotation":
                return new h();
            case "elevation":
                return new c();
            case "transitionPathRotate":
                return new C0002d();
            case "alpha":
                return new a();
            case "waveOffset":
                return new a();
            default:
                return null;
        }
    }

    public abstract void h(View view, float f10);

    /* JADX INFO: renamed from: a0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class C0002d extends d {
        public void i(View view, float f10, double d10, double d11) {
            view.setRotation(a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }

        @Override // a0.d
        public void h(View view, float f10) {
        }
    }
}
