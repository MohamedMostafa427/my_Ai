package androidx.work.impl.constraints.controllers;

import kotlin.jvm.internal.j;
import n2.m0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends BaseConstraintController {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5630b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l2.g tracker) {
        super(tracker);
        j.f(tracker, "tracker");
        this.f5630b = 9;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public boolean b(m0 workSpec) {
        j.f(workSpec, "workSpec");
        return workSpec.f15732j.k();
    }

    @Override // androidx.work.impl.constraints.controllers.BaseConstraintController
    protected int d() {
        return this.f5630b;
    }

    @Override // androidx.work.impl.constraints.controllers.BaseConstraintController
    public /* bridge */ /* synthetic */ boolean e(Object obj) {
        return f(((Boolean) obj).booleanValue());
    }

    protected boolean f(boolean z10) {
        return !z10;
    }
}
