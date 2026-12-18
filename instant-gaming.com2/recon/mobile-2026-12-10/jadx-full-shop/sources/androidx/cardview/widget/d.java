package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f1334a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f1336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f1337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1338e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f1341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f1342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f1343j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1339f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1340g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f1344k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f1335b = new Paint(5);

    d(ColorStateList colorStateList, float f10) {
        this.f1334a = f10;
        e(colorStateList);
        this.f1336c = new RectF();
        this.f1337d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1341h = colorStateList;
        this.f1335b.setColor(colorStateList.getColorForState(getState(), this.f1341h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f1336c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f1337d.set(rect);
        if (this.f1339f) {
            this.f1337d.inset((int) Math.ceil(e.a(this.f1338e, this.f1334a, this.f1340g)), (int) Math.ceil(e.b(this.f1338e, this.f1334a, this.f1340g)));
            this.f1336c.set(this.f1337d);
        }
    }

    public ColorStateList b() {
        return this.f1341h;
    }

    float c() {
        return this.f1338e;
    }

    public float d() {
        return this.f1334a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f1335b;
        if (this.f1342i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f1342i);
            z10 = true;
        }
        RectF rectF = this.f1336c;
        float f10 = this.f1334a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f10, boolean z10, boolean z11) {
        if (f10 == this.f1338e && this.f1339f == z10 && this.f1340g == z11) {
            return;
        }
        this.f1338e = f10;
        this.f1339f = z10;
        this.f1340g = z11;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f1337d, this.f1334a);
    }

    void h(float f10) {
        if (f10 == this.f1334a) {
            return;
        }
        this.f1334a = f10;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f1343j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f1341h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f1341h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f1335b.getColor();
        if (z10) {
            this.f1335b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f1343j;
        if (colorStateList2 == null || (mode = this.f1344k) == null) {
            return z10;
        }
        this.f1342i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f1335b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1335b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1343j = colorStateList;
        this.f1342i = a(colorStateList, this.f1344k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f1344k = mode;
        this.f1342i = a(this.f1343j, mode);
        invalidateSelf();
    }
}
