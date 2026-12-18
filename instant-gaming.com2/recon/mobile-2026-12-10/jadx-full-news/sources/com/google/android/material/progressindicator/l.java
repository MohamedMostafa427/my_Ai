package com.google.android.material.progressindicator;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected m f10183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final List f10184b = new ArrayList();

    protected l(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            this.f10184b.add(new k.a());
        }
    }

    abstract void a();

    protected float b(int i10, int i11, int i12) {
        return j0.a.a((i10 - i11) / i12, 0.0f, 1.0f);
    }

    public abstract void c();

    public abstract void d(androidx.vectordrawable.graphics.drawable.b bVar);

    protected void e(m mVar) {
        this.f10183a = mVar;
    }

    abstract void f();

    abstract void g();

    public abstract void h();
}
