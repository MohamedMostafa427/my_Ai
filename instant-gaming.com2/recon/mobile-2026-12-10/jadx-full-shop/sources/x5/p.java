package x5;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q[] f18395a = new q[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f18396b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix[] f18397c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f18398d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f18399e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f18400f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q f18401g = new q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f18402h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f18403i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f18404j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Path f18405k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f18406l = true;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final p f18407a = new p();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        void a(q qVar, Matrix matrix, int i10);

        void b(q qVar, Matrix matrix, int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f18408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f18409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f18410c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f18411d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f18412e;

        c(o oVar, float f10, RectF rectF, b bVar, Path path) {
            this.f18411d = bVar;
            this.f18408a = oVar;
            this.f18412e = f10;
            this.f18410c = rectF;
            this.f18409b = path;
        }
    }

    public p() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f18395a[i10] = new q();
            this.f18396b[i10] = new Matrix();
            this.f18397c[i10] = new Matrix();
        }
    }

    private float a(int i10) {
        return ((i10 + 1) % 4) * 90;
    }

    private void b(c cVar, int i10) {
        this.f18402h[0] = this.f18395a[i10].k();
        this.f18402h[1] = this.f18395a[i10].l();
        this.f18396b[i10].mapPoints(this.f18402h);
        if (i10 == 0) {
            Path path = cVar.f18409b;
            float[] fArr = this.f18402h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f18409b;
            float[] fArr2 = this.f18402h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f18395a[i10].d(this.f18396b[i10], cVar.f18409b);
        b bVar = cVar.f18411d;
        if (bVar != null) {
            bVar.b(this.f18395a[i10], this.f18396b[i10], i10);
        }
    }

    private void c(c cVar, int i10) {
        int i11 = (i10 + 1) % 4;
        this.f18402h[0] = this.f18395a[i10].i();
        this.f18402h[1] = this.f18395a[i10].j();
        this.f18396b[i10].mapPoints(this.f18402h);
        this.f18403i[0] = this.f18395a[i11].k();
        this.f18403i[1] = this.f18395a[i11].l();
        this.f18396b[i11].mapPoints(this.f18403i);
        float[] fArr = this.f18402h;
        float f10 = fArr[0];
        float[] fArr2 = this.f18403i;
        float fMax = Math.max(((float) Math.hypot(f10 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fJ = j(cVar.f18410c, i10);
        this.f18401g.n(0.0f, 0.0f);
        g gVarK = k(i10, cVar.f18408a);
        gVarK.e(fMax, fJ, cVar.f18412e, this.f18401g);
        this.f18404j.reset();
        this.f18401g.d(this.f18397c[i10], this.f18404j);
        if (this.f18406l && (gVarK.d() || m(this.f18404j, i10) || m(this.f18404j, i11))) {
            Path path = this.f18404j;
            path.op(path, this.f18400f, Path.Op.DIFFERENCE);
            this.f18402h[0] = this.f18401g.k();
            this.f18402h[1] = this.f18401g.l();
            this.f18397c[i10].mapPoints(this.f18402h);
            Path path2 = this.f18399e;
            float[] fArr3 = this.f18402h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f18401g.d(this.f18397c[i10], this.f18399e);
        } else {
            this.f18401g.d(this.f18397c[i10], cVar.f18409b);
        }
        b bVar = cVar.f18411d;
        if (bVar != null) {
            bVar.a(this.f18401g, this.f18397c[i10], i10);
        }
    }

    private void g(int i10, RectF rectF, PointF pointF) {
        if (i10 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i10 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i10 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private e i(int i10, o oVar) {
        if (i10 == 1) {
            return oVar.k();
        }
        if (i10 != 2) {
            return i10 != 3 ? oVar.s() : oVar.q();
        }
        return oVar.i();
    }

    private float j(RectF rectF, int i10) {
        float[] fArr = this.f18402h;
        q qVar = this.f18395a[i10];
        fArr[0] = qVar.f18415c;
        fArr[1] = qVar.f18416d;
        this.f18396b[i10].mapPoints(fArr);
        return (i10 == 1 || i10 == 3) ? Math.abs(rectF.centerX() - this.f18402h[0]) : Math.abs(rectF.centerY() - this.f18402h[1]);
    }

    private g k(int i10, o oVar) {
        if (i10 == 1) {
            return oVar.h();
        }
        if (i10 != 2) {
            return i10 != 3 ? oVar.o() : oVar.p();
        }
        return oVar.n();
    }

    public static p l() {
        return a.f18407a;
    }

    private boolean m(Path path, int i10) {
        this.f18405k.reset();
        this.f18395a[i10].d(this.f18396b[i10], this.f18405k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f18405k.computeBounds(rectF, true);
        path.op(this.f18405k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    private void n(c cVar, int i10, float[] fArr) {
        i(i10, cVar.f18408a).b(this.f18395a[i10], 90.0f, cVar.f18412e, cVar.f18410c, fArr == null ? h(i10, cVar.f18408a) : new x5.c(fArr[i10]));
        float fA = a(i10);
        this.f18396b[i10].reset();
        g(i10, cVar.f18410c, this.f18398d);
        Matrix matrix = this.f18396b[i10];
        PointF pointF = this.f18398d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f18396b[i10].preRotate(fA);
    }

    private void o(int i10) {
        this.f18402h[0] = this.f18395a[i10].i();
        this.f18402h[1] = this.f18395a[i10].j();
        this.f18396b[i10].mapPoints(this.f18402h);
        float fA = a(i10);
        this.f18397c[i10].reset();
        Matrix matrix = this.f18397c[i10];
        float[] fArr = this.f18402h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f18397c[i10].preRotate(fA);
    }

    public void d(o oVar, float f10, RectF rectF, Path path) {
        e(oVar, f10, rectF, null, path);
    }

    public void e(o oVar, float f10, RectF rectF, b bVar, Path path) {
        f(oVar, null, f10, rectF, bVar, path);
    }

    public void f(o oVar, float[] fArr, float f10, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f18399e.rewind();
        this.f18400f.rewind();
        this.f18400f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(oVar, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            n(cVar, i10, fArr);
            o(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            b(cVar, i11);
            c(cVar, i11);
        }
        path.close();
        this.f18399e.close();
        if (this.f18399e.isEmpty()) {
            return;
        }
        path.op(this.f18399e, Path.Op.UNION);
    }

    d h(int i10, o oVar) {
        if (i10 == 1) {
            return oVar.l();
        }
        if (i10 != 2) {
            return i10 != 3 ? oVar.t() : oVar.r();
        }
        return oVar.j();
    }
}
