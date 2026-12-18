package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import n2.m0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class NetworkRequestConstraintController implements androidx.work.impl.constraints.controllers.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConnectivityManager f5602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5603b;

    public NetworkRequestConstraintController(ConnectivityManager connManager, long j10) {
        kotlin.jvm.internal.j.f(connManager, "connManager");
        this.f5602a = connManager;
        this.f5603b = j10;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public kotlinx.coroutines.flow.b a(androidx.work.d constraints) {
        kotlin.jvm.internal.j.f(constraints, "constraints");
        return kotlinx.coroutines.flow.d.c(new NetworkRequestConstraintController$track$1(constraints, this, null));
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public boolean b(m0 workSpec) {
        kotlin.jvm.internal.j.f(workSpec, "workSpec");
        return workSpec.f15732j.d() != null;
    }

    public /* synthetic */ NetworkRequestConstraintController(ConnectivityManager connectivityManager, long j10, int i10, kotlin.jvm.internal.f fVar) {
        this(connectivityManager, (i10 & 2) != 0 ? 1000L : j10);
    }
}
