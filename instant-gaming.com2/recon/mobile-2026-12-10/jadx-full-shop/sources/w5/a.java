package w5;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f17933i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f17934j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f17935k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f17936l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f17937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f17938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f17939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f17943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f17944h;

    public a() {
        this(-16777216);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i10, float f10, float f11) {
        float f12;
        boolean z10 = f11 < 0.0f;
        Path path = this.f17943g;
        if (z10) {
            int[] iArr = f17935k;
            iArr[0] = 0;
            iArr[1] = this.f17942f;
            iArr[2] = this.f17941e;
            iArr[3] = this.f17940d;
            f12 = f10;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f12 = f10;
            path.arcTo(rectF, f12, f11);
            path.close();
            float f13 = -i10;
            rectF.inset(f13, f13);
            int[] iArr2 = f17935k;
            iArr2[0] = 0;
            iArr2[1] = this.f17940d;
            iArr2[2] = this.f17941e;
            iArr2[3] = this.f17942f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f14 = 1.0f - (i10 / fWidth);
        float[] fArr = f17936l;
        fArr[1] = f14;
        fArr[2] = ((1.0f - f14) / 2.0f) + f14;
        this.f17938b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f17935k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f17944h);
        }
        canvas.drawArc(rectF, f12, f11, true, this.f17938b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = f17933i;
        iArr[0] = this.f17942f;
        iArr[1] = this.f17941e;
        iArr[2] = this.f17940d;
        Paint paint = this.f17939c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f17934j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f17939c);
        canvas.restore();
    }

    public Paint c() {
        return this.f17937a;
    }

    public void d(int i10) {
        this.f17940d = g0.a.k(i10, 68);
        this.f17941e = g0.a.k(i10, 20);
        this.f17942f = g0.a.k(i10, 0);
        this.f17937a.setColor(this.f17940d);
    }

    public a(int i10) {
        this.f17943g = new Path();
        Paint paint = new Paint();
        this.f17944h = paint;
        this.f17937a = new Paint();
        d(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f17938b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f17939c = new Paint(paint2);
    }
}
