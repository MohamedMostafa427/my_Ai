package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class i extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f10918c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10919e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ u f10920h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(u uVar, TaskCompletionSource taskCompletionSource, int i10, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10918c = i10;
        this.f10919e = taskCompletionSource2;
        this.f10920h = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10920h.f11119d.e()).c(this.f10920h.f11116a, u.h(this.f10918c), u.g(), new t(this.f10920h, this.f10919e));
        } catch (RemoteException e10) {
            u.f11114g.c(e10, "notifySessionFailed", new Object[0]);
        }
    }
}
