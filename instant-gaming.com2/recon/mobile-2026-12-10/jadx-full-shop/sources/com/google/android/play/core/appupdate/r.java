package com.google.android.play.core.appupdate;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class r extends b6.t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f10750c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10751e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ w f10752h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r(w wVar, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10752h = wVar;
        this.f10750c = str;
        this.f10751e = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, b6.l] */
    @Override // b6.t
    protected final void a() {
        try {
            ?? E = this.f10752h.f10763a.e();
            w wVar = this.f10752h;
            E.h(wVar.f10764b, w.b(wVar, this.f10750c), new v(this.f10752h, this.f10751e, this.f10750c));
        } catch (RemoteException e10) {
            w.f10761e.c(e10, "requestUpdateInfo(%s)", this.f10750c);
            this.f10751e.trySetException(new RuntimeException(e10));
        }
    }
}
