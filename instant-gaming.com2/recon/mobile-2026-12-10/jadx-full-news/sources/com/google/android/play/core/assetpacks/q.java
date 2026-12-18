package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class q extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ u f11049j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q(u uVar, TaskCompletionSource taskCompletionSource) {
        super(uVar, taskCompletionSource);
        this.f11049j = uVar;
    }

    @Override // com.google.android.play.core.assetpacks.m, c6.y
    public final void Q(Bundle bundle) {
        this.f11049j.f11120e.u(this.f10982h);
        int i10 = bundle.getInt("error_code");
        u.f11114g.b("onError(%d)", Integer.valueOf(i10));
        this.f10982h.trySetException(new AssetPackException(i10));
    }

    @Override // com.google.android.play.core.assetpacks.m, c6.y
    public final void j(Bundle bundle, Bundle bundle2) {
        super.j(bundle, bundle2);
        if (!this.f11049j.f11121f.compareAndSet(true, false)) {
            u.f11114g.e("Expected keepingAlive to be true, but was false.", new Object[0]);
        }
        if (bundle.getBoolean("keep_alive")) {
            this.f11049j.f();
        }
    }
}
