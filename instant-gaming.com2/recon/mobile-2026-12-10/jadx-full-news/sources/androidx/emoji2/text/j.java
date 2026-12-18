package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j extends ReplacementSpan {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f3429c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f3428a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private short f3430e = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private short f3431h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f3432i = 1.0f;

    j(p pVar) {
        p0.g.h(pVar, "rasterizer cannot be null");
        this.f3429c = pVar;
    }

    public final p a() {
        return this.f3429c;
    }

    final int b() {
        return this.f3430e;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f3428a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f3428a;
        this.f3432i = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f3429c.e();
        this.f3431h = (short) (this.f3429c.e() * this.f3432i);
        short sI = (short) (this.f3429c.i() * this.f3432i);
        this.f3430e = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f3428a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
