package t5;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeInterpolator f17494a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final View f17495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f17496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f17497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f17498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.activity.b f17499f;

    public a(View view) {
        this.f17495b = view;
        Context context = view.getContext();
        this.f17496c = k.f(context, k5.c.V, 300);
        this.f17497d = k.f(context, k5.c.Z, 150);
        this.f17498e = k.f(context, k5.c.Y, 100);
    }

    public float a(float f10) {
        return this.f17494a.getInterpolation(f10);
    }

    protected androidx.activity.b b() {
        androidx.activity.b bVar = this.f17499f;
        this.f17499f = null;
        return bVar;
    }

    public androidx.activity.b c() {
        androidx.activity.b bVar = this.f17499f;
        this.f17499f = null;
        return bVar;
    }

    protected void d(androidx.activity.b bVar) {
        this.f17499f = bVar;
    }

    protected androidx.activity.b e(androidx.activity.b bVar) {
        androidx.activity.b bVar2 = this.f17499f;
        this.f17499f = bVar;
        return bVar2;
    }
}
