package androidx.work.impl.constraints.controllers;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseConstraintController implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l2.g f5615a;

    public BaseConstraintController(l2.g tracker) {
        j.f(tracker, "tracker");
        this.f5615a = tracker;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public kotlinx.coroutines.flow.b a(androidx.work.d constraints) {
        j.f(constraints, "constraints");
        return kotlinx.coroutines.flow.d.c(new BaseConstraintController$track$1(this, null));
    }

    protected abstract int d();

    protected abstract boolean e(Object obj);
}
