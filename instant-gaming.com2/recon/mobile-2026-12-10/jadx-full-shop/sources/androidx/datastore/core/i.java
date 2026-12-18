package androidx.datastore.core;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlinx.coroutines.flow.l f3011a;

    public i() {
        y yVar = y.f3024b;
        kotlin.jvm.internal.j.d(yVar, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.f3011a = kotlinx.coroutines.flow.r.a(yVar);
    }

    public final v a() {
        return (v) this.f3011a.getValue();
    }

    public final kotlinx.coroutines.flow.b b() {
        return this.f3011a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    public final v c(v newState) {
        Object value;
        v vVar;
        kotlin.jvm.internal.j.f(newState, "newState");
        kotlinx.coroutines.flow.l lVar = this.f3011a;
        do {
            value = lVar.getValue();
            vVar = (v) value;
            if (vVar instanceof r ? true : kotlin.jvm.internal.j.a(vVar, y.f3024b)) {
                vVar = newState;
            } else if (vVar instanceof e) {
                if (newState.a() > vVar.a()) {
                    vVar = newState;
                }
            } else if (!(vVar instanceof k)) {
                throw new NoWhenBranchMatchedException();
            }
        } while (!lVar.b(value, vVar));
        return vVar;
    }
}
