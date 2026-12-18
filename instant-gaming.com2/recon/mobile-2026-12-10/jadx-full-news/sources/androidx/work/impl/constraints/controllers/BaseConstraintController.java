package androidx.work.impl.constraints.controllers;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseConstraintController implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l2.g f5620a;

    public BaseConstraintController(l2.g tracker) {
        k.f(tracker, "tracker");
        this.f5620a = tracker;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public kotlinx.coroutines.flow.b a(androidx.work.d constraints) {
        k.f(constraints, "constraints");
        return kotlinx.coroutines.flow.d.c(new BaseConstraintController$track$1(this, null));
    }

    protected abstract int d();

    protected abstract boolean e(Object obj);
}
