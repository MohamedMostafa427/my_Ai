package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class l extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10963c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u f10964e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l(u uVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10963c = taskCompletionSource2;
        this.f10964e = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10964e.f11120e.e()).L(this.f10964e.f11116a, u.g(), new q(this.f10964e, this.f10963c));
        } catch (RemoteException e10) {
            u.f11114g.c(e10, "keepAlive", new Object[0]);
        }
    }
}
