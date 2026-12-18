package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class q extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ u f11063j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q(u uVar, TaskCompletionSource taskCompletionSource) {
        super(uVar, taskCompletionSource);
        this.f11063j = uVar;
    }

    @Override // com.google.android.play.core.assetpacks.m, c6.y
    public final void Q(Bundle bundle) {
        this.f11063j.f11134e.u(this.f10996h);
        int i10 = bundle.getInt("error_code");
        u.f11128g.b("onError(%d)", Integer.valueOf(i10));
        this.f10996h.trySetException(new AssetPackException(i10));
    }

    @Override // com.google.android.play.core.assetpacks.m, c6.y
    public final void j(Bundle bundle, Bundle bundle2) {
        super.j(bundle, bundle2);
        if (!this.f11063j.f11135f.compareAndSet(true, false)) {
            u.f11128g.e("Expected keepingAlive to be true, but was false.", new Object[0]);
        }
        if (bundle.getBoolean("keep_alive")) {
            this.f11063j.f();
        }
    }
}
