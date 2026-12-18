package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class f extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Map f10831c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10832e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ u f10833h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(u uVar, TaskCompletionSource taskCompletionSource, Map map, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10831c = map;
        this.f10832e = taskCompletionSource2;
        this.f10833h = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10833h.f11119d.e()).T(this.f10833h.f11116a, u.n(this.f10831c), new p(this.f10833h, this.f10832e));
        } catch (RemoteException e10) {
            u.f11114g.c(e10, "syncPacks", new Object[0]);
            this.f10832e.trySetException(new RuntimeException(e10));
        }
    }
}
