package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import com.google.firebase.perf.util.Constants;
import f0.k;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class g extends androidx.vectordrawable.graphics.drawable.f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final PorterDuff.Mode f5123o = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f5124c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PorterDuffColorFilter f5125e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorFilter f5126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable.ConstantState f5129k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float[] f5130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Matrix f5131m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f5132n;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b extends f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5159b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f5158a = g0.d.d(string2);
            }
            this.f5160c = k.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.h(xmlPullParser, "pathData")) {
                TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5096d);
                f(typedArrayI, xmlPullParser);
                typedArrayI.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        C0072g f5180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorStateList f5181c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f5182d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f5183e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Bitmap f5184f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f5185g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f5186h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f5187i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f5188j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f5189k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Paint f5190l;

        public h(h hVar) {
            this.f5181c = null;
            this.f5182d = g.f5123o;
            if (hVar != null) {
                this.f5179a = hVar.f5179a;
                C0072g c0072g = new C0072g(hVar.f5180b);
                this.f5180b = c0072g;
                if (hVar.f5180b.f5167e != null) {
                    c0072g.f5167e = new Paint(hVar.f5180b.f5167e);
                }
                if (hVar.f5180b.f5166d != null) {
                    this.f5180b.f5166d = new Paint(hVar.f5180b.f5166d);
                }
                this.f5181c = hVar.f5181c;
                this.f5182d = hVar.f5182d;
                this.f5183e = hVar.f5183e;
            }
        }

        public boolean a(int i10, int i11) {
            return i10 == this.f5184f.getWidth() && i11 == this.f5184f.getHeight();
        }

        public boolean b() {
            return !this.f5189k && this.f5185g == this.f5181c && this.f5186h == this.f5182d && this.f5188j == this.f5183e && this.f5187i == this.f5180b.getRootAlpha();
        }

        public void c(int i10, int i11) {
            if (this.f5184f == null || !a(i10, i11)) {
                this.f5184f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f5189k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f5184f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f5190l == null) {
                Paint paint = new Paint();
                this.f5190l = paint;
                paint.setFilterBitmap(true);
            }
            this.f5190l.setAlpha(this.f5180b.getRootAlpha());
            this.f5190l.setColorFilter(colorFilter);
            return this.f5190l;
        }

        public boolean f() {
            return this.f5180b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f5180b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5179a;
        }

        public boolean h(int[] iArr) {
            boolean zG = this.f5180b.g(iArr);
            this.f5189k |= zG;
            return zG;
        }

        public void i() {
            this.f5185g = this.f5181c;
            this.f5186h = this.f5182d;
            this.f5187i = this.f5180b.getRootAlpha();
            this.f5188j = this.f5183e;
            this.f5189k = false;
        }

        public void j(int i10, int i11) {
            this.f5184f.eraseColor(0);
            this.f5180b.b(new Canvas(this.f5184f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new g(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new g(this);
        }

        public h() {
            this.f5181c = null;
            this.f5182d = g.f5123o;
            this.f5180b = new C0072g();
        }
    }

    g() {
        this.f5128j = true;
        this.f5130l = new float[9];
        this.f5131m = new Matrix();
        this.f5132n = new Rect();
        this.f5124c = new h();
    }

    static int a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static g b(Resources resources, int i10, Resources.Theme theme) {
        g gVar = new g();
        gVar.f5122a = f0.h.e(resources, i10, theme);
        gVar.f5129k = new i(gVar.f5122a.getConstantState());
        return gVar;
    }

    private void d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f5124c;
        C0072g c0072g = hVar.f5180b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0072g.f5170h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5146b.add(cVar);
                    if (cVar.getPathName() != null) {
                        c0072g.f5178p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f5179a = cVar.f5161d | hVar.f5179a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5146b.add(bVar);
                    if (bVar.getPathName() != null) {
                        c0072g.f5178p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f5179a = bVar.f5161d | hVar.f5179a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5146b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        c0072g.f5178p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f5179a = dVar2.f5155k | hVar.f5179a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean e() {
        return isAutoMirrored() && h0.a.f(this) == 1;
    }

    private static PorterDuff.Mode f(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f5124c;
        C0072g c0072g = hVar.f5180b;
        hVar.f5182d = f(k.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListC = k.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListC != null) {
            hVar.f5181c = colorStateListC;
        }
        hVar.f5183e = k.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f5183e);
        c0072g.f5173k = k.f(typedArray, xmlPullParser, "viewportWidth", 7, c0072g.f5173k);
        float f10 = k.f(typedArray, xmlPullParser, "viewportHeight", 8, c0072g.f5174l);
        c0072g.f5174l = f10;
        if (c0072g.f5173k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f10 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c0072g.f5171i = typedArray.getDimension(3, c0072g.f5171i);
        float dimension = typedArray.getDimension(2, c0072g.f5172j);
        c0072g.f5172j = dimension;
        if (c0072g.f5171i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        c0072g.setAlpha(k.f(typedArray, xmlPullParser, "alpha", 4, c0072g.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            c0072g.f5176n = string;
            c0072g.f5178p.put(string, c0072g);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    Object c(String str) {
        return this.f5124c.f5180b.f5178p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f5122a;
        if (drawable == null) {
            return false;
        }
        h0.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f5132n);
        if (this.f5132n.width() <= 0 || this.f5132n.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f5126h;
        if (colorFilter == null) {
            colorFilter = this.f5125e;
        }
        canvas.getMatrix(this.f5131m);
        this.f5131m.getValues(this.f5130l);
        float fAbs = Math.abs(this.f5130l[0]);
        float fAbs2 = Math.abs(this.f5130l[4]);
        float fAbs3 = Math.abs(this.f5130l[1]);
        float fAbs4 = Math.abs(this.f5130l[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f5132n.width() * fAbs);
        int iHeight = (int) (this.f5132n.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f5132n;
        canvas.translate(rect.left, rect.top);
        if (e()) {
            canvas.translate(this.f5132n.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f5132n.offsetTo(0, 0);
        this.f5124c.c(iMin, iMin2);
        if (!this.f5128j) {
            this.f5124c.j(iMin, iMin2);
        } else if (!this.f5124c.b()) {
            this.f5124c.j(iMin, iMin2);
            this.f5124c.i();
        }
        this.f5124c.d(canvas, colorFilter, this.f5132n);
        canvas.restoreToCount(iSave);
    }

    void g(boolean z10) {
        this.f5128j = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f5122a;
        return drawable != null ? h0.a.d(drawable) : this.f5124c.f5180b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f5122a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f5124c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f5122a;
        return drawable != null ? h0.a.e(drawable) : this.f5126h;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f5122a != null) {
            return new i(this.f5122a.getConstantState());
        }
        this.f5124c.f5179a = getChangingConfigurations();
        return this.f5124c;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f5122a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f5124c.f5180b.f5172j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f5122a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f5124c.f5180b.f5171i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    PorterDuffColorFilter i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f5122a;
        return drawable != null ? h0.a.h(drawable) : this.f5124c.f5183e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f5124c;
        if (hVar == null) {
            return false;
        }
        if (hVar.g()) {
            return true;
        }
        ColorStateList colorStateList = this.f5124c.f5181c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f5127i && super.mutate() == this) {
            this.f5124c = new h(this.f5124c);
            this.f5127i = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f5124c;
        ColorStateList colorStateList = hVar.f5181c;
        if (colorStateList == null || (mode = hVar.f5182d) == null) {
            z10 = false;
        } else {
            this.f5125e = i(this.f5125e, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f5124c.f5180b.getRootAlpha() != i10) {
            this.f5124c.f5180b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            h0.a.j(drawable, z10);
        } else {
            this.f5124c.f5183e = z10;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            h0.a.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            h0.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f5124c;
        if (hVar.f5181c != colorStateList) {
            hVar.f5181c = colorStateList;
            this.f5125e = i(this.f5125e, colorStateList, hVar.f5182d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            h0.a.p(drawable, mode);
            return;
        }
        h hVar = this.f5124c;
        if (hVar.f5182d != mode) {
            hVar.f5182d = mode;
            this.f5125e = i(this.f5125e, hVar.f5181c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f5122a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f5191a;

        public i(Drawable.ConstantState constantState) {
            this.f5191a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f5191a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5191a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g();
            gVar.f5122a = (VectorDrawable) this.f5191a.newDrawable();
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            g gVar = new g();
            gVar.f5122a = (VectorDrawable) this.f5191a.newDrawable(resources);
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            g gVar = new g();
            gVar.f5122a = (VectorDrawable) this.f5191a.newDrawable(resources, theme);
            return gVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f5126h = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static abstract class f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected g0.d.b[] f5158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f5159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5161d;

        public f() {
            super();
            this.f5158a = null;
            this.f5160c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            g0.d.b[] bVarArr = this.f5158a;
            if (bVarArr != null) {
                g0.d.b.h(bVarArr, path);
            }
        }

        public g0.d.b[] getPathData() {
            return this.f5158a;
        }

        public String getPathName() {
            return this.f5159b;
        }

        public void setPathData(g0.d.b[] bVarArr) {
            if (g0.d.b(this.f5158a, bVarArr)) {
                g0.d.k(this.f5158a, bVarArr);
            } else {
                this.f5158a = g0.d.f(bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f5158a = null;
            this.f5160c = 0;
            this.f5159b = fVar.f5159b;
            this.f5161d = fVar.f5161d;
            this.f5158a = g0.d.f(fVar.f5158a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f5122a;
        if (drawable != null) {
            h0.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f5124c;
        hVar.f5180b = new C0072g();
        TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5093a);
        h(typedArrayI, xmlPullParser, theme);
        typedArrayI.recycle();
        hVar.f5179a = getChangingConfigurations();
        hVar.f5189k = true;
        d(resources, xmlPullParser, attributeSet, theme);
        this.f5125e = i(this.f5125e, hVar.f5181c, hVar.f5182d);
    }

    g(h hVar) {
        this.f5128j = true;
        this.f5130l = new float[9];
        this.f5131m = new Matrix();
        this.f5132n = new Rect();
        this.f5124c = hVar;
        this.f5125e = i(this.f5125e, hVar.f5181c, hVar.f5182d);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f5133e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        f0.d f5134f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f5135g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        f0.d f5136h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f5137i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f5138j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f5139k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f5140l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f5141m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Paint.Cap f5142n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Paint.Join f5143o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f5144p;

        c() {
            this.f5135g = 0.0f;
            this.f5137i = 1.0f;
            this.f5138j = 1.0f;
            this.f5139k = 0.0f;
            this.f5140l = 1.0f;
            this.f5141m = 0.0f;
            this.f5142n = Paint.Cap.BUTT;
            this.f5143o = Paint.Join.MITER;
            this.f5144p = 4.0f;
        }

        private Paint.Cap e(int i10, Paint.Cap cap) {
            if (i10 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i10 != 1) {
                return i10 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        private Paint.Join f(int i10, Paint.Join join) {
            if (i10 == 0) {
                return Paint.Join.MITER;
            }
            if (i10 != 1) {
                return i10 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f5133e = null;
            if (k.h(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f5159b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f5158a = g0.d.d(string2);
                }
                this.f5136h = k.e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f5138j = k.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f5138j);
                this.f5142n = e(k.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f5142n);
                this.f5143o = f(k.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f5143o);
                this.f5144p = k.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f5144p);
                this.f5134f = k.e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f5137i = k.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f5137i);
                this.f5135g = k.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f5135g);
                this.f5140l = k.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f5140l);
                this.f5141m = k.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f5141m);
                this.f5139k = k.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f5139k);
                this.f5160c = k.g(typedArray, xmlPullParser, "fillType", 13, this.f5160c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean a() {
            return this.f5136h.i() || this.f5134f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean b(int[] iArr) {
            return this.f5134f.j(iArr) | this.f5136h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5095c);
            h(typedArrayI, xmlPullParser, theme);
            typedArrayI.recycle();
        }

        float getFillAlpha() {
            return this.f5138j;
        }

        int getFillColor() {
            return this.f5136h.e();
        }

        float getStrokeAlpha() {
            return this.f5137i;
        }

        int getStrokeColor() {
            return this.f5134f.e();
        }

        float getStrokeWidth() {
            return this.f5135g;
        }

        float getTrimPathEnd() {
            return this.f5140l;
        }

        float getTrimPathOffset() {
            return this.f5141m;
        }

        float getTrimPathStart() {
            return this.f5139k;
        }

        void setFillAlpha(float f10) {
            this.f5138j = f10;
        }

        void setFillColor(int i10) {
            this.f5136h.k(i10);
        }

        void setStrokeAlpha(float f10) {
            this.f5137i = f10;
        }

        void setStrokeColor(int i10) {
            this.f5134f.k(i10);
        }

        void setStrokeWidth(float f10) {
            this.f5135g = f10;
        }

        void setTrimPathEnd(float f10) {
            this.f5140l = f10;
        }

        void setTrimPathOffset(float f10) {
            this.f5141m = f10;
        }

        void setTrimPathStart(float f10) {
            this.f5139k = f10;
        }

        c(c cVar) {
            super(cVar);
            this.f5135g = 0.0f;
            this.f5137i = 1.0f;
            this.f5138j = 1.0f;
            this.f5139k = 0.0f;
            this.f5140l = 1.0f;
            this.f5141m = 0.0f;
            this.f5142n = Paint.Cap.BUTT;
            this.f5143o = Paint.Join.MITER;
            this.f5144p = 4.0f;
            this.f5133e = cVar.f5133e;
            this.f5134f = cVar.f5134f;
            this.f5135g = cVar.f5135g;
            this.f5137i = cVar.f5137i;
            this.f5136h = cVar.f5136h;
            this.f5160c = cVar.f5160c;
            this.f5138j = cVar.f5138j;
            this.f5139k = cVar.f5139k;
            this.f5140l = cVar.f5140l;
            this.f5141m = cVar.f5141m;
            this.f5142n = cVar.f5142n;
            this.f5143o = cVar.f5143o;
            this.f5144p = cVar.f5144p;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class C0072g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final Matrix f5162q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Path f5163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Path f5164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Matrix f5165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f5166d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f5167e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PathMeasure f5168f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5169g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final d f5170h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f5171i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f5172j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f5173k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f5174l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f5175m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f5176n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f5177o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final androidx.collection.a f5178p;

        public C0072g() {
            this.f5165c = new Matrix();
            this.f5171i = 0.0f;
            this.f5172j = 0.0f;
            this.f5173k = 0.0f;
            this.f5174l = 0.0f;
            this.f5175m = Constants.MAX_HOST_LENGTH;
            this.f5176n = null;
            this.f5177o = null;
            this.f5178p = new androidx.collection.a();
            this.f5170h = new d();
            this.f5163a = new Path();
            this.f5164b = new Path();
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f5145a.set(matrix);
            dVar2.f5145a.preConcat(dVar2.f5154j);
            canvas.save();
            int i12 = 0;
            while (i12 < dVar2.f5146b.size()) {
                e eVar = (e) dVar2.f5146b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar2.f5145a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar2, (f) eVar, canvas, i10, i11, colorFilter);
                }
                i12++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f5173k;
            float f11 = i11 / this.f5174l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f5145a;
            this.f5165c.set(matrix);
            this.f5165c.postScale(f10, f11);
            float fE = e(matrix);
            if (fE == 0.0f) {
                return;
            }
            fVar.d(this.f5163a);
            Path path = this.f5163a;
            this.f5164b.reset();
            if (fVar.c()) {
                this.f5164b.setFillType(fVar.f5160c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f5164b.addPath(path, this.f5165c);
                canvas.clipPath(this.f5164b);
                return;
            }
            c cVar = (c) fVar;
            float f12 = cVar.f5139k;
            if (f12 != 0.0f || cVar.f5140l != 1.0f) {
                float f13 = cVar.f5141m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f5140l + f13) % 1.0f;
                if (this.f5168f == null) {
                    this.f5168f = new PathMeasure();
                }
                this.f5168f.setPath(this.f5163a, false);
                float length = this.f5168f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f5168f.getSegment(f16, length, path, true);
                    this.f5168f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f5168f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f5164b.addPath(path, this.f5165c);
            if (cVar.f5136h.l()) {
                f0.d dVar2 = cVar.f5136h;
                if (this.f5167e == null) {
                    Paint paint = new Paint(1);
                    this.f5167e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f5167e;
                if (dVar2.h()) {
                    Shader shaderF = dVar2.f();
                    shaderF.setLocalMatrix(this.f5165c);
                    paint2.setShader(shaderF);
                    paint2.setAlpha(Math.round(cVar.f5138j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(Constants.MAX_HOST_LENGTH);
                    paint2.setColor(g.a(dVar2.e(), cVar.f5138j));
                }
                paint2.setColorFilter(colorFilter);
                this.f5164b.setFillType(cVar.f5160c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f5164b, paint2);
            }
            if (cVar.f5134f.l()) {
                f0.d dVar3 = cVar.f5134f;
                if (this.f5166d == null) {
                    Paint paint3 = new Paint(1);
                    this.f5166d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f5166d;
                Paint.Join join = cVar.f5143o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f5142n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f5144p);
                if (dVar3.h()) {
                    Shader shaderF2 = dVar3.f();
                    shaderF2.setLocalMatrix(this.f5165c);
                    paint4.setShader(shaderF2);
                    paint4.setAlpha(Math.round(cVar.f5137i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(Constants.MAX_HOST_LENGTH);
                    paint4.setColor(g.a(dVar3.e(), cVar.f5137i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f5135g * fMin * fE);
                canvas.drawPath(this.f5164b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fA) / fMax;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f5170h, f5162q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f5177o == null) {
                this.f5177o = Boolean.valueOf(this.f5170h.a());
            }
            return this.f5177o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f5170h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f5175m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f5175m = i10;
        }

        public C0072g(C0072g c0072g) {
            this.f5165c = new Matrix();
            this.f5171i = 0.0f;
            this.f5172j = 0.0f;
            this.f5173k = 0.0f;
            this.f5174l = 0.0f;
            this.f5175m = Constants.MAX_HOST_LENGTH;
            this.f5176n = null;
            this.f5177o = null;
            androidx.collection.a aVar = new androidx.collection.a();
            this.f5178p = aVar;
            this.f5170h = new d(c0072g.f5170h, aVar);
            this.f5163a = new Path(c0072g.f5163a);
            this.f5164b = new Path(c0072g.f5164b);
            this.f5171i = c0072g.f5171i;
            this.f5172j = c0072g.f5172j;
            this.f5173k = c0072g.f5173k;
            this.f5174l = c0072g.f5174l;
            this.f5169g = c0072g.f5169g;
            this.f5175m = c0072g.f5175m;
            this.f5176n = c0072g.f5176n;
            String str = c0072g.f5176n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f5177o = c0072g.f5177o;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f5145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList f5146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f5147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f5148d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f5149e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f5150f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f5151g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f5152h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f5153i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final Matrix f5154j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f5155k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int[] f5156l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f5157m;

        public d(d dVar, androidx.collection.a aVar) {
            f bVar;
            super();
            this.f5145a = new Matrix();
            this.f5146b = new ArrayList();
            this.f5147c = 0.0f;
            this.f5148d = 0.0f;
            this.f5149e = 0.0f;
            this.f5150f = 1.0f;
            this.f5151g = 1.0f;
            this.f5152h = 0.0f;
            this.f5153i = 0.0f;
            Matrix matrix = new Matrix();
            this.f5154j = matrix;
            this.f5157m = null;
            this.f5147c = dVar.f5147c;
            this.f5148d = dVar.f5148d;
            this.f5149e = dVar.f5149e;
            this.f5150f = dVar.f5150f;
            this.f5151g = dVar.f5151g;
            this.f5152h = dVar.f5152h;
            this.f5153i = dVar.f5153i;
            this.f5156l = dVar.f5156l;
            String str = dVar.f5157m;
            this.f5157m = str;
            this.f5155k = dVar.f5155k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f5154j);
            ArrayList arrayList = dVar.f5146b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj = arrayList.get(i10);
                if (obj instanceof d) {
                    this.f5146b.add(new d((d) obj, aVar));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f5146b.add(bVar);
                    Object obj2 = bVar.f5159b;
                    if (obj2 != null) {
                        aVar.put(obj2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f5154j.reset();
            this.f5154j.postTranslate(-this.f5148d, -this.f5149e);
            this.f5154j.postScale(this.f5150f, this.f5151g);
            this.f5154j.postRotate(this.f5147c, 0.0f, 0.0f);
            this.f5154j.postTranslate(this.f5152h + this.f5148d, this.f5153i + this.f5149e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f5156l = null;
            this.f5147c = k.f(typedArray, xmlPullParser, "rotation", 5, this.f5147c);
            this.f5148d = typedArray.getFloat(1, this.f5148d);
            this.f5149e = typedArray.getFloat(2, this.f5149e);
            this.f5150f = k.f(typedArray, xmlPullParser, "scaleX", 3, this.f5150f);
            this.f5151g = k.f(typedArray, xmlPullParser, "scaleY", 4, this.f5151g);
            this.f5152h = k.f(typedArray, xmlPullParser, "translateX", 6, this.f5152h);
            this.f5153i = k.f(typedArray, xmlPullParser, "translateY", 7, this.f5153i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5157m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean a() {
            for (int i10 = 0; i10 < this.f5146b.size(); i10++) {
                if (((e) this.f5146b.get(i10)).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i10 = 0; i10 < this.f5146b.size(); i10++) {
                zB |= ((e) this.f5146b.get(i10)).b(iArr);
            }
            return zB;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5094b);
            e(typedArrayI, xmlPullParser);
            typedArrayI.recycle();
        }

        public String getGroupName() {
            return this.f5157m;
        }

        public Matrix getLocalMatrix() {
            return this.f5154j;
        }

        public float getPivotX() {
            return this.f5148d;
        }

        public float getPivotY() {
            return this.f5149e;
        }

        public float getRotation() {
            return this.f5147c;
        }

        public float getScaleX() {
            return this.f5150f;
        }

        public float getScaleY() {
            return this.f5151g;
        }

        public float getTranslateX() {
            return this.f5152h;
        }

        public float getTranslateY() {
            return this.f5153i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f5148d) {
                this.f5148d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f5149e) {
                this.f5149e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f5147c) {
                this.f5147c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f5150f) {
                this.f5150f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f5151g) {
                this.f5151g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f5152h) {
                this.f5152h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f5153i) {
                this.f5153i = f10;
                d();
            }
        }

        public d() {
            super();
            this.f5145a = new Matrix();
            this.f5146b = new ArrayList();
            this.f5147c = 0.0f;
            this.f5148d = 0.0f;
            this.f5149e = 0.0f;
            this.f5150f = 1.0f;
            this.f5151g = 1.0f;
            this.f5152h = 0.0f;
            this.f5153i = 0.0f;
            this.f5154j = new Matrix();
            this.f5157m = null;
        }
    }
}
