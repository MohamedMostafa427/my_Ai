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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f10037c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f10038e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f10039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f10040i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f10042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f10043l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.material.progressindicator.a f10036a = new com.google.android.material.progressindicator.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Paint f10041j = new Paint();

    b(Context context, d dVar, c cVar, a aVar) {
        this.f10037c = context;
        this.f10038e = dVar;
        this.f10039h = cVar;
        this.f10040i = aVar;
        aVar.j(this);
        setAlpha(Constants.MAX_HOST_LENGTH);
    }

    public static b a(Context context, d dVar) {
        b bVar = new b(context, dVar, new c(dVar), new a(dVar));
        bVar.e(g.b(context.getResources(), f.f14493c, null));
        return bVar;
    }

    private boolean d() {
        com.google.android.material.progressindicator.a aVar = this.f10036a;
        return aVar != null && aVar.a(this.f10037c.getContentResolver()) == 0.0f;
    }

    a b() {
        return this.f10040i;
    }

    c c() {
        return this.f10039h;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable;
        Rect rect = new Rect();
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            if (d() && (drawable = this.f10043l) != null) {
                drawable.setBounds(bounds);
                this.f10043l.setTint(this.f10038e.f10056e[0]);
                this.f10043l.draw(canvas);
            } else {
                canvas.save();
                this.f10039h.a(canvas, bounds);
                this.f10039h.b(canvas, this.f10041j, this.f10038e.f10057f, getAlpha());
                this.f10039h.c(canvas, this.f10041j, this.f10040i.f10034h, getAlpha());
                canvas.restore();
            }
        }
    }

    public void e(Drawable drawable) {
        this.f10043l = drawable;
    }

    public boolean f(boolean z10, boolean z11, boolean z12) {
        boolean visible = super.setVisible(z10, z11);
        this.f10040i.e();
        if (z10 && z12 && !d()) {
            this.f10040i.n();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10042k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f10039h.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f10039h.e();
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
        if (this.f10042k != i10) {
            this.f10042k = i10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10041j.setColorFilter(colorFilter);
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
