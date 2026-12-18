package com.google.android.play.core.appupdate;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class r extends b6.t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f10736c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10737e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ w f10738h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r(w wVar, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10738h = wVar;
        this.f10736c = str;
        this.f10737e = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, b6.l] */
    @Override // b6.t
    protected final void a() {
        try {
            ?? E = this.f10738h.f10749a.e();
            w wVar = this.f10738h;
            E.h(wVar.f10750b, w.b(wVar, this.f10736c), new v(this.f10738h, this.f10737e, this.f10736c));
        } catch (RemoteException e10) {
            w.f10747e.c(e10, "requestUpdateInfo(%s)", this.f10736c);
            this.f10737e.trySetException(new RuntimeException(e10));
        }
    }
}
