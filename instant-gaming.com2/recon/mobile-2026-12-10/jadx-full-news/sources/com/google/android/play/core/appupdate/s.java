package com.google.android.play.core.appupdate;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class s extends b6.t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10739c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f10740e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ w f10741h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s(w wVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, String str) {
        super(taskCompletionSource);
        this.f10741h = wVar;
        this.f10739c = taskCompletionSource2;
        this.f10740e = str;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, b6.l] */
    @Override // b6.t
    protected final void a() {
        try {
            this.f10741h.f10749a.e().n0(this.f10741h.f10750b, w.i(), new u(this.f10741h, this.f10739c));
        } catch (RemoteException e10) {
            w.f10747e.c(e10, "completeUpdate(%s)", this.f10740e);
            this.f10739c.trySetException(new RuntimeException(e10));
        }
    }
}
