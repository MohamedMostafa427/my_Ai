package com.google.android.play.core.appupdate;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class s extends b6.t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10753c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f10754e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ w f10755h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s(w wVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, String str) {
        super(taskCompletionSource);
        this.f10755h = wVar;
        this.f10753c = taskCompletionSource2;
        this.f10754e = str;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, b6.l] */
    @Override // b6.t
    protected final void a() {
        try {
            this.f10755h.f10763a.e().n0(this.f10755h.f10764b, w.i(), new u(this.f10755h, this.f10753c));
        } catch (RemoteException e10) {
            w.f10761e.c(e10, "completeUpdate(%s)", this.f10754e);
            this.f10753c.trySetException(new RuntimeException(e10));
        }
    }
}
