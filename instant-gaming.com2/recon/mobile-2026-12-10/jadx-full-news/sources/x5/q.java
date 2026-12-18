package x5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f18397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f18398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f18399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f18400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f18401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f18402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f18403g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f18404h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f18405i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f18406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Matrix f18407d;

        a(List list, Matrix matrix) {
            this.f18406c = list;
            this.f18407d = matrix;
        }

        @Override // x5.q.g
        public void a(Matrix matrix, w5.a aVar, int i10, Canvas canvas) {
            Iterator it = this.f18406c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this.f18407d, aVar, i10, canvas);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f18409c;

        public b(d dVar) {
            this.f18409c = dVar;
        }

        @Override // x5.q.g
        public void a(Matrix matrix, w5.a aVar, int i10, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f18409c.k(), this.f18409c.o(), this.f18409c.l(), this.f18409c.j()), i10, this.f18409c.m(), this.f18409c.n());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f18410c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f18411d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f18412e;

        public c(e eVar, float f10, float f11) {
            this.f18410c = eVar;
            this.f18411d = f10;
            this.f18412e = f11;
        }

        @Override // x5.q.g
        public void a(Matrix matrix, w5.a aVar, int i10, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f18410c.f18421c - this.f18412e, this.f18410c.f18420b - this.f18411d), 0.0f);
            this.f18424a.set(matrix);
            this.f18424a.preTranslate(this.f18411d, this.f18412e);
            this.f18424a.preRotate(c());
            aVar.b(canvas, this.f18424a, rectF, i10);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f18410c.f18421c - this.f18412e) / (this.f18410c.f18420b - this.f18411d)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class d extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final RectF f18413h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f18414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f18415c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f18416d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f18417e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f18418f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f18419g;

        public d(float f10, float f11, float f12, float f13) {
            q(f10);
            u(f11);
            r(f12);
            p(f13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f18417e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f18414b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f18416d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f18418f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f18419g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f18415c;
        }

        private void p(float f10) {
            this.f18417e = f10;
        }

        private void q(float f10) {
            this.f18414b = f10;
        }

        private void r(float f10) {
            this.f18416d = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f10) {
            this.f18418f = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f10) {
            this.f18419g = f10;
        }

        private void u(float f10) {
            this.f18415c = f10;
        }

        @Override // x5.q.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f18422a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f18413h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f18420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f18421c;

        @Override // x5.q.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f18422a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f18420b, this.f18421c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f18422a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static abstract class g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Matrix f18423b = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f18424a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, w5.a aVar, int i10, Canvas canvas);

        public final void b(w5.a aVar, int i10, Canvas canvas) {
            a(f18423b, aVar, i10, canvas);
        }
    }

    public q() {
        n(0.0f, 0.0f);
    }

    private void b(float f10) {
        if (g() == f10) {
            return;
        }
        float fG = ((f10 - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(fG);
        this.f18404h.add(new b(dVar));
        p(f10);
    }

    private void c(g gVar, float f10, float f11) {
        b(f10);
        this.f18404h.add(gVar);
        p(f11);
    }

    private float g() {
        return this.f18401e;
    }

    private float h() {
        return this.f18402f;
    }

    private void p(float f10) {
        this.f18401e = f10;
    }

    private void q(float f10) {
        this.f18402f = f10;
    }

    private void r(float f10) {
        this.f18399c = f10;
    }

    private void s(float f10) {
        this.f18400d = f10;
    }

    private void t(float f10) {
        this.f18397a = f10;
    }

    private void u(float f10) {
        this.f18398b = f10;
    }

    public void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d(f10, f11, f12, f13);
        dVar.s(f14);
        dVar.t(f15);
        this.f18403g.add(dVar);
        b bVar = new b(dVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        c(bVar, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f18403g.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((f) this.f18403g.get(i10)).a(matrix, path);
        }
    }

    boolean e() {
        return this.f18405i;
    }

    g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f18404h), new Matrix(matrix));
    }

    float i() {
        return this.f18399c;
    }

    float j() {
        return this.f18400d;
    }

    float k() {
        return this.f18397a;
    }

    float l() {
        return this.f18398b;
    }

    public void m(float f10, float f11) {
        e eVar = new e();
        eVar.f18420b = f10;
        eVar.f18421c = f11;
        this.f18403g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f10);
        s(f11);
    }

    public void n(float f10, float f11) {
        o(f10, f11, 270.0f, 0.0f);
    }

    public void o(float f10, float f11, float f12, float f13) {
        t(f10);
        u(f11);
        r(f10);
        s(f11);
        p(f12);
        q((f12 + f13) % 360.0f);
        this.f18403g.clear();
        this.f18404h.clear();
        this.f18405i = false;
    }
}
