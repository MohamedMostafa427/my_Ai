package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class l extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10977c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u f10978e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l(u uVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10977c = taskCompletionSource2;
        this.f10978e = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10978e.f11134e.e()).L(this.f10978e.f11130a, u.g(), new q(this.f10978e, this.f10977c));
        } catch (RemoteException e10) {
            u.f11128g.c(e10, "keepAlive", new Object[0]);
        }
    }
}
