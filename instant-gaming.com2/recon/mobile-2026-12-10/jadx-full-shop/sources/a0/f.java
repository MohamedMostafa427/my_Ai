package a0;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import w.o;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends o {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a extends f {
        a() {
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            view.setAlpha(f(f10, j10, view, dVar));
            return this.f17901h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b extends f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        String f94l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        SparseArray f95m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        SparseArray f96n = new SparseArray();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float[] f97o;

        public b(String str, SparseArray sparseArray) {
            this.f94l = str.split(",")[1];
            this.f95m = sparseArray;
        }

        @Override // w.o
        public void b(int i10, float f10, float f11, int i11, float f12) {
            throw new RuntimeException("Wrong call for custom attribute");
        }

        @Override // w.o
        public void e(int i10) {
            int size = this.f95m.size();
            int iH = ((ConstraintAttribute) this.f95m.valueAt(0)).h();
            double[] dArr = new double[size];
            int i11 = iH + 2;
            this.f97o = new float[i11];
            this.f17900g = new float[iH];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i11);
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = this.f95m.keyAt(i12);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f95m.valueAt(i12);
                float[] fArr = (float[]) this.f96n.valueAt(i12);
                dArr[i12] = ((double) iKeyAt) * 0.01d;
                constraintAttribute.f(this.f97o);
                int i13 = 0;
                while (true) {
                    float[] fArr2 = this.f97o;
                    if (i13 < fArr2.length) {
                        dArr2[i12][i13] = fArr2[i13];
                        i13++;
                    }
                }
                double[] dArr3 = dArr2[i12];
                dArr3[iH] = fArr[0];
                dArr3[iH + 1] = fArr[1];
            }
            this.f17894a = w.b.a(i10, dArr, dArr2);
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            this.f17894a.e(f10, this.f97o);
            float[] fArr = this.f97o;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j11 = j10 - this.f17902i;
            if (Float.isNaN(this.f17903j)) {
                float fA = dVar.a(view, this.f94l, 0);
                this.f17903j = fA;
                if (Float.isNaN(fA)) {
                    this.f17903j = 0.0f;
                }
            }
            float f13 = (float) ((((double) this.f17903j) + ((j11 * 1.0E-9d) * ((double) f11))) % 1.0d);
            this.f17903j = f13;
            this.f17902i = j10;
            float fA2 = a(f13);
            this.f17901h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f17900g;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f17901h;
                float f14 = this.f97o[i10];
                this.f17901h = z10 | (((double) f14) != 0.0d);
                fArr2[i10] = (f14 * fA2) + f12;
                i10++;
            }
            a0.a.b((ConstraintAttribute) this.f95m.valueAt(0), view, this.f17900g);
            if (f11 != 0.0f) {
                this.f17901h = true;
            }
            return this.f17901h;
        }

        public void j(int i10, ConstraintAttribute constraintAttribute, float f10, int i11, float f11) {
            this.f95m.append(i10, constraintAttribute);
            this.f96n.append(i10, new float[]{f10, f11});
            this.f17895b = Math.max(this.f17895b, i11);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class c extends f {
        c() {
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            view.setElevation(f(f10, j10, view, dVar));
            return this.f17901h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class d extends f {
        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            return this.f17901h;
        }

        public boolean j(View view, w.d dVar, float f10, long j10, double d10, double d11) {
            view.setRotation(f(f10, j10, view, dVar) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
            return this.f17901h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class e extends f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f98l = false;

        e() {
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            e eVar;
            Method method;
            if (view instanceof MotionLayout) {
                eVar = this;
                ((MotionLayout) view).setProgress(eVar.f(f10, j10, view, dVar));
            } else {
                eVar = this;
                if (eVar.f98l) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    eVar.f98l = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(eVar.f(f10, j10, view, dVar)));
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            return eVar.f17901h;
        }
    }

    /* JADX INFO: renamed from: a0.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class C0003f extends f {
        C0003f() {
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            view.setRotation(f(f10, j10, view, dVar));
            return this.f17901h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class g extends f {
        g() {
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            view.setRotationX(f(f10, j10, view, dVar));
            return this.f17901h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class h extends f {
        h() {
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            view.setRotationY(f(f10, j10, view, dVar));
            return this.f17901h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class i extends f {
        i() {
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            view.setScaleX(f(f10, j10, view, dVar));
            return this.f17901h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class j extends f {
        j() {
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            view.setScaleY(f(f10, j10, view, dVar));
            return this.f17901h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class k extends f {
        k() {
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            view.setTranslationX(f(f10, j10, view, dVar));
            return this.f17901h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class l extends f {
        l() {
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            view.setTranslationY(f(f10, j10, view, dVar));
            return this.f17901h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class m extends f {
        m() {
        }

        @Override // a0.f
        public boolean i(View view, float f10, long j10, w.d dVar) {
            view.setTranslationZ(f(f10, j10, view, dVar));
            return this.f17901h;
        }
    }

    public static f g(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    public static f h(String str, long j10) {
        f gVar;
        str.getClass();
        switch (str) {
            case "rotationX":
                gVar = new g();
                break;
            case "rotationY":
                gVar = new h();
                break;
            case "translationX":
                gVar = new k();
                break;
            case "translationY":
                gVar = new l();
                break;
            case "translationZ":
                gVar = new m();
                break;
            case "progress":
                gVar = new e();
                break;
            case "scaleX":
                gVar = new i();
                break;
            case "scaleY":
                gVar = new j();
                break;
            case "rotation":
                gVar = new C0003f();
                break;
            case "elevation":
                gVar = new c();
                break;
            case "transitionPathRotate":
                gVar = new d();
                break;
            case "alpha":
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.c(j10);
        return gVar;
    }

    public float f(float f10, long j10, View view, w.d dVar) {
        this.f17894a.e(f10, this.f17900g);
        float[] fArr = this.f17900g;
        float f11 = fArr[1];
        if (f11 == 0.0f) {
            this.f17901h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f17903j)) {
            float fA = dVar.a(view, this.f17899f, 0);
            this.f17903j = fA;
            if (Float.isNaN(fA)) {
                this.f17903j = 0.0f;
            }
        }
        float f12 = (float) ((((double) this.f17903j) + (((j10 - this.f17902i) * 1.0E-9d) * ((double) f11))) % 1.0d);
        this.f17903j = f12;
        dVar.b(view, this.f17899f, 0, f12);
        this.f17902i = j10;
        float f13 = this.f17900g[0];
        float fA2 = (a(this.f17903j) * f13) + this.f17900g[2];
        this.f17901h = (f13 == 0.0f && f11 == 0.0f) ? false : true;
        return fA2;
    }

    public abstract boolean i(View view, float f10, long j10, w.d dVar);
}
