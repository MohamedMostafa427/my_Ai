package androidx.work.impl.constraints.controllers;

import androidx.work.NetworkType;
import kotlin.jvm.internal.k;
import n2.m0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends BaseConstraintController {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5627b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(l2.g tracker) {
        super(tracker);
        k.f(tracker, "tracker");
        this.f5627b = 7;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public boolean b(m0 workSpec) {
        k.f(workSpec, "workSpec");
        return workSpec.f15716j.f() == NetworkType.CONNECTED;
    }

    @Override // androidx.work.impl.constraints.controllers.BaseConstraintController
    protected int d() {
        return this.f5627b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.work.impl.constraints.controllers.BaseConstraintController
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean e(androidx.work.impl.constraints.g value) {
        k.f(value, "value");
        return (!value.c() && value.d() && value.g()) ? false : true;
    }
}
