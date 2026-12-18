package com.google.android.material.appbar;

import android.view.View;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f9175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9180f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f9181g = true;

    public f(View view) {
        this.f9175a = view;
    }

    void a() {
        View view = this.f9175a;
        y0.U(view, this.f9178d - (view.getTop() - this.f9176b));
        View view2 = this.f9175a;
        y0.T(view2, this.f9179e - (view2.getLeft() - this.f9177c));
    }

    public int b() {
        return this.f9176b;
    }

    public int c() {
        return this.f9178d;
    }

    void d() {
        this.f9176b = this.f9175a.getTop();
        this.f9177c = this.f9175a.getLeft();
    }

    public boolean e(int i10) {
        if (!this.f9181g || this.f9179e == i10) {
            return false;
        }
        this.f9179e = i10;
        a();
        return true;
    }

    public boolean f(int i10) {
        if (!this.f9180f || this.f9178d == i10) {
            return false;
        }
        this.f9178d = i10;
        a();
        return true;
    }
}
