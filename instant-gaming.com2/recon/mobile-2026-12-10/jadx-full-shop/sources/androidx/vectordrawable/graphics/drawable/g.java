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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class g extends androidx.vectordrawable.graphics.drawable.f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final PorterDuff.Mode f5118o = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f5119c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PorterDuffColorFilter f5120e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorFilter f5121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5122i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5123j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable.ConstantState f5124k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float[] f5125l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Matrix f5126m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f5127n;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b extends f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5154b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f5153a = g0.d.d(string2);
            }
            this.f5155c = k.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.h(xmlPullParser, "pathData")) {
                TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5091d);
                f(typedArrayI, xmlPullParser);
                typedArrayI.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        C0072g f5175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorStateList f5176c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f5177d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f5178e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Bitmap f5179f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f5180g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f5181h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f5182i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f5183j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f5184k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Paint f5185l;

        public h(h hVar) {
            this.f5176c = null;
            this.f5177d = g.f5118o;
            if (hVar != null) {
                this.f5174a = hVar.f5174a;
                C0072g c0072g = new C0072g(hVar.f5175b);
                this.f5175b = c0072g;
                if (hVar.f5175b.f5162e != null) {
                    c0072g.f5162e = new Paint(hVar.f5175b.f5162e);
                }
                if (hVar.f5175b.f5161d != null) {
                    this.f5175b.f5161d = new Paint(hVar.f5175b.f5161d);
                }
                this.f5176c = hVar.f5176c;
                this.f5177d = hVar.f5177d;
                this.f5178e = hVar.f5178e;
            }
        }

        public boolean a(int i10, int i11) {
            return i10 == this.f5179f.getWidth() && i11 == this.f5179f.getHeight();
        }

        public boolean b() {
            return !this.f5184k && this.f5180g == this.f5176c && this.f5181h == this.f5177d && this.f5183j == this.f5178e && this.f5182i == this.f5175b.getRootAlpha();
        }

        public void c(int i10, int i11) {
            if (this.f5179f == null || !a(i10, i11)) {
                this.f5179f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f5184k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f5179f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f5185l == null) {
                Paint paint = new Paint();
                this.f5185l = paint;
                paint.setFilterBitmap(true);
            }
            this.f5185l.setAlpha(this.f5175b.getRootAlpha());
            this.f5185l.setColorFilter(colorFilter);
            return this.f5185l;
        }

        public boolean f() {
            return this.f5175b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f5175b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5174a;
        }

        public boolean h(int[] iArr) {
            boolean zG = this.f5175b.g(iArr);
            this.f5184k |= zG;
            return zG;
        }

        public void i() {
            this.f5180g = this.f5176c;
            this.f5181h = this.f5177d;
            this.f5182i = this.f5175b.getRootAlpha();
            this.f5183j = this.f5178e;
            this.f5184k = false;
        }

        public void j(int i10, int i11) {
            this.f5179f.eraseColor(0);
            this.f5175b.b(new Canvas(this.f5179f), i10, i11, null);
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
            this.f5176c = null;
            this.f5177d = g.f5118o;
            this.f5175b = new C0072g();
        }
    }

    g() {
        this.f5123j = true;
        this.f5125l = new float[9];
        this.f5126m = new Matrix();
        this.f5127n = new Rect();
        this.f5119c = new h();
    }

    static int a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static g b(Resources resources, int i10, Resources.Theme theme) {
        g gVar = new g();
        gVar.f5117a = f0.h.f(resources, i10, theme);
        gVar.f5124k = new i(gVar.f5117a.getConstantState());
        return gVar;
    }

    private void d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f5119c;
        C0072g c0072g = hVar.f5175b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0072g.f5165h);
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
                    dVar.f5141b.add(cVar);
                    if (cVar.getPathName() != null) {
                        c0072g.f5173p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f5174a = cVar.f5156d | hVar.f5174a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5141b.add(bVar);
                    if (bVar.getPathName() != null) {
                        c0072g.f5173p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f5174a = bVar.f5156d | hVar.f5174a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5141b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        c0072g.f5173p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f5174a = dVar2.f5150k | hVar.f5174a;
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
        h hVar = this.f5119c;
        C0072g c0072g = hVar.f5175b;
        hVar.f5177d = f(k.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListC = k.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListC != null) {
            hVar.f5176c = colorStateListC;
        }
        hVar.f5178e = k.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f5178e);
        c0072g.f5168k = k.f(typedArray, xmlPullParser, "viewportWidth", 7, c0072g.f5168k);
        float f10 = k.f(typedArray, xmlPullParser, "viewportHeight", 8, c0072g.f5169l);
        c0072g.f5169l = f10;
        if (c0072g.f5168k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f10 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c0072g.f5166i = typedArray.getDimension(3, c0072g.f5166i);
        float dimension = typedArray.getDimension(2, c0072g.f5167j);
        c0072g.f5167j = dimension;
        if (c0072g.f5166i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        c0072g.setAlpha(k.f(typedArray, xmlPullParser, "alpha", 4, c0072g.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            c0072g.f5171n = string;
            c0072g.f5173p.put(string, c0072g);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    Object c(String str) {
        return this.f5119c.f5175b.f5173p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f5117a;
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
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f5127n);
        if (this.f5127n.width() <= 0 || this.f5127n.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f5121h;
        if (colorFilter == null) {
            colorFilter = this.f5120e;
        }
        canvas.getMatrix(this.f5126m);
        this.f5126m.getValues(this.f5125l);
        float fAbs = Math.abs(this.f5125l[0]);
        float fAbs2 = Math.abs(this.f5125l[4]);
        float fAbs3 = Math.abs(this.f5125l[1]);
        float fAbs4 = Math.abs(this.f5125l[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f5127n.width() * fAbs);
        int iHeight = (int) (this.f5127n.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f5127n;
        canvas.translate(rect.left, rect.top);
        if (e()) {
            canvas.translate(this.f5127n.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f5127n.offsetTo(0, 0);
        this.f5119c.c(iMin, iMin2);
        if (!this.f5123j) {
            this.f5119c.j(iMin, iMin2);
        } else if (!this.f5119c.b()) {
            this.f5119c.j(iMin, iMin2);
            this.f5119c.i();
        }
        this.f5119c.d(canvas, colorFilter, this.f5127n);
        canvas.restoreToCount(iSave);
    }

    void g(boolean z10) {
        this.f5123j = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f5117a;
        return drawable != null ? h0.a.d(drawable) : this.f5119c.f5175b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f5117a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f5119c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f5117a;
        return drawable != null ? h0.a.e(drawable) : this.f5121h;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f5117a != null) {
            return new i(this.f5117a.getConstantState());
        }
        this.f5119c.f5174a = getChangingConfigurations();
        return this.f5119c;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f5117a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f5119c.f5175b.f5167j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f5117a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f5119c.f5175b.f5166i;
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
        Drawable drawable = this.f5117a;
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
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f5117a;
        return drawable != null ? h0.a.h(drawable) : this.f5119c.f5178e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f5119c;
        if (hVar == null) {
            return false;
        }
        if (hVar.g()) {
            return true;
        }
        ColorStateList colorStateList = this.f5119c.f5176c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f5122i && super.mutate() == this) {
            this.f5119c = new h(this.f5119c);
            this.f5122i = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f5119c;
        ColorStateList colorStateList = hVar.f5176c;
        if (colorStateList == null || (mode = hVar.f5177d) == null) {
            z10 = false;
        } else {
            this.f5120e = i(this.f5120e, colorStateList, mode);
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
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f5119c.f5175b.getRootAlpha() != i10) {
            this.f5119c.f5175b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            h0.a.j(drawable, z10);
        } else {
            this.f5119c.f5178e = z10;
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
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            h0.a.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            h0.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f5119c;
        if (hVar.f5176c != colorStateList) {
            hVar.f5176c = colorStateList;
            this.f5120e = i(this.f5120e, colorStateList, hVar.f5177d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            h0.a.p(drawable, mode);
            return;
        }
        h hVar = this.f5119c;
        if (hVar.f5177d != mode) {
            hVar.f5177d = mode;
            this.f5120e = i(this.f5120e, hVar.f5176c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f5117a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f5186a;

        public i(Drawable.ConstantState constantState) {
            this.f5186a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f5186a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5186a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g();
            gVar.f5117a = (VectorDrawable) this.f5186a.newDrawable();
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            g gVar = new g();
            gVar.f5117a = (VectorDrawable) this.f5186a.newDrawable(resources);
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            g gVar = new g();
            gVar.f5117a = (VectorDrawable) this.f5186a.newDrawable(resources, theme);
            return gVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f5121h = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static abstract class f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected g0.d.b[] f5153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f5154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5156d;

        public f() {
            super();
            this.f5153a = null;
            this.f5155c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            g0.d.b[] bVarArr = this.f5153a;
            if (bVarArr != null) {
                g0.d.b.h(bVarArr, path);
            }
        }

        public g0.d.b[] getPathData() {
            return this.f5153a;
        }

        public String getPathName() {
            return this.f5154b;
        }

        public void setPathData(g0.d.b[] bVarArr) {
            if (g0.d.b(this.f5153a, bVarArr)) {
                g0.d.k(this.f5153a, bVarArr);
            } else {
                this.f5153a = g0.d.f(bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f5153a = null;
            this.f5155c = 0;
            this.f5154b = fVar.f5154b;
            this.f5156d = fVar.f5156d;
            this.f5153a = g0.d.f(fVar.f5153a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f5117a;
        if (drawable != null) {
            h0.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f5119c;
        hVar.f5175b = new C0072g();
        TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5088a);
        h(typedArrayI, xmlPullParser, theme);
        typedArrayI.recycle();
        hVar.f5174a = getChangingConfigurations();
        hVar.f5184k = true;
        d(resources, xmlPullParser, attributeSet, theme);
        this.f5120e = i(this.f5120e, hVar.f5176c, hVar.f5177d);
    }

    g(h hVar) {
        this.f5123j = true;
        this.f5125l = new float[9];
        this.f5126m = new Matrix();
        this.f5127n = new Rect();
        this.f5119c = hVar;
        this.f5120e = i(this.f5120e, hVar.f5176c, hVar.f5177d);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f5128e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        f0.d f5129f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f5130g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        f0.d f5131h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f5132i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f5133j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f5134k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f5135l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f5136m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Paint.Cap f5137n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Paint.Join f5138o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f5139p;

        c() {
            this.f5130g = 0.0f;
            this.f5132i = 1.0f;
            this.f5133j = 1.0f;
            this.f5134k = 0.0f;
            this.f5135l = 1.0f;
            this.f5136m = 0.0f;
            this.f5137n = Paint.Cap.BUTT;
            this.f5138o = Paint.Join.MITER;
            this.f5139p = 4.0f;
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
            this.f5128e = null;
            if (k.h(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f5154b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f5153a = g0.d.d(string2);
                }
                this.f5131h = k.e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f5133j = k.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f5133j);
                this.f5137n = e(k.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f5137n);
                this.f5138o = f(k.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f5138o);
                this.f5139p = k.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f5139p);
                this.f5129f = k.e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f5132i = k.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f5132i);
                this.f5130g = k.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f5130g);
                this.f5135l = k.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f5135l);
                this.f5136m = k.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f5136m);
                this.f5134k = k.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f5134k);
                this.f5155c = k.g(typedArray, xmlPullParser, "fillType", 13, this.f5155c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean a() {
            return this.f5131h.i() || this.f5129f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean b(int[] iArr) {
            return this.f5129f.j(iArr) | this.f5131h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5090c);
            h(typedArrayI, xmlPullParser, theme);
            typedArrayI.recycle();
        }

        float getFillAlpha() {
            return this.f5133j;
        }

        int getFillColor() {
            return this.f5131h.e();
        }

        float getStrokeAlpha() {
            return this.f5132i;
        }

        int getStrokeColor() {
            return this.f5129f.e();
        }

        float getStrokeWidth() {
            return this.f5130g;
        }

        float getTrimPathEnd() {
            return this.f5135l;
        }

        float getTrimPathOffset() {
            return this.f5136m;
        }

        float getTrimPathStart() {
            return this.f5134k;
        }

        void setFillAlpha(float f10) {
            this.f5133j = f10;
        }

        void setFillColor(int i10) {
            this.f5131h.k(i10);
        }

        void setStrokeAlpha(float f10) {
            this.f5132i = f10;
        }

        void setStrokeColor(int i10) {
            this.f5129f.k(i10);
        }

        void setStrokeWidth(float f10) {
            this.f5130g = f10;
        }

        void setTrimPathEnd(float f10) {
            this.f5135l = f10;
        }

        void setTrimPathOffset(float f10) {
            this.f5136m = f10;
        }

        void setTrimPathStart(float f10) {
            this.f5134k = f10;
        }

        c(c cVar) {
            super(cVar);
            this.f5130g = 0.0f;
            this.f5132i = 1.0f;
            this.f5133j = 1.0f;
            this.f5134k = 0.0f;
            this.f5135l = 1.0f;
            this.f5136m = 0.0f;
            this.f5137n = Paint.Cap.BUTT;
            this.f5138o = Paint.Join.MITER;
            this.f5139p = 4.0f;
            this.f5128e = cVar.f5128e;
            this.f5129f = cVar.f5129f;
            this.f5130g = cVar.f5130g;
            this.f5132i = cVar.f5132i;
            this.f5131h = cVar.f5131h;
            this.f5155c = cVar.f5155c;
            this.f5133j = cVar.f5133j;
            this.f5134k = cVar.f5134k;
            this.f5135l = cVar.f5135l;
            this.f5136m = cVar.f5136m;
            this.f5137n = cVar.f5137n;
            this.f5138o = cVar.f5138o;
            this.f5139p = cVar.f5139p;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class C0072g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final Matrix f5157q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Path f5158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Path f5159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Matrix f5160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f5161d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f5162e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PathMeasure f5163f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5164g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final d f5165h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f5166i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f5167j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f5168k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f5169l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f5170m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f5171n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f5172o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final androidx.collection.a f5173p;

        public C0072g() {
            this.f5160c = new Matrix();
            this.f5166i = 0.0f;
            this.f5167j = 0.0f;
            this.f5168k = 0.0f;
            this.f5169l = 0.0f;
            this.f5170m = Constants.MAX_HOST_LENGTH;
            this.f5171n = null;
            this.f5172o = null;
            this.f5173p = new androidx.collection.a();
            this.f5165h = new d();
            this.f5158a = new Path();
            this.f5159b = new Path();
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f5140a.set(matrix);
            dVar2.f5140a.preConcat(dVar2.f5149j);
            canvas.save();
            int i12 = 0;
            while (i12 < dVar2.f5141b.size()) {
                e eVar = (e) dVar2.f5141b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar2.f5140a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar2, (f) eVar, canvas, i10, i11, colorFilter);
                }
                i12++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f5168k;
            float f11 = i11 / this.f5169l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f5140a;
            this.f5160c.set(matrix);
            this.f5160c.postScale(f10, f11);
            float fE = e(matrix);
            if (fE == 0.0f) {
                return;
            }
            fVar.d(this.f5158a);
            Path path = this.f5158a;
            this.f5159b.reset();
            if (fVar.c()) {
                this.f5159b.setFillType(fVar.f5155c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f5159b.addPath(path, this.f5160c);
                canvas.clipPath(this.f5159b);
                return;
            }
            c cVar = (c) fVar;
            float f12 = cVar.f5134k;
            if (f12 != 0.0f || cVar.f5135l != 1.0f) {
                float f13 = cVar.f5136m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f5135l + f13) % 1.0f;
                if (this.f5163f == null) {
                    this.f5163f = new PathMeasure();
                }
                this.f5163f.setPath(this.f5158a, false);
                float length = this.f5163f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f5163f.getSegment(f16, length, path, true);
                    this.f5163f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f5163f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f5159b.addPath(path, this.f5160c);
            if (cVar.f5131h.l()) {
                f0.d dVar2 = cVar.f5131h;
                if (this.f5162e == null) {
                    Paint paint = new Paint(1);
                    this.f5162e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f5162e;
                if (dVar2.h()) {
                    Shader shaderF = dVar2.f();
                    shaderF.setLocalMatrix(this.f5160c);
                    paint2.setShader(shaderF);
                    paint2.setAlpha(Math.round(cVar.f5133j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(Constants.MAX_HOST_LENGTH);
                    paint2.setColor(g.a(dVar2.e(), cVar.f5133j));
                }
                paint2.setColorFilter(colorFilter);
                this.f5159b.setFillType(cVar.f5155c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f5159b, paint2);
            }
            if (cVar.f5129f.l()) {
                f0.d dVar3 = cVar.f5129f;
                if (this.f5161d == null) {
                    Paint paint3 = new Paint(1);
                    this.f5161d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f5161d;
                Paint.Join join = cVar.f5138o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f5137n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f5139p);
                if (dVar3.h()) {
                    Shader shaderF2 = dVar3.f();
                    shaderF2.setLocalMatrix(this.f5160c);
                    paint4.setShader(shaderF2);
                    paint4.setAlpha(Math.round(cVar.f5132i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(Constants.MAX_HOST_LENGTH);
                    paint4.setColor(g.a(dVar3.e(), cVar.f5132i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f5130g * fMin * fE);
                canvas.drawPath(this.f5159b, paint4);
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
            c(this.f5165h, f5157q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f5172o == null) {
                this.f5172o = Boolean.valueOf(this.f5165h.a());
            }
            return this.f5172o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f5165h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f5170m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f5170m = i10;
        }

        public C0072g(C0072g c0072g) {
            this.f5160c = new Matrix();
            this.f5166i = 0.0f;
            this.f5167j = 0.0f;
            this.f5168k = 0.0f;
            this.f5169l = 0.0f;
            this.f5170m = Constants.MAX_HOST_LENGTH;
            this.f5171n = null;
            this.f5172o = null;
            androidx.collection.a aVar = new androidx.collection.a();
            this.f5173p = aVar;
            this.f5165h = new d(c0072g.f5165h, aVar);
            this.f5158a = new Path(c0072g.f5158a);
            this.f5159b = new Path(c0072g.f5159b);
            this.f5166i = c0072g.f5166i;
            this.f5167j = c0072g.f5167j;
            this.f5168k = c0072g.f5168k;
            this.f5169l = c0072g.f5169l;
            this.f5164g = c0072g.f5164g;
            this.f5170m = c0072g.f5170m;
            this.f5171n = c0072g.f5171n;
            String str = c0072g.f5171n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f5172o = c0072g.f5172o;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f5140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList f5141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f5142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f5143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f5144e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f5145f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f5146g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f5147h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f5148i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final Matrix f5149j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f5150k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int[] f5151l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f5152m;

        public d(d dVar, androidx.collection.a aVar) {
            f bVar;
            super();
            this.f5140a = new Matrix();
            this.f5141b = new ArrayList();
            this.f5142c = 0.0f;
            this.f5143d = 0.0f;
            this.f5144e = 0.0f;
            this.f5145f = 1.0f;
            this.f5146g = 1.0f;
            this.f5147h = 0.0f;
            this.f5148i = 0.0f;
            Matrix matrix = new Matrix();
            this.f5149j = matrix;
            this.f5152m = null;
            this.f5142c = dVar.f5142c;
            this.f5143d = dVar.f5143d;
            this.f5144e = dVar.f5144e;
            this.f5145f = dVar.f5145f;
            this.f5146g = dVar.f5146g;
            this.f5147h = dVar.f5147h;
            this.f5148i = dVar.f5148i;
            this.f5151l = dVar.f5151l;
            String str = dVar.f5152m;
            this.f5152m = str;
            this.f5150k = dVar.f5150k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f5149j);
            ArrayList arrayList = dVar.f5141b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj = arrayList.get(i10);
                if (obj instanceof d) {
                    this.f5141b.add(new d((d) obj, aVar));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f5141b.add(bVar);
                    Object obj2 = bVar.f5154b;
                    if (obj2 != null) {
                        aVar.put(obj2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f5149j.reset();
            this.f5149j.postTranslate(-this.f5143d, -this.f5144e);
            this.f5149j.postScale(this.f5145f, this.f5146g);
            this.f5149j.postRotate(this.f5142c, 0.0f, 0.0f);
            this.f5149j.postTranslate(this.f5147h + this.f5143d, this.f5148i + this.f5144e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f5151l = null;
            this.f5142c = k.f(typedArray, xmlPullParser, "rotation", 5, this.f5142c);
            this.f5143d = typedArray.getFloat(1, this.f5143d);
            this.f5144e = typedArray.getFloat(2, this.f5144e);
            this.f5145f = k.f(typedArray, xmlPullParser, "scaleX", 3, this.f5145f);
            this.f5146g = k.f(typedArray, xmlPullParser, "scaleY", 4, this.f5146g);
            this.f5147h = k.f(typedArray, xmlPullParser, "translateX", 6, this.f5147h);
            this.f5148i = k.f(typedArray, xmlPullParser, "translateY", 7, this.f5148i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5152m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean a() {
            for (int i10 = 0; i10 < this.f5141b.size(); i10++) {
                if (((e) this.f5141b.get(i10)).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i10 = 0; i10 < this.f5141b.size(); i10++) {
                zB |= ((e) this.f5141b.get(i10)).b(iArr);
            }
            return zB;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f5089b);
            e(typedArrayI, xmlPullParser);
            typedArrayI.recycle();
        }

        public String getGroupName() {
            return this.f5152m;
        }

        public Matrix getLocalMatrix() {
            return this.f5149j;
        }

        public float getPivotX() {
            return this.f5143d;
        }

        public float getPivotY() {
            return this.f5144e;
        }

        public float getRotation() {
            return this.f5142c;
        }

        public float getScaleX() {
            return this.f5145f;
        }

        public float getScaleY() {
            return this.f5146g;
        }

        public float getTranslateX() {
            return this.f5147h;
        }

        public float getTranslateY() {
            return this.f5148i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f5143d) {
                this.f5143d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f5144e) {
                this.f5144e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f5142c) {
                this.f5142c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f5145f) {
                this.f5145f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f5146g) {
                this.f5146g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f5147h) {
                this.f5147h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f5148i) {
                this.f5148i = f10;
                d();
            }
        }

        public d() {
            super();
            this.f5140a = new Matrix();
            this.f5141b = new ArrayList();
            this.f5142c = 0.0f;
            this.f5143d = 0.0f;
            this.f5144e = 0.0f;
            this.f5145f = 1.0f;
            this.f5146g = 1.0f;
            this.f5147h = 0.0f;
            this.f5148i = 0.0f;
            this.f5149j = new Matrix();
            this.f5152m = null;
        }
    }
}
