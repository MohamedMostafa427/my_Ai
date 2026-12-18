package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class e extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f9172a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9173c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9174e;

    public e() {
        this.f9173c = 0;
        this.f9174e = 0;
    }

    public int E() {
        f fVar = this.f9172a;
        if (fVar != null) {
            return fVar.c();
        }
        return 0;
    }

    protected void F(CoordinatorLayout coordinatorLayout, View view, int i10) {
        coordinatorLayout.onLayoutChild(view, i10);
    }

    public boolean G(int i10) {
        f fVar = this.f9172a;
        if (fVar != null) {
            return fVar.f(i10);
        }
        this.f9173c = i10;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        F(coordinatorLayout, view, i10);
        if (this.f9172a == null) {
            this.f9172a = new f(view);
        }
        this.f9172a.d();
        this.f9172a.a();
        int i11 = this.f9173c;
        if (i11 != 0) {
            this.f9172a.f(i11);
            this.f9173c = 0;
        }
        int i12 = this.f9174e;
        if (i12 == 0) {
            return true;
        }
        this.f9172a.e(i12);
        this.f9174e = 0;
        return true;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9173c = 0;
        this.f9174e = 0;
    }
}
