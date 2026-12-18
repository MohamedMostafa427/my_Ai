package t5;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeInterpolator f17509a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final View f17510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f17511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f17512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f17513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.activity.b f17514f;

    public a(View view) {
        this.f17510b = view;
        Context context = view.getContext();
        this.f17511c = k.f(context, k5.c.V, 300);
        this.f17512d = k.f(context, k5.c.Z, 150);
        this.f17513e = k.f(context, k5.c.Y, 100);
    }

    public float a(float f10) {
        return this.f17509a.getInterpolation(f10);
    }

    protected androidx.activity.b b() {
        androidx.activity.b bVar = this.f17514f;
        this.f17514f = null;
        return bVar;
    }

    public androidx.activity.b c() {
        androidx.activity.b bVar = this.f17514f;
        this.f17514f = null;
        return bVar;
    }

    protected void d(androidx.activity.b bVar) {
        this.f17514f = bVar;
    }

    protected androidx.activity.b e(androidx.activity.b bVar) {
        androidx.activity.b bVar2 = this.f17514f;
        this.f17514f = bVar;
        return bVar2;
    }
}
