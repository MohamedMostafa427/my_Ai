package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class i extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f10932c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10933e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ u f10934h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(u uVar, TaskCompletionSource taskCompletionSource, int i10, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10932c = i10;
        this.f10933e = taskCompletionSource2;
        this.f10934h = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10934h.f11133d.e()).c(this.f10934h.f11130a, u.h(this.f10932c), u.g(), new t(this.f10934h, this.f10933e));
        } catch (RemoteException e10) {
            u.f11128g.c(e10, "notifySessionFailed", new Object[0]);
        }
    }
}
