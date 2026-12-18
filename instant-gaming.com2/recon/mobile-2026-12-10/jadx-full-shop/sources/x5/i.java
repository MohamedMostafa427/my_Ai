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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
    private final o.c f18290a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f18291c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q.g[] f18292e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q.g[] f18293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final BitSet f18294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f18295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f18296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Matrix f18297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Path f18298m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Path f18299n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final RectF f18300o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final RectF f18301p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Region f18302q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Region f18303r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Paint f18304s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Paint f18305t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final w5.a f18306u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p.b f18307v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p f18308w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private PorterDuffColorFilter f18309x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private PorterDuffColorFilter f18310y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f18311z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements o.c {
        a() {
        }

        @Override // x5.o.c
        public x5.d a(x5.d dVar) {
            return dVar instanceof m ? dVar : new x5.b(-i.this.O(), dVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements p.b {
        b() {
        }

        @Override // x5.p.b
        public void a(q qVar, Matrix matrix, int i10) {
            i.this.f18294i.set(i10 + 4, qVar.e());
            i.this.f18293h[i10] = qVar.f(matrix);
        }

        @Override // x5.p.b
        public void b(q qVar, Matrix matrix, int i10) {
            i.this.f18294i.set(i10, qVar.e());
            i.this.f18292e[i10] = qVar.f(matrix);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface d {
        void a(float f10);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class e extends f1.i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18337b;

        e(int i10) {
            super("cornerSizeAtIndex" + i10);
            this.f18337b = i10;
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(i iVar) {
            if (iVar.G != null) {
                return iVar.G[this.f18337b];
            }
            return 0.0f;
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(i iVar, float f10) {
            if (iVar.G == null || iVar.G[this.f18337b] == f10) {
                return;
            }
            iVar.G[this.f18337b] = f10;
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
        if (this.f18291c.f18315b == null || rectFB.isEmpty()) {
            return;
        }
        boolean z11 = z10 | (this.E == null);
        if (this.G == null) {
            this.G = new float[4];
        }
        o oVarD = this.f18291c.f18315b.d(iArr);
        for (int i10 = 0; i10 < 4; i10++) {
            float fA = this.f18308w.h(i10, oVarD).a(rectFB);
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
        this.D = M().z(this.f18290a);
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
        this.f18301p.set(B());
        float fO = O();
        this.f18301p.inset(fO, fO);
        return this.f18301p;
    }

    private boolean C0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f18309x;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f18310y;
        c cVar = this.f18291c;
        this.f18309x = p(cVar.f18321h, cVar.f18322i, this.f18304s, true);
        c cVar2 = this.f18291c;
        this.f18310y = p(cVar2.f18320g, cVar2.f18322i, this.f18305t, false);
        c cVar3 = this.f18291c;
        if (cVar3.f18335v) {
            this.f18306u.d(cVar3.f18321h.getColorForState(getState(), 0));
        }
        return (p0.b.a(porterDuffColorFilter, this.f18309x) && p0.b.a(porterDuffColorFilter2, this.f18310y)) ? false : true;
    }

    private void D0() {
        float fU = U();
        this.f18291c.f18332s = (int) Math.ceil(0.75f * fU);
        this.f18291c.f18333t = (int) Math.ceil(fU * 0.25f);
        C0();
        Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float O() {
        if (X()) {
            return this.f18305t.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean V() {
        c cVar = this.f18291c;
        int i10 = cVar.f18331r;
        if (i10 == 1 || cVar.f18332s <= 0) {
            return false;
        }
        return i10 == 2 || f0();
    }

    private boolean W() {
        Paint.Style style = this.f18291c.f18336w;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean X() {
        Paint.Style style = this.f18291c.f18336w;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f18305t.getStrokeWidth() > 0.0f;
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
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.A.width()) + (this.f18291c.f18332s * 2) + iWidth, ((int) this.A.height()) + (this.f18291c.f18332s * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.f18291c.f18332s) - iWidth;
            float f11 = (getBounds().top - this.f18291c.f18332s) - iHeight;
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
        this.f18311z = iQ;
        if (iQ != color) {
            return new PorterDuffColorFilter(iQ, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void k(RectF rectF, Path path) {
        l(rectF, path);
        if (this.f18291c.f18324k != 1.0f) {
            this.f18297l.reset();
            Matrix matrix = this.f18297l;
            float f10 = this.f18291c.f18324k;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f18297l);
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
        this.f18308w.f(this.D, this.H, this.f18291c.f18325l, C(), null, this.f18299n);
    }

    private PorterDuffColorFilter o(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = q(colorForState);
        }
        this.f18311z = colorForState;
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
            colorStateList = ColorStateList.valueOf(o5.a.c(context, k5.c.f14391o, i.class.getSimpleName()));
        }
        i iVar = new i();
        iVar.Y(context);
        iVar.k0(colorStateList);
        iVar.j0(f10);
        return iVar;
    }

    private void u(Canvas canvas) {
        this.f18294i.cardinality();
        if (this.f18291c.f18333t != 0) {
            canvas.drawPath(this.f18298m, this.f18306u.c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f18292e[i10].b(this.f18306u, this.f18291c.f18332s, canvas);
            this.f18293h[i10].b(this.f18306u, this.f18291c.f18332s, canvas);
        }
        if (this.B) {
            int iJ = J();
            int iK = K();
            canvas.translate(-iJ, -iK);
            canvas.drawPath(this.f18298m, K);
            canvas.translate(iJ, iK);
        }
    }

    private void v(Canvas canvas) {
        x(canvas, this.f18304s, this.f18298m, this.f18291c.f18314a, this.G, B());
    }

    private void x(Canvas canvas, Paint paint, Path path, o oVar, float[] fArr, RectF rectF) {
        float fM = m(rectF, oVar, fArr);
        if (fM < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f10 = fM * this.f18291c.f18325l;
            canvas.drawRoundRect(rectF, f10, f10, paint);
        }
    }

    private boolean y0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f18291c.f18318e == null || color2 == (colorForState2 = this.f18291c.f18318e.getColorForState(iArr, (color2 = this.f18304s.getColor())))) {
            z10 = false;
        } else {
            this.f18304s.setColor(colorForState2);
            z10 = true;
        }
        if (this.f18291c.f18319f == null || color == (colorForState = this.f18291c.f18319f.getColorForState(iArr, (color = this.f18305t.getColor())))) {
            return z10;
        }
        this.f18305t.setColor(colorForState);
        return true;
    }

    private void z0(int[] iArr) {
        A0(iArr, false);
    }

    public float A() {
        float[] fArr = this.G;
        return fArr != null ? fArr[1] : this.f18291c.f18314a.l().a(B());
    }

    protected RectF B() {
        this.f18300o.set(getBounds());
        return this.f18300o;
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
            fA = (this.f18308w.h(3, M()).a(rectFB) + this.f18308w.h(2, M()).a(rectFB)) - this.f18308w.h(1, M()).a(rectFB);
            fA2 = this.f18308w.h(0, M()).a(rectFB);
        }
        return (fA - fA2) / 2.0f;
    }

    public float E() {
        return this.f18291c.f18329p;
    }

    public ColorStateList F() {
        return this.f18291c.f18318e;
    }

    public float G() {
        return this.f18291c.f18325l;
    }

    public float H() {
        return this.f18291c.f18328o;
    }

    public int I() {
        return this.f18311z;
    }

    public int J() {
        c cVar = this.f18291c;
        return (int) (((double) cVar.f18333t) * Math.sin(Math.toRadians(cVar.f18334u)));
    }

    public int K() {
        c cVar = this.f18291c;
        return (int) (((double) cVar.f18333t) * Math.cos(Math.toRadians(cVar.f18334u)));
    }

    public int L() {
        return this.f18291c.f18332s;
    }

    public o M() {
        return this.f18291c.f18314a;
    }

    public ColorStateList N() {
        return this.f18291c.f18319f;
    }

    public float P() {
        return this.f18291c.f18326m;
    }

    public ColorStateList Q() {
        return this.f18291c.f18321h;
    }

    public float R() {
        float[] fArr = this.G;
        return fArr != null ? fArr[3] : this.f18291c.f18314a.r().a(B());
    }

    public float S() {
        float[] fArr = this.G;
        return fArr != null ? fArr[0] : this.f18291c.f18314a.t().a(B());
    }

    public float T() {
        return this.f18291c.f18330q;
    }

    public float U() {
        return E() + T();
    }

    public void Y(Context context) {
        this.f18291c.f18316c = new q5.a(context);
        D0();
    }

    public boolean a0() {
        q5.a aVar = this.f18291c.f18316c;
        return aVar != null && aVar.e();
    }

    public boolean b0() {
        if (this.f18291c.f18314a.v(B())) {
            return true;
        }
        float[] fArr = this.G;
        return fArr != null && s5.a.a(fArr) && this.f18291c.f18314a.u();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f18304s.setColorFilter(this.f18309x);
        int alpha = this.f18304s.getAlpha();
        this.f18304s.setAlpha(d0(alpha, this.f18291c.f18327n));
        this.f18305t.setColorFilter(this.f18310y);
        this.f18305t.setStrokeWidth(this.f18291c.f18326m);
        int alpha2 = this.f18305t.getAlpha();
        this.f18305t.setAlpha(d0(alpha2, this.f18291c.f18327n));
        if (W()) {
            if (this.f18295j) {
                k(B(), this.f18298m);
                this.f18295j = false;
            }
            c0(canvas);
            v(canvas);
        }
        if (X()) {
            if (this.f18296k) {
                n();
                this.f18296k = false;
            }
            y(canvas);
        }
        this.f18304s.setAlpha(alpha);
        this.f18305t.setAlpha(alpha2);
    }

    public boolean f0() {
        return (b0() || this.f18298m.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void g0(float f10) {
        setShapeAppearanceModel(this.f18291c.f18314a.x(f10));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f18291c.f18327n;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f18291c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f18291c.f18331r == 2) {
            return;
        }
        RectF rectFB = B();
        if (rectFB.isEmpty()) {
            return;
        }
        float fM = m(rectFB, this.f18291c.f18314a, this.G);
        if (fM >= 0.0f) {
            outline.setRoundRect(getBounds(), fM * this.f18291c.f18325l);
            return;
        }
        if (this.f18295j) {
            k(rectFB, this.f18298m);
            this.f18295j = false;
        }
        com.google.android.material.drawable.d.l(outline, this.f18298m);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f18291c.f18323j;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f18302q.set(getBounds());
        k(B(), this.f18298m);
        this.f18303r.setPath(this.f18298m, this.f18302q);
        this.f18302q.op(this.f18303r, Region.Op.DIFFERENCE);
        return this.f18302q;
    }

    public void h0(x5.d dVar) {
        setShapeAppearanceModel(this.f18291c.f18314a.y(dVar));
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
        this.f18295j = true;
        this.f18296k = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f18291c.f18321h;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f18291c.f18320g;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f18291c.f18319f;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f18291c.f18318e;
        if (colorStateList4 != null && colorStateList4.isStateful()) {
            return true;
        }
        w wVar = this.f18291c.f18315b;
        return wVar != null && wVar.f();
    }

    public void j0(float f10) {
        c cVar = this.f18291c;
        if (cVar.f18329p != f10) {
            cVar.f18329p = f10;
            D0();
        }
    }

    public void k0(ColorStateList colorStateList) {
        c cVar = this.f18291c;
        if (cVar.f18318e != colorStateList) {
            cVar.f18318e = colorStateList;
            onStateChange(getState());
        }
    }

    protected final void l(RectF rectF, Path path) {
        p pVar = this.f18308w;
        c cVar = this.f18291c;
        pVar.f(cVar.f18314a, this.G, cVar.f18325l, rectF, this.f18307v, path);
    }

    public void l0(float f10) {
        c cVar = this.f18291c;
        if (cVar.f18325l != f10) {
            cVar.f18325l = f10;
            this.f18295j = true;
            this.f18296k = true;
            invalidateSelf();
        }
    }

    public void m0(d dVar) {
        this.I = dVar;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f18291c = new c(this.f18291c);
        return this;
    }

    public void n0(int i10, int i11, int i12, int i13) {
        c cVar = this.f18291c;
        if (cVar.f18323j == null) {
            cVar.f18323j = new Rect();
        }
        this.f18291c.f18323j.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    public void o0(Paint.Style style) {
        this.f18291c.f18336w = style;
        Z();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f18295j = true;
        this.f18296k = true;
        super.onBoundsChange(rect);
        if (this.f18291c.f18315b != null && !rect.isEmpty()) {
            A0(getState(), this.C);
        }
        this.C = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.w.b
    protected boolean onStateChange(int[] iArr) {
        if (this.f18291c.f18315b != null) {
            z0(iArr);
        }
        boolean z10 = y0(iArr) || C0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public void p0(float f10) {
        c cVar = this.f18291c;
        if (cVar.f18328o != f10) {
            cVar.f18328o = f10;
            D0();
        }
    }

    protected int q(int i10) {
        float fU = U() + H();
        q5.a aVar = this.f18291c.f18316c;
        return aVar != null ? aVar.c(i10, fU) : i10;
    }

    public void q0(boolean z10) {
        this.B = z10;
    }

    public void r0(int i10) {
        this.f18306u.d(i10);
        this.f18291c.f18335v = false;
        Z();
    }

    public void s0(int i10) {
        c cVar = this.f18291c;
        if (cVar.f18331r != i10) {
            cVar.f18331r = i10;
            Z();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f18291c;
        if (cVar.f18327n != i10) {
            cVar.f18327n = i10;
            Z();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f18291c.f18317d = colorFilter;
        Z();
    }

    @Override // x5.r
    public void setShapeAppearanceModel(o oVar) {
        c cVar = this.f18291c;
        cVar.f18314a = oVar;
        cVar.f18315b = null;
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
        this.f18291c.f18321h = colorStateList;
        C0();
        Z();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f18291c;
        if (cVar.f18322i != mode) {
            cVar.f18322i = mode;
            C0();
            Z();
        }
    }

    public void t0(w wVar) {
        c cVar = this.f18291c;
        if (cVar.f18315b != wVar) {
            cVar.f18315b = wVar;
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
        x(canvas, paint, path, this.f18291c.f18314a, this.G, rectF);
    }

    public void w0(ColorStateList colorStateList) {
        c cVar = this.f18291c;
        if (cVar.f18319f != colorStateList) {
            cVar.f18319f = colorStateList;
            onStateChange(getState());
        }
    }

    public void x0(float f10) {
        this.f18291c.f18326m = f10;
        invalidateSelf();
    }

    protected void y(Canvas canvas) {
        x(canvas, this.f18305t, this.f18299n, this.D, this.H, C());
    }

    public float z() {
        float[] fArr = this.G;
        return fArr != null ? fArr[2] : this.f18291c.f18314a.j().a(B());
    }

    public i(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(o.e(context, attributeSet, i10, i11).m());
    }

    public i(o oVar) {
        this(new c(oVar, null));
    }

    protected i(c cVar) {
        p pVar;
        this.f18290a = new a();
        this.f18292e = new q.g[4];
        this.f18293h = new q.g[4];
        this.f18294i = new BitSet(8);
        this.f18297l = new Matrix();
        this.f18298m = new Path();
        this.f18299n = new Path();
        this.f18300o = new RectF();
        this.f18301p = new RectF();
        this.f18302q = new Region();
        this.f18303r = new Region();
        Paint paint = new Paint(1);
        this.f18304s = paint;
        Paint paint2 = new Paint(1);
        this.f18305t = paint2;
        this.f18306u = new w5.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            pVar = p.l();
        } else {
            pVar = new p();
        }
        this.f18308w = pVar;
        this.A = new RectF();
        this.B = true;
        this.C = true;
        this.F = new f1.k[4];
        this.f18291c = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        C0();
        y0(getState());
        this.f18307v = new b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        o f18314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        w f18315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        q5.a f18316c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ColorFilter f18317d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ColorStateList f18318e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ColorStateList f18319f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f18320g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        ColorStateList f18321h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        PorterDuff.Mode f18322i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Rect f18323j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f18324k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f18325l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f18326m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f18327n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f18328o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f18329p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f18330q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f18331r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f18332s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f18333t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f18334u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f18335v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Paint.Style f18336w;

        public c(o oVar, q5.a aVar) {
            this.f18318e = null;
            this.f18319f = null;
            this.f18320g = null;
            this.f18321h = null;
            this.f18322i = PorterDuff.Mode.SRC_IN;
            this.f18323j = null;
            this.f18324k = 1.0f;
            this.f18325l = 1.0f;
            this.f18327n = Constants.MAX_HOST_LENGTH;
            this.f18328o = 0.0f;
            this.f18329p = 0.0f;
            this.f18330q = 0.0f;
            this.f18331r = 0;
            this.f18332s = 0;
            this.f18333t = 0;
            this.f18334u = 0;
            this.f18335v = false;
            this.f18336w = Paint.Style.FILL_AND_STROKE;
            this.f18314a = oVar;
            this.f18316c = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            i iVar = new i(this);
            iVar.f18295j = true;
            iVar.f18296k = true;
            return iVar;
        }

        public c(c cVar) {
            this.f18318e = null;
            this.f18319f = null;
            this.f18320g = null;
            this.f18321h = null;
            this.f18322i = PorterDuff.Mode.SRC_IN;
            this.f18323j = null;
            this.f18324k = 1.0f;
            this.f18325l = 1.0f;
            this.f18327n = Constants.MAX_HOST_LENGTH;
            this.f18328o = 0.0f;
            this.f18329p = 0.0f;
            this.f18330q = 0.0f;
            this.f18331r = 0;
            this.f18332s = 0;
            this.f18333t = 0;
            this.f18334u = 0;
            this.f18335v = false;
            this.f18336w = Paint.Style.FILL_AND_STROKE;
            this.f18314a = cVar.f18314a;
            this.f18315b = cVar.f18315b;
            this.f18316c = cVar.f18316c;
            this.f18326m = cVar.f18326m;
            this.f18317d = cVar.f18317d;
            this.f18318e = cVar.f18318e;
            this.f18319f = cVar.f18319f;
            this.f18322i = cVar.f18322i;
            this.f18321h = cVar.f18321h;
            this.f18327n = cVar.f18327n;
            this.f18324k = cVar.f18324k;
            this.f18333t = cVar.f18333t;
            this.f18331r = cVar.f18331r;
            this.f18335v = cVar.f18335v;
            this.f18325l = cVar.f18325l;
            this.f18328o = cVar.f18328o;
            this.f18329p = cVar.f18329p;
            this.f18330q = cVar.f18330q;
            this.f18332s = cVar.f18332s;
            this.f18334u = cVar.f18334u;
            this.f18320g = cVar.f18320g;
            this.f18336w = cVar.f18336w;
            if (cVar.f18323j != null) {
                this.f18323j = new Rect(cVar.f18323j);
            }
        }
    }
}
