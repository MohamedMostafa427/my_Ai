package androidx.work.impl.constraints.controllers;

import kotlin.jvm.internal.k;
import n2.m0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends BaseConstraintController {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5626b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l2.c tracker) {
        super(tracker);
        k.f(tracker, "tracker");
        this.f5626b = 5;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public boolean b(m0 workSpec) {
        k.f(workSpec, "workSpec");
        return workSpec.f15716j.h();
    }

    @Override // androidx.work.impl.constraints.controllers.BaseConstraintController
    protected int d() {
        return this.f5626b;
    }

    @Override // androidx.work.impl.constraints.controllers.BaseConstraintController
    public /* bridge */ /* synthetic */ boolean e(Object obj) {
        return f(((Boolean) obj).booleanValue());
    }

    protected boolean f(boolean z10) {
        return !z10;
    }
}
