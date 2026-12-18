package com.google.android.material.appbar;

import android.view.View;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f9189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9194f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f9195g = true;

    public f(View view) {
        this.f9189a = view;
    }

    void a() {
        View view = this.f9189a;
        y0.U(view, this.f9192d - (view.getTop() - this.f9190b));
        View view2 = this.f9189a;
        y0.T(view2, this.f9193e - (view2.getLeft() - this.f9191c));
    }

    public int b() {
        return this.f9190b;
    }

    public int c() {
        return this.f9192d;
    }

    void d() {
        this.f9190b = this.f9189a.getTop();
        this.f9191c = this.f9189a.getLeft();
    }

    public boolean e(int i10) {
        if (!this.f9195g || this.f9193e == i10) {
            return false;
        }
        this.f9193e = i10;
        a();
        return true;
    }

    public boolean f(int i10) {
        if (!this.f9194f || this.f9192d == i10) {
            return false;
        }
        this.f9192d = i10;
        a();
        return true;
    }
}
