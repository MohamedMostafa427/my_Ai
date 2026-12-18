package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class g extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f10854c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f10855e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f10856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f10857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10858j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ u f10859k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(u uVar, TaskCompletionSource taskCompletionSource, int i10, String str, String str2, int i11, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10854c = i10;
        this.f10855e = str;
        this.f10856h = str2;
        this.f10857i = i11;
        this.f10858j = taskCompletionSource2;
        this.f10859k = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10859k.f11119d.e()).W(this.f10859k.f11116a, u.k(this.f10854c, this.f10855e, this.f10856h, this.f10857i), u.g(), new r(this.f10859k, this.f10858j));
        } catch (RemoteException e10) {
            u.f11114g.c(e10, "notifyChunkTransferred", new Object[0]);
        }
    }
}
