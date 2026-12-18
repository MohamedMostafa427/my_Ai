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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f15396m = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f15397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f15398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f15399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f15400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f15401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f15403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f15404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f15405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f15406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f15407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15408l;

    public b(Context context) {
        Paint paint = new Paint();
        this.f15397a = paint;
        this.f15403g = new Path();
        this.f15405i = false;
        this.f15408l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, j.f13966b1, j.a.C, i.f13949a);
        c(typedArrayObtainStyledAttributes.getColor(j.f13990f1, 0));
        b(typedArrayObtainStyledAttributes.getDimension(j.f14013j1, 0.0f));
        e(typedArrayObtainStyledAttributes.getBoolean(j.f14008i1, true));
        d(Math.round(typedArrayObtainStyledAttributes.getDimension(j.f14002h1, 0.0f)));
        this.f15404h = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f13996g1, 0);
        this.f15399c = Math.round(typedArrayObtainStyledAttributes.getDimension(j.f13984e1, 0.0f));
        this.f15398b = Math.round(typedArrayObtainStyledAttributes.getDimension(j.f13972c1, 0.0f));
        this.f15400d = typedArrayObtainStyledAttributes.getDimension(j.f13978d1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    private static float a(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public void b(float f10) {
        if (this.f15397a.getStrokeWidth() != f10) {
            this.f15397a.setStrokeWidth(f10);
            this.f15407k = (float) (((double) (f10 / 2.0f)) * Math.cos(f15396m));
            invalidateSelf();
        }
    }

    public void c(int i10) {
        if (i10 != this.f15397a.getColor()) {
            this.f15397a.setColor(i10);
            invalidateSelf();
        }
    }

    public void d(float f10) {
        if (f10 != this.f15401e) {
            this.f15401e = f10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i10 = this.f15408l;
        boolean z10 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? h0.a.f(this) == 0 : h0.a.f(this) == 1))) {
            z10 = true;
        }
        float f10 = this.f15398b;
        float fA = a(this.f15399c, (float) Math.sqrt(f10 * f10 * 2.0f), this.f15406j);
        float fA2 = a(this.f15399c, this.f15400d, this.f15406j);
        float fRound = Math.round(a(0.0f, this.f15407k, this.f15406j));
        float fA3 = a(0.0f, f15396m, this.f15406j);
        float fA4 = a(z10 ? 0.0f : -180.0f, z10 ? 180.0f : 0.0f, this.f15406j);
        double d10 = fA;
        double d11 = fA3;
        boolean z11 = z10;
        float fRound2 = Math.round(Math.cos(d11) * d10);
        float fRound3 = Math.round(d10 * Math.sin(d11));
        this.f15403g.rewind();
        float fA5 = a(this.f15401e + this.f15397a.getStrokeWidth(), -this.f15407k, this.f15406j);
        float f11 = (-fA2) / 2.0f;
        this.f15403g.moveTo(f11 + fRound, 0.0f);
        this.f15403g.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        this.f15403g.moveTo(f11, fA5);
        this.f15403g.rLineTo(fRound2, fRound3);
        this.f15403g.moveTo(f11, -fA5);
        this.f15403g.rLineTo(fRound2, -fRound3);
        this.f15403g.close();
        canvas.save();
        float strokeWidth = this.f15397a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f12 = this.f15401e;
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (f12 * 2.0f))) / 4) * 2) + (strokeWidth * 1.5f) + f12);
        if (this.f15402f) {
            canvas.rotate(fA4 * (this.f15405i ^ z11 ? -1 : 1));
        } else if (z11) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f15403g, this.f15397a);
        canvas.restore();
    }

    public void e(boolean z10) {
        if (this.f15402f != z10) {
            this.f15402f = z10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f15404h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f15404h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f15397a.getAlpha()) {
            this.f15397a.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f15397a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f10) {
        if (this.f15406j != f10) {
            this.f15406j = f10;
            invalidateSelf();
        }
    }
}
