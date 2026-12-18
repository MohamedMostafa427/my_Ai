package com.google.android.material.progressindicator;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected m f10197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final List f10198b = new ArrayList();

    protected l(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            this.f10198b.add(new k.a());
        }
    }

    abstract void a();

    protected float b(int i10, int i11, int i12) {
        return j0.a.a((i10 - i11) / i12, 0.0f, 1.0f);
    }

    public abstract void c();

    public abstract void d(androidx.vectordrawable.graphics.drawable.b bVar);

    protected void e(m mVar) {
        this.f10197a = mVar;
    }

    abstract void f();

    abstract void g();

    public abstract void h();
}
