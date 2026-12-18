package l;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import j.i;
import j.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f15412m = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f15413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f15414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f15415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f15416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f15417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f15419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f15420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f15421i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f15422j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f15423k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15424l;

    public b(Context context) {
        Paint paint = new Paint();
        this.f15413a = paint;
        this.f15419g = new Path();
        this.f15421i = false;
        this.f15424l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, j.f13983b1, j.a.C, i.f13966a);
        c(typedArrayObtainStyledAttributes.getColor(j.f14007f1, 0));
        b(typedArrayObtainStyledAttributes.getDimension(j.f14030j1, 0.0f));
        e(typedArrayObtainStyledAttributes.getBoolean(j.f14025i1, true));
        d(Math.round(typedArrayObtainStyledAttributes.getDimension(j.f14019h1, 0.0f)));
        this.f15420h = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f14013g1, 0);
        this.f15415c = Math.round(typedArrayObtainStyledAttributes.getDimension(j.f14001e1, 0.0f));
        this.f15414b = Math.round(typedArrayObtainStyledAttributes.getDimension(j.f13989c1, 0.0f));
        this.f15416d = typedArrayObtainStyledAttributes.getDimension(j.f13995d1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    private static float a(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public void b(float f10) {
        if (this.f15413a.getStrokeWidth() != f10) {
            this.f15413a.setStrokeWidth(f10);
            this.f15423k = (float) (((double) (f10 / 2.0f)) * Math.cos(f15412m));
            invalidateSelf();
        }
    }

    public void c(int i10) {
        if (i10 != this.f15413a.getColor()) {
            this.f15413a.setColor(i10);
            invalidateSelf();
        }
    }

    public void d(float f10) {
        if (f10 != this.f15417e) {
            this.f15417e = f10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i10 = this.f15424l;
        boolean z10 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? h0.a.f(this) == 0 : h0.a.f(this) == 1))) {
            z10 = true;
        }
        float f10 = this.f15414b;
        float fA = a(this.f15415c, (float) Math.sqrt(f10 * f10 * 2.0f), this.f15422j);
        float fA2 = a(this.f15415c, this.f15416d, this.f15422j);
        float fRound = Math.round(a(0.0f, this.f15423k, this.f15422j));
        float fA3 = a(0.0f, f15412m, this.f15422j);
        float fA4 = a(z10 ? 0.0f : -180.0f, z10 ? 180.0f : 0.0f, this.f15422j);
        double d10 = fA;
        double d11 = fA3;
        boolean z11 = z10;
        float fRound2 = Math.round(Math.cos(d11) * d10);
        float fRound3 = Math.round(d10 * Math.sin(d11));
        this.f15419g.rewind();
        float fA5 = a(this.f15417e + this.f15413a.getStrokeWidth(), -this.f15423k, this.f15422j);
        float f11 = (-fA2) / 2.0f;
        this.f15419g.moveTo(f11 + fRound, 0.0f);
        this.f15419g.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        this.f15419g.moveTo(f11, fA5);
        this.f15419g.rLineTo(fRound2, fRound3);
        this.f15419g.moveTo(f11, -fA5);
        this.f15419g.rLineTo(fRound2, -fRound3);
        this.f15419g.close();
        canvas.save();
        float strokeWidth = this.f15413a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f12 = this.f15417e;
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (f12 * 2.0f))) / 4) * 2) + (strokeWidth * 1.5f) + f12);
        if (this.f15418f) {
            canvas.rotate(fA4 * (this.f15421i ^ z11 ? -1 : 1));
        } else if (z11) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f15419g, this.f15413a);
        canvas.restore();
    }

    public void e(boolean z10) {
        if (this.f15418f != z10) {
            this.f15418f = z10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f15420h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f15420h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f15413a.getAlpha()) {
            this.f15413a.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f15413a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f10) {
        if (this.f15422j != f10) {
            this.f15422j = f10;
            invalidateSelf();
        }
    }
}
