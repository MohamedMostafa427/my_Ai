package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class s extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f11082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final String f11083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f11084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ u f11085m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s(u uVar, TaskCompletionSource taskCompletionSource, int i10, String str, int i11) {
        super(uVar, taskCompletionSource);
        this.f11085m = uVar;
        this.f11082j = i10;
        this.f11083k = str;
        this.f11084l = i11;
    }

    @Override // com.google.android.play.core.assetpacks.m, c6.y
    public final void Q(Bundle bundle) {
        this.f11085m.f11119d.u(this.f10982h);
        u.f11114g.b("onError(%d), retrying notifyModuleCompleted...", Integer.valueOf(bundle.getInt("error_code")));
        int i10 = this.f11084l;
        if (i10 > 0) {
            this.f11085m.j(this.f11082j, this.f11083k, i10 - 1);
        }
    }
}
