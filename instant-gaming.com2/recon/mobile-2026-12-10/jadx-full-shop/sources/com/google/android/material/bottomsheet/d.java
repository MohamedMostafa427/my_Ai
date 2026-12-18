package com.google.android.material.bottomsheet;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import q0.k1;
import q0.x1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class d extends k1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f9396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f9399f;

    public d(View view) {
        super(0);
        this.f9399f = new int[2];
        this.f9396c = view;
    }

    @Override // q0.k1.b
    public void b(k1 k1Var) {
        this.f9396c.setTranslationY(0.0f);
    }

    @Override // q0.k1.b
    public void c(k1 k1Var) {
        this.f9396c.getLocationOnScreen(this.f9399f);
        this.f9397d = this.f9399f[1];
    }

    @Override // q0.k1.b
    public x1 d(x1 x1Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k1 k1Var = (k1) it.next();
            if ((k1Var.c() & x1.l.b()) != 0) {
                this.f9396c.setTranslationY(l5.a.c(this.f9398e, 0, k1Var.b()));
                break;
            }
        }
        return x1Var;
    }

    @Override // q0.k1.b
    public k1.a e(k1 k1Var, k1.a aVar) {
        this.f9396c.getLocationOnScreen(this.f9399f);
        int i10 = this.f9397d - this.f9399f[1];
        this.f9398e = i10;
        this.f9396c.setTranslationY(i10);
        return aVar;
    }
}
