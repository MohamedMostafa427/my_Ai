package androidx.work.impl.constraints.controllers;

import androidx.work.NetworkType;
import androidx.work.t;
import kotlin.jvm.internal.j;
import n2.m0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends BaseConstraintController {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f5626c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5627d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5628b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    static {
        String strI = t.i("NetworkNotRoamingCtrlr");
        j.e(strI, "tagWithPrefix(...)");
        f5627d = strI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l2.g tracker) {
        super(tracker);
        j.f(tracker, "tracker");
        this.f5628b = 7;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public boolean b(m0 workSpec) {
        j.f(workSpec, "workSpec");
        return workSpec.f15732j.f() == NetworkType.NOT_ROAMING;
    }

    @Override // androidx.work.impl.constraints.controllers.BaseConstraintController
    protected int d() {
        return this.f5628b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.work.impl.constraints.controllers.BaseConstraintController
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean e(androidx.work.impl.constraints.g value) {
        j.f(value, "value");
        return (value.d() && value.f() && !value.c()) ? false : true;
    }
}
