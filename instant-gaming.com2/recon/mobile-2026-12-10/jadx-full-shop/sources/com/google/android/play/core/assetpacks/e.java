package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class e extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ List f10833c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10834e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ u f10835h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(u uVar, TaskCompletionSource taskCompletionSource, List list, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10833c = list;
        this.f10834e = taskCompletionSource2;
        this.f10835h = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10835h.f11133d.e()).s(this.f10835h.f11130a, u.t(this.f10833c), u.g(), new n(this.f10835h, this.f10834e));
        } catch (RemoteException e10) {
            u.f11128g.c(e10, "cancelDownloads(%s)", this.f10833c);
        }
    }
}
