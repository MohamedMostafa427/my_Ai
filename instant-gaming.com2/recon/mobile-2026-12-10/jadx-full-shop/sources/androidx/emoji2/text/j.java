package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j extends ReplacementSpan {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f3424c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f3423a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private short f3425e = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private short f3426h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f3427i = 1.0f;

    j(p pVar) {
        p0.g.h(pVar, "rasterizer cannot be null");
        this.f3424c = pVar;
    }

    public final p a() {
        return this.f3424c;
    }

    final int b() {
        return this.f3425e;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f3423a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f3423a;
        this.f3427i = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f3424c.e();
        this.f3426h = (short) (this.f3424c.e() * this.f3427i);
        short sI = (short) (this.f3424c.i() * this.f3427i);
        this.f3425e = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f3423a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
