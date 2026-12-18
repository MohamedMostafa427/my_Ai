package com.google.android.material.bottomsheet;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import q0.k1;
import q0.x1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class d extends k1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f9382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f9385f;

    public d(View view) {
        super(0);
        this.f9385f = new int[2];
        this.f9382c = view;
    }

    @Override // q0.k1.b
    public void b(k1 k1Var) {
        this.f9382c.setTranslationY(0.0f);
    }

    @Override // q0.k1.b
    public void c(k1 k1Var) {
        this.f9382c.getLocationOnScreen(this.f9385f);
        this.f9383d = this.f9385f[1];
    }

    @Override // q0.k1.b
    public x1 d(x1 x1Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k1 k1Var = (k1) it.next();
            if ((k1Var.c() & x1.l.b()) != 0) {
                this.f9382c.setTranslationY(l5.a.c(this.f9384e, 0, k1Var.b()));
                break;
            }
        }
        return x1Var;
    }

    @Override // q0.k1.b
    public k1.a e(k1 k1Var, k1.a aVar) {
        this.f9382c.getLocationOnScreen(this.f9385f);
        int i10 = this.f9383d - this.f9385f[1];
        this.f9384e = i10;
        this.f9382c.setTranslationY(i10);
        return aVar;
    }
}
