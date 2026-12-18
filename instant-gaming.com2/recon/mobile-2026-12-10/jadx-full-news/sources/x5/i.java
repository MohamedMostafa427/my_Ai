package x5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import com.google.firebase.perf.util.Constants;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class i extends Drawable implements r {
    static final o J = o.a().q(0, 0.0f).m();
    private static final Paint K;
    private static final e[] L;
    private final RectF A;
    private boolean B;
    private boolean C;
    private o D;
    private f1.l E;
    f1.k[] F;
    private float[] G;
    private float[] H;
    private d I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.c f18274a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f18275c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q.g[] f18276e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q.g[] f18277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final BitSet f18278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f18279j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f18280k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Matrix f18281l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Path f18282m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Path f18283n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final RectF f18284o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final RectF f18285p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Region f18286q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Region f18287r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Paint f18288s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Paint f18289t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final w5.a f18290u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p.b f18291v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p f18292w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private PorterDuffColorFilter f18293x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private PorterDuffColorFilter f18294y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f18295z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements o.c {
        a() {
        }

        @Override // x5.o.c
        public x5.d a(x5.d dVar) {
            return dVar instanceof m ? dVar : new x5.b(-i.this.O(), dVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements p.b {
        b() {
        }

        @Override // x5.p.b
        public void a(q qVar, Matrix matrix, int i10) {
            i.this.f18278i.set(i10 + 4, qVar.e());
            i.this.f18277h[i10] = qVar.f(matrix);
        }

        @Override // x5.p.b
        public void b(q qVar, Matrix matrix, int i10) {
            i.this.f18278i.set(i10, qVar.e());
            i.this.f18276e[i10] = qVar.f(matrix);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface d {
        void a(float f10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class e extends f1.i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18321b;

        e(int i10) {
            super("cornerSizeAtIndex" + i10);
            this.f18321b = i10;
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(i iVar) {
            if (iVar.G != null) {
                return iVar.G[this.f18321b];
            }
            return 0.0f;
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(i iVar, float f10) {
            if (iVar.G == null || iVar.G[this.f18321b] == f10) {
                return;
            }
            iVar.G[this.f18321b] = f10;
            if (iVar.I != null) {
                iVar.I.a(iVar.D());
            }
            iVar.invalidateSelf();
        }
    }

    static {
        int i10 = 0;
        Paint paint = new Paint(1);
        K = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        L = new e[4];
        while (true) {
            e[] eVarArr = L;
            if (i10 >= eVarArr.length) {
                return;
            }
            eVarArr[i10] = new e(i10);
            i10++;
        }
    }

    public i() {
        this(new o());
    }

    private void A0(int[] iArr, boolean z10) {
        RectF rectFB = B();
        if (this.f18275c.f18299b == null || rectFB.isEmpty()) {
            return;
        }
        boolean z11 = z10 | (this.E == null);
        if (this.G == null) {
            this.G = new float[4];
        }
        o oVarD = this.f18275c.f18299b.d(iArr);
        for (int i10 = 0; i10 < 4; i10++) {
            float fA = this.f18292w.h(i10, oVarD).a(rectFB);
            if (z11) {
                this.G[i10] = fA;
            }
            f1.k kVar = this.F[i10];
            if (kVar != null) {
                kVar.o(fA);
                if (z11) {
                    this.F[i10].t();
                }
            }
        }
        if (z11) {
            invalidateSelf();
        }
    }

    private void B0() {
        this.D = M().z(this.f18274a);
        float[] fArr = this.G;
        if (fArr == null) {
            this.H = null;
            return;
        }
        if (this.H == null) {
            this.H = new float[fArr.length];
        }
        float fO = O();
        int i10 = 0;
        while (true) {
            float[] fArr2 = this.G;
            if (i10 >= fArr2.length) {
                return;
            }
            this.H[i10] = Math.max(0.0f, fArr2[i10] - fO);
            i10++;
        }
    }

    private RectF C() {
        this.f18285p.set(B());
        float fO = O();
        this.f18285p.inset(fO, fO);
        return this.f18285p;
    }

    private boolean C0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f18293x;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f18294y;
        c cVar = this.f18275c;
        this.f18293x = p(cVar.f18305h, cVar.f18306i, this.f18288s, true);
        c cVar2 = this.f18275c;
        this.f18294y = p(cVar2.f18304g, cVar2.f18306i, this.f18289t, false);
        c cVar3 = this.f18275c;
        if (cVar3.f18319v) {
            this.f18290u.d(cVar3.f18305h.getColorForState(getState(), 0));
        }
        return (p0.b.a(porterDuffColorFilter, this.f18293x) && p0.b.a(porterDuffColorFilter2, this.f18294y)) ? false : true;
    }

    private void D0() {
        float fU = U();
        this.f18275c.f18316s = (int) Math.ceil(0.75f * fU);
        this.f18275c.f18317t = (int) Math.ceil(fU * 0.25f);
        C0();
        Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float O() {
        if (X()) {
            return this.f18289t.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean V() {
        c cVar = this.f18275c;
        int i10 = cVar.f18315r;
        if (i10 == 1 || cVar.f18316s <= 0) {
            return false;
        }
        return i10 == 2 || f0();
    }

    private boolean W() {
        Paint.Style style = this.f18275c.f18320w;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean X() {
        Paint.Style style = this.f18275c.f18320w;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f18289t.getStrokeWidth() > 0.0f;
    }

    private void Z() {
        super.invalidateSelf();
    }

    private void c0(Canvas canvas) {
        if (V()) {
            canvas.save();
            e0(canvas);
            if (!this.B) {
                u(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.A.width() - getBounds().width());
            int iHeight = (int) (this.A.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.A.width()) + (this.f18275c.f18316s * 2) + iWidth, ((int) this.A.height()) + (this.f18275c.f18316s * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.f18275c.f18316s) - iWidth;
            float f11 = (getBounds().top - this.f18275c.f18316s) - iHeight;
            canvas2.translate(-f10, -f11);
            u(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    private static int d0(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    private void e0(Canvas canvas) {
        canvas.translate(J(), K());
    }

    private PorterDuffColorFilter j(Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iQ = q(color);
        this.f18295z = iQ;
        if (iQ != color) {
            return new PorterDuffColorFilter(iQ, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void k(RectF rectF, Path path) {
        l(rectF, path);
        if (this.f18275c.f18308k != 1.0f) {
            this.f18281l.reset();
            Matrix matrix = this.f18281l;
            float f10 = this.f18275c.f18308k;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f18281l);
        }
        path.computeBounds(this.A, true);
    }

    private float m(RectF rectF, o oVar, float[] fArr) {
        if (fArr == null) {
            if (oVar.v(rectF)) {
                return oVar.r().a(rectF);
            }
            return -1.0f;
        }
        if (s5.a.a(fArr) && oVar.u()) {
            return fArr[0];
        }
        return -1.0f;
    }

    private void n() {
        B0();
        this.f18292w.f(this.D, this.H, this.f18275c.f18309l, C(), null, this.f18283n);
    }

    private PorterDuffColorFilter o(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = q(colorForState);
        }
        this.f18295z = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter p(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? j(paint, z10) : o(colorStateList, mode, z10);
    }

    public static i r(Context context) {
        return s(context, 0.0f);
    }

    public static i s(Context context, float f10) {
        return t(context, f10, null);
    }

    public static i t(Context context, float f10, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(o5.a.c(context, k5.c.f14374o, i.class.getSimpleName()));
        }
        i iVar = new i();
        iVar.Y(context);
        iVar.k0(colorStateList);
        iVar.j0(f10);
        return iVar;
    }

    private void u(Canvas canvas) {
        this.f18278i.cardinality();
        if (this.f18275c.f18317t != 0) {
            canvas.drawPath(this.f18282m, this.f18290u.c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f18276e[i10].b(this.f18290u, this.f18275c.f18316s, canvas);
            this.f18277h[i10].b(this.f18290u, this.f18275c.f18316s, canvas);
        }
        if (this.B) {
            int iJ = J();
            int iK = K();
            canvas.translate(-iJ, -iK);
            canvas.drawPath(this.f18282m, K);
            canvas.translate(iJ, iK);
        }
    }

    private void v(Canvas canvas) {
        x(canvas, this.f18288s, this.f18282m, this.f18275c.f18298a, this.G, B());
    }

    private void x(Canvas canvas, Paint paint, Path path, o oVar, float[] fArr, RectF rectF) {
        float fM = m(rectF, oVar, fArr);
        if (fM < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f10 = fM * this.f18275c.f18309l;
            canvas.drawRoundRect(rectF, f10, f10, paint);
        }
    }

    private boolean y0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f18275c.f18302e == null || color2 == (colorForState2 = this.f18275c.f18302e.getColorForState(iArr, (color2 = this.f18288s.getColor())))) {
            z10 = false;
        } else {
            this.f18288s.setColor(colorForState2);
            z10 = true;
        }
        if (this.f18275c.f18303f == null || color == (colorForState = this.f18275c.f18303f.getColorForState(iArr, (color = this.f18289t.getColor())))) {
            return z10;
        }
        this.f18289t.setColor(colorForState);
        return true;
    }

    private void z0(int[] iArr) {
        A0(iArr, false);
    }

    public float A() {
        float[] fArr = this.G;
        return fArr != null ? fArr[1] : this.f18275c.f18298a.l().a(B());
    }

    protected RectF B() {
        this.f18284o.set(getBounds());
        return this.f18284o;
    }

    public float D() {
        float fA;
        float fA2;
        float[] fArr = this.G;
        if (fArr != null) {
            fA = (fArr[3] + fArr[2]) - fArr[1];
            fA2 = fArr[0];
        } else {
            RectF rectFB = B();
            fA = (this.f18292w.h(3, M()).a(rectFB) + this.f18292w.h(2, M()).a(rectFB)) - this.f18292w.h(1, M()).a(rectFB);
            fA2 = this.f18292w.h(0, M()).a(rectFB);
        }
        return (fA - fA2) / 2.0f;
    }

    public float E() {
        return this.f18275c.f18313p;
    }

    public ColorStateList F() {
        return this.f18275c.f18302e;
    }

    public float G() {
        return this.f18275c.f18309l;
    }

    public float H() {
        return this.f18275c.f18312o;
    }

    public int I() {
        return this.f18295z;
    }

    public int J() {
        c cVar = this.f18275c;
        return (int) (((double) cVar.f18317t) * Math.sin(Math.toRadians(cVar.f18318u)));
    }

    public int K() {
        c cVar = this.f18275c;
        return (int) (((double) cVar.f18317t) * Math.cos(Math.toRadians(cVar.f18318u)));
    }

    public int L() {
        return this.f18275c.f18316s;
    }

    public o M() {
        return this.f18275c.f18298a;
    }

    public ColorStateList N() {
        return this.f18275c.f18303f;
    }

    public float P() {
        return this.f18275c.f18310m;
    }

    public ColorStateList Q() {
        return this.f18275c.f18305h;
    }

    public float R() {
        float[] fArr = this.G;
        return fArr != null ? fArr[3] : this.f18275c.f18298a.r().a(B());
    }

    public float S() {
        float[] fArr = this.G;
        return fArr != null ? fArr[0] : this.f18275c.f18298a.t().a(B());
    }

    public float T() {
        return this.f18275c.f18314q;
    }

    public float U() {
        return E() + T();
    }

    public void Y(Context context) {
        this.f18275c.f18300c = new q5.a(context);
        D0();
    }

    public boolean a0() {
        q5.a aVar = this.f18275c.f18300c;
        return aVar != null && aVar.e();
    }

    public boolean b0() {
        if (this.f18275c.f18298a.v(B())) {
            return true;
        }
        float[] fArr = this.G;
        return fArr != null && s5.a.a(fArr) && this.f18275c.f18298a.u();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f18288s.setColorFilter(this.f18293x);
        int alpha = this.f18288s.getAlpha();
        this.f18288s.setAlpha(d0(alpha, this.f18275c.f18311n));
        this.f18289t.setColorFilter(this.f18294y);
        this.f18289t.setStrokeWidth(this.f18275c.f18310m);
        int alpha2 = this.f18289t.getAlpha();
        this.f18289t.setAlpha(d0(alpha2, this.f18275c.f18311n));
        if (W()) {
            if (this.f18279j) {
                k(B(), this.f18282m);
                this.f18279j = false;
            }
            c0(canvas);
            v(canvas);
        }
        if (X()) {
            if (this.f18280k) {
                n();
                this.f18280k = false;
            }
            y(canvas);
        }
        this.f18288s.setAlpha(alpha);
        this.f18289t.setAlpha(alpha2);
    }

    public boolean f0() {
        return (b0() || this.f18282m.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void g0(float f10) {
        setShapeAppearanceModel(this.f18275c.f18298a.x(f10));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f18275c.f18311n;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f18275c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f18275c.f18315r == 2) {
            return;
        }
        RectF rectFB = B();
        if (rectFB.isEmpty()) {
            return;
        }
        float fM = m(rectFB, this.f18275c.f18298a, this.G);
        if (fM >= 0.0f) {
            outline.setRoundRect(getBounds(), fM * this.f18275c.f18309l);
            return;
        }
        if (this.f18279j) {
            k(rectFB, this.f18282m);
            this.f18279j = false;
        }
        com.google.android.material.drawable.d.l(outline, this.f18282m);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f18275c.f18307j;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f18286q.set(getBounds());
        k(B(), this.f18282m);
        this.f18287r.setPath(this.f18282m, this.f18286q);
        this.f18286q.op(this.f18287r, Region.Op.DIFFERENCE);
        return this.f18286q;
    }

    public void h0(x5.d dVar) {
        setShapeAppearanceModel(this.f18275c.f18298a.y(dVar));
    }

    public void i0(f1.l lVar) {
        if (this.E == lVar) {
            return;
        }
        this.E = lVar;
        int i10 = 0;
        while (true) {
            f1.k[] kVarArr = this.F;
            if (i10 >= kVarArr.length) {
                A0(getState(), true);
                invalidateSelf();
                return;
            } else {
                if (kVarArr[i10] == null) {
                    kVarArr[i10] = new f1.k(this, L[i10]);
                }
                this.F[i10].s(new f1.l().f(lVar.a()).h(lVar.c()));
                i10++;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f18279j = true;
        this.f18280k = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f18275c.f18305h;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f18275c.f18304g;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f18275c.f18303f;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f18275c.f18302e;
        if (colorStateList4 != null && colorStateList4.isStateful()) {
            return true;
        }
        w wVar = this.f18275c.f18299b;
        return wVar != null && wVar.f();
    }

    public void j0(float f10) {
        c cVar = this.f18275c;
        if (cVar.f18313p != f10) {
            cVar.f18313p = f10;
            D0();
        }
    }

    public void k0(ColorStateList colorStateList) {
        c cVar = this.f18275c;
        if (cVar.f18302e != colorStateList) {
            cVar.f18302e = colorStateList;
            onStateChange(getState());
        }
    }

    protected final void l(RectF rectF, Path path) {
        p pVar = this.f18292w;
        c cVar = this.f18275c;
        pVar.f(cVar.f18298a, this.G, cVar.f18309l, rectF, this.f18291v, path);
    }

    public void l0(float f10) {
        c cVar = this.f18275c;
        if (cVar.f18309l != f10) {
            cVar.f18309l = f10;
            this.f18279j = true;
            this.f18280k = true;
            invalidateSelf();
        }
    }

    public void m0(d dVar) {
        this.I = dVar;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f18275c = new c(this.f18275c);
        return this;
    }

    public void n0(int i10, int i11, int i12, int i13) {
        c cVar = this.f18275c;
        if (cVar.f18307j == null) {
            cVar.f18307j = new Rect();
        }
        this.f18275c.f18307j.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    public void o0(Paint.Style style) {
        this.f18275c.f18320w = style;
        Z();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f18279j = true;
        this.f18280k = true;
        super.onBoundsChange(rect);
        if (this.f18275c.f18299b != null && !rect.isEmpty()) {
            A0(getState(), this.C);
        }
        this.C = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.w.b
    protected boolean onStateChange(int[] iArr) {
        if (this.f18275c.f18299b != null) {
            z0(iArr);
        }
        boolean z10 = y0(iArr) || C0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public void p0(float f10) {
        c cVar = this.f18275c;
        if (cVar.f18312o != f10) {
            cVar.f18312o = f10;
            D0();
        }
    }

    protected int q(int i10) {
        float fU = U() + H();
        q5.a aVar = this.f18275c.f18300c;
        return aVar != null ? aVar.c(i10, fU) : i10;
    }

    public void q0(boolean z10) {
        this.B = z10;
    }

    public void r0(int i10) {
        this.f18290u.d(i10);
        this.f18275c.f18319v = false;
        Z();
    }

    public void s0(int i10) {
        c cVar = this.f18275c;
        if (cVar.f18315r != i10) {
            cVar.f18315r = i10;
            Z();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f18275c;
        if (cVar.f18311n != i10) {
            cVar.f18311n = i10;
            Z();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f18275c.f18301d = colorFilter;
        Z();
    }

    @Override // x5.r
    public void setShapeAppearanceModel(o oVar) {
        c cVar = this.f18275c;
        cVar.f18298a = oVar;
        cVar.f18299b = null;
        this.G = null;
        this.H = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f18275c.f18305h = colorStateList;
        C0();
        Z();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f18275c;
        if (cVar.f18306i != mode) {
            cVar.f18306i = mode;
            C0();
            Z();
        }
    }

    public void t0(w wVar) {
        c cVar = this.f18275c;
        if (cVar.f18299b != wVar) {
            cVar.f18299b = wVar;
            A0(getState(), true);
            invalidateSelf();
        }
    }

    public void u0(float f10, int i10) {
        x0(f10);
        w0(ColorStateList.valueOf(i10));
    }

    public void v0(float f10, ColorStateList colorStateList) {
        x0(f10);
        w0(colorStateList);
    }

    protected void w(Canvas canvas, Paint paint, Path path, RectF rectF) {
        x(canvas, paint, path, this.f18275c.f18298a, this.G, rectF);
    }

    public void w0(ColorStateList colorStateList) {
        c cVar = this.f18275c;
        if (cVar.f18303f != colorStateList) {
            cVar.f18303f = colorStateList;
            onStateChange(getState());
        }
    }

    public void x0(float f10) {
        this.f18275c.f18310m = f10;
        invalidateSelf();
    }

    protected void y(Canvas canvas) {
        x(canvas, this.f18289t, this.f18283n, this.D, this.H, C());
    }

    public float z() {
        float[] fArr = this.G;
        return fArr != null ? fArr[2] : this.f18275c.f18298a.j().a(B());
    }

    public i(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(o.e(context, attributeSet, i10, i11).m());
    }

    public i(o oVar) {
        this(new c(oVar, null));
    }

    protected i(c cVar) {
        p pVar;
        this.f18274a = new a();
        this.f18276e = new q.g[4];
        this.f18277h = new q.g[4];
        this.f18278i = new BitSet(8);
        this.f18281l = new Matrix();
        this.f18282m = new Path();
        this.f18283n = new Path();
        this.f18284o = new RectF();
        this.f18285p = new RectF();
        this.f18286q = new Region();
        this.f18287r = new Region();
        Paint paint = new Paint(1);
        this.f18288s = paint;
        Paint paint2 = new Paint(1);
        this.f18289t = paint2;
        this.f18290u = new w5.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            pVar = p.l();
        } else {
            pVar = new p();
        }
        this.f18292w = pVar;
        this.A = new RectF();
        this.B = true;
        this.C = true;
        this.F = new f1.k[4];
        this.f18275c = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        C0();
        y0(getState());
        this.f18291v = new b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        o f18298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        w f18299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        q5.a f18300c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ColorFilter f18301d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ColorStateList f18302e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ColorStateList f18303f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f18304g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        ColorStateList f18305h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        PorterDuff.Mode f18306i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Rect f18307j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f18308k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f18309l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f18310m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f18311n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f18312o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f18313p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f18314q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f18315r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f18316s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f18317t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f18318u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f18319v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Paint.Style f18320w;

        public c(o oVar, q5.a aVar) {
            this.f18302e = null;
            this.f18303f = null;
            this.f18304g = null;
            this.f18305h = null;
            this.f18306i = PorterDuff.Mode.SRC_IN;
            this.f18307j = null;
            this.f18308k = 1.0f;
            this.f18309l = 1.0f;
            this.f18311n = Constants.MAX_HOST_LENGTH;
            this.f18312o = 0.0f;
            this.f18313p = 0.0f;
            this.f18314q = 0.0f;
            this.f18315r = 0;
            this.f18316s = 0;
            this.f18317t = 0;
            this.f18318u = 0;
            this.f18319v = false;
            this.f18320w = Paint.Style.FILL_AND_STROKE;
            this.f18298a = oVar;
            this.f18300c = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            i iVar = new i(this);
            iVar.f18279j = true;
            iVar.f18280k = true;
            return iVar;
        }

        public c(c cVar) {
            this.f18302e = null;
            this.f18303f = null;
            this.f18304g = null;
            this.f18305h = null;
            this.f18306i = PorterDuff.Mode.SRC_IN;
            this.f18307j = null;
            this.f18308k = 1.0f;
            this.f18309l = 1.0f;
            this.f18311n = Constants.MAX_HOST_LENGTH;
            this.f18312o = 0.0f;
            this.f18313p = 0.0f;
            this.f18314q = 0.0f;
            this.f18315r = 0;
            this.f18316s = 0;
            this.f18317t = 0;
            this.f18318u = 0;
            this.f18319v = false;
            this.f18320w = Paint.Style.FILL_AND_STROKE;
            this.f18298a = cVar.f18298a;
            this.f18299b = cVar.f18299b;
            this.f18300c = cVar.f18300c;
            this.f18310m = cVar.f18310m;
            this.f18301d = cVar.f18301d;
            this.f18302e = cVar.f18302e;
            this.f18303f = cVar.f18303f;
            this.f18306i = cVar.f18306i;
            this.f18305h = cVar.f18305h;
            this.f18311n = cVar.f18311n;
            this.f18308k = cVar.f18308k;
            this.f18317t = cVar.f18317t;
            this.f18315r = cVar.f18315r;
            this.f18319v = cVar.f18319v;
            this.f18309l = cVar.f18309l;
            this.f18312o = cVar.f18312o;
            this.f18313p = cVar.f18313p;
            this.f18314q = cVar.f18314q;
            this.f18316s = cVar.f18316s;
            this.f18318u = cVar.f18318u;
            this.f18304g = cVar.f18304g;
            this.f18320w = cVar.f18320w;
            if (cVar.f18307j != null) {
                this.f18307j = new Rect(cVar.f18307j);
            }
        }
    }
}
