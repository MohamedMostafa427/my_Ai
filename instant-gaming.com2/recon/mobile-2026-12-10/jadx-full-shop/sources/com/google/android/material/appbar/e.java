package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class e extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f9186a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9187c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9188e;

    public e() {
        this.f9187c = 0;
        this.f9188e = 0;
    }

    public int E() {
        f fVar = this.f9186a;
        if (fVar != null) {
            return fVar.c();
        }
        return 0;
    }

    protected void F(CoordinatorLayout coordinatorLayout, View view, int i10) {
        coordinatorLayout.onLayoutChild(view, i10);
    }

    public boolean G(int i10) {
        f fVar = this.f9186a;
        if (fVar != null) {
            return fVar.f(i10);
        }
        this.f9187c = i10;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        F(coordinatorLayout, view, i10);
        if (this.f9186a == null) {
            this.f9186a = new f(view);
        }
        this.f9186a.d();
        this.f9186a.a();
        int i11 = this.f9187c;
        if (i11 != 0) {
            this.f9186a.f(i11);
            this.f9187c = 0;
        }
        int i12 = this.f9188e;
        if (i12 == 0) {
            return true;
        }
        this.f9186a.e(i12);
        this.f9188e = 0;
        return true;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9187c = 0;
        this.f9188e = 0;
    }
}
