package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class h extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f10893c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f10894e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f10896i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ u f10897j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h(u uVar, TaskCompletionSource taskCompletionSource, int i10, String str, TaskCompletionSource taskCompletionSource2, int i11) {
        super(taskCompletionSource);
        this.f10893c = i10;
        this.f10894e = str;
        this.f10895h = taskCompletionSource2;
        this.f10896i = i11;
        this.f10897j = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10897j.f11133d.e()).h0(this.f10897j.f11130a, u.x(this.f10893c, this.f10894e), u.g(), new s(this.f10897j, this.f10895h, this.f10893c, this.f10894e, this.f10896i));
        } catch (RemoteException e10) {
            u.f11128g.c(e10, "notifyModuleCompleted", new Object[0]);
        }
    }
}
