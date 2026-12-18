package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import n2.m0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class NetworkRequestConstraintController implements androidx.work.impl.constraints.controllers.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConnectivityManager f5607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5608b;

    public NetworkRequestConstraintController(ConnectivityManager connManager, long j10) {
        kotlin.jvm.internal.k.f(connManager, "connManager");
        this.f5607a = connManager;
        this.f5608b = j10;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public kotlinx.coroutines.flow.b a(androidx.work.d constraints) {
        kotlin.jvm.internal.k.f(constraints, "constraints");
        return kotlinx.coroutines.flow.d.c(new NetworkRequestConstraintController$track$1(constraints, this, null));
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public boolean b(m0 workSpec) {
        kotlin.jvm.internal.k.f(workSpec, "workSpec");
        return workSpec.f15716j.d() != null;
    }

    public /* synthetic */ NetworkRequestConstraintController(ConnectivityManager connectivityManager, long j10, int i10, kotlin.jvm.internal.f fVar) {
        this(connectivityManager, (i10 & 2) != 0 ? 1000L : j10);
    }
}
