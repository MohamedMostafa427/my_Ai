package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class g extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f10868c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f10869e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f10870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f10871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10872j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ u f10873k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(u uVar, TaskCompletionSource taskCompletionSource, int i10, String str, String str2, int i11, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10868c = i10;
        this.f10869e = str;
        this.f10870h = str2;
        this.f10871i = i11;
        this.f10872j = taskCompletionSource2;
        this.f10873k = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10873k.f11133d.e()).W(this.f10873k.f11130a, u.k(this.f10868c, this.f10869e, this.f10870h, this.f10871i), u.g(), new r(this.f10873k, this.f10872j));
        } catch (RemoteException e10) {
            u.f11128g.c(e10, "notifyChunkTransferred", new Object[0]);
        }
    }
}
