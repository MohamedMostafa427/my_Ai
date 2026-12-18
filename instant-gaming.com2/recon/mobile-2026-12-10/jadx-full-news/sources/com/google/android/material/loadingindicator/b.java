package com.google.android.material.loadingindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.vectordrawable.graphics.drawable.g;
import com.google.firebase.perf.util.Constants;
import k5.f;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f10023c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f10024e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f10025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f10026i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f10028k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f10029l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.material.progressindicator.a f10022a = new com.google.android.material.progressindicator.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Paint f10027j = new Paint();

    b(Context context, d dVar, c cVar, a aVar) {
        this.f10023c = context;
        this.f10024e = dVar;
        this.f10025h = cVar;
        this.f10026i = aVar;
        aVar.j(this);
        setAlpha(Constants.MAX_HOST_LENGTH);
    }

    public static b a(Context context, d dVar) {
        b bVar = new b(context, dVar, new c(dVar), new a(dVar));
        bVar.e(g.b(context.getResources(), f.f14476c, null));
        return bVar;
    }

    private boolean d() {
        com.google.android.material.progressindicator.a aVar = this.f10022a;
        return aVar != null && aVar.a(this.f10023c.getContentResolver()) == 0.0f;
    }

    a b() {
        return this.f10026i;
    }

    c c() {
        return this.f10025h;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable;
        Rect rect = new Rect();
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            if (d() && (drawable = this.f10029l) != null) {
                drawable.setBounds(bounds);
                this.f10029l.setTint(this.f10024e.f10042e[0]);
                this.f10029l.draw(canvas);
            } else {
                canvas.save();
                this.f10025h.a(canvas, bounds);
                this.f10025h.b(canvas, this.f10027j, this.f10024e.f10043f, getAlpha());
                this.f10025h.c(canvas, this.f10027j, this.f10026i.f10020h, getAlpha());
                canvas.restore();
            }
        }
    }

    public void e(Drawable drawable) {
        this.f10029l = drawable;
    }

    public boolean f(boolean z10, boolean z11, boolean z12) {
        boolean visible = super.setVisible(z10, z11);
        this.f10026i.e();
        if (z10 && z12 && !d()) {
            this.f10026i.n();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10028k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f10025h.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f10025h.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f10028k != i10) {
            this.f10028k = i10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10027j.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        return f(z10, z11, z10);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
