package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class h extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f10879c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f10880e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f10882i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ u f10883j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h(u uVar, TaskCompletionSource taskCompletionSource, int i10, String str, TaskCompletionSource taskCompletionSource2, int i11) {
        super(taskCompletionSource);
        this.f10879c = i10;
        this.f10880e = str;
        this.f10881h = taskCompletionSource2;
        this.f10882i = i11;
        this.f10883j = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10883j.f11119d.e()).h0(this.f10883j.f11116a, u.x(this.f10879c, this.f10880e), u.g(), new s(this.f10883j, this.f10881h, this.f10879c, this.f10880e, this.f10882i));
        } catch (RemoteException e10) {
            u.f11114g.c(e10, "notifyModuleCompleted", new Object[0]);
        }
    }
}
