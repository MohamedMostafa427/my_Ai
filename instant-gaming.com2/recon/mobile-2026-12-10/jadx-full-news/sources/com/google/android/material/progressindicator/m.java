package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private k f10185v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private l f10186w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f10187x;

    m(Context context, b bVar, k kVar, l lVar) {
        super(context, bVar);
        B(kVar);
        A(lVar);
    }

    static m v(Context context, f fVar, c cVar) {
        m mVar = new m(context, fVar, cVar, fVar.f10134o == 1 ? new e(context, fVar) : new d(fVar));
        mVar.C(androidx.vectordrawable.graphics.drawable.g.b(context.getResources(), k5.f.f14476c, null));
        return mVar;
    }

    static m w(Context context, q qVar, n nVar) {
        return new m(context, qVar, nVar, qVar.f10219o == 0 ? new o(qVar) : new p(context, qVar));
    }

    private boolean z() {
        a aVar = this.f10150e;
        return aVar != null && aVar.a(this.f10148a.getContentResolver()) == 0.0f;
    }

    void A(l lVar) {
        this.f10186w = lVar;
        lVar.e(this);
    }

    void B(k kVar) {
        this.f10185v = kVar;
    }

    public void C(Drawable drawable) {
        this.f10187x = drawable;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0109  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int i10;
        Drawable drawable;
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.f10163t)) {
            int i11 = 0;
            if (z() && (drawable = this.f10187x) != null) {
                drawable.setBounds(getBounds());
                this.f10187x.setTint(this.f10149c.f10082e[0]);
                this.f10187x.draw(canvas);
                return;
            }
            canvas.save();
            this.f10185v.h(canvas, getBounds(), h(), m(), l());
            int i12 = this.f10149c.f10086i;
            int alpha = getAlpha();
            b bVar = this.f10149c;
            boolean z10 = (bVar instanceof q) || ((bVar instanceof f) && ((f) bVar).f10138s);
            boolean z11 = z10 && i12 == 0 && !bVar.b(false);
            if (!z11) {
                if (z10) {
                    k.a aVar = (k.a) this.f10186w.f10184b.get(0);
                    List list = this.f10186w.f10184b;
                    k.a aVar2 = (k.a) list.get(list.size() - 1);
                    k kVar = this.f10185v;
                    if (kVar instanceof n) {
                        i10 = i12;
                        kVar.d(canvas, this.f10161r, 0.0f, aVar.f10171a, this.f10149c.f10083f, alpha, i10);
                        canvas2 = canvas;
                        this.f10185v.d(canvas2, this.f10161r, aVar2.f10172b, 1.0f, this.f10149c.f10083f, alpha, i10);
                    } else {
                        canvas2 = canvas;
                        i10 = i12;
                        canvas.save();
                        canvas.rotate(aVar2.f10177g);
                        this.f10185v.d(canvas2, this.f10161r, aVar2.f10172b, aVar.f10171a + 1.0f, this.f10149c.f10083f, alpha, i10);
                        canvas.restore();
                    }
                } else {
                    canvas2 = canvas;
                }
                while (i11 < this.f10186w.f10184b.size()) {
                    k.a aVar3 = (k.a) this.f10186w.f10184b.get(i11);
                    aVar3.f10176f = i();
                    this.f10185v.c(canvas, this.f10161r, aVar3, getAlpha());
                    if (i11 <= 0 && !z11 && z10) {
                        this.f10185v.d(canvas2, this.f10161r, ((k.a) this.f10186w.f10184b.get(i11 - 1)).f10172b, aVar3.f10171a, this.f10149c.f10083f, alpha, i10);
                    }
                    i11++;
                    canvas2 = canvas;
                }
                canvas.restore();
            }
            canvas2 = canvas;
            this.f10185v.d(canvas2, this.f10161r, 0.0f, 1.0f, this.f10149c.f10083f, alpha, 0);
            i10 = i12;
            while (i11 < this.f10186w.f10184b.size()) {
                k.a aVar4 = (k.a) this.f10186w.f10184b.get(i11);
                aVar4.f10176f = i();
                this.f10185v.c(canvas, this.f10161r, aVar4, getAlpha());
                if (i11 <= 0) {
                }
                i11++;
                canvas2 = canvas;
            }
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f10185v.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f10185v.f();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean l() {
        return super.l();
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ void o(androidx.vectordrawable.graphics.drawable.b bVar) {
        super.o(bVar);
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean s(boolean z10, boolean z11, boolean z12) {
        return super.s(z10, z11, z12);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i10) {
        super.setAlpha(i10);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // com.google.android.material.progressindicator.j
    boolean t(boolean z10, boolean z11, boolean z12) {
        Drawable drawable;
        boolean zT = super.t(z10, z11, z12);
        if (z() && (drawable = this.f10187x) != null) {
            return drawable.setVisible(z10, z11);
        }
        if (!isRunning()) {
            this.f10186w.a();
        }
        if (!z10 || !z12) {
            return zT;
        }
        this.f10186w.g();
        return zT;
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean u(androidx.vectordrawable.graphics.drawable.b bVar) {
        return super.u(bVar);
    }

    l x() {
        return this.f10186w;
    }

    k y() {
        return this.f10185v;
    }
}
