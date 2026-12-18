package androidx.datastore.core;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlinx.coroutines.flow.l f3016a;

    public i() {
        y yVar = y.f3029b;
        kotlin.jvm.internal.k.d(yVar, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.f3016a = kotlinx.coroutines.flow.r.a(yVar);
    }

    public final v a() {
        return (v) this.f3016a.getValue();
    }

    public final kotlinx.coroutines.flow.b b() {
        return this.f3016a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    public final v c(v newState) {
        Object value;
        v vVar;
        kotlin.jvm.internal.k.f(newState, "newState");
        kotlinx.coroutines.flow.l lVar = this.f3016a;
        do {
            value = lVar.getValue();
            vVar = (v) value;
            if (vVar instanceof r ? true : kotlin.jvm.internal.k.a(vVar, y.f3029b)) {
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
