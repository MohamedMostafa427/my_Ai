package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class f extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Map f10845c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10846e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ u f10847h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(u uVar, TaskCompletionSource taskCompletionSource, Map map, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10845c = map;
        this.f10846e = taskCompletionSource2;
        this.f10847h = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10847h.f11133d.e()).T(this.f10847h.f11130a, u.n(this.f10845c), new p(this.f10847h, this.f10846e));
        } catch (RemoteException e10) {
            u.f11128g.c(e10, "syncPacks", new Object[0]);
            this.f10846e.trySetException(new RuntimeException(e10));
        }
    }
}
