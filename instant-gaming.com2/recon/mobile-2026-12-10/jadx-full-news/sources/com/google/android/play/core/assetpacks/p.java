package com.google.android.play.core.assetpacks;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class p extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ u f11032j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    p(u uVar, TaskCompletionSource taskCompletionSource) {
        super(uVar, taskCompletionSource);
        this.f11032j = uVar;
    }

    @Override // com.google.android.play.core.assetpacks.m, c6.y
    public final void r(List list) {
        super.r(list);
        this.f10982h.trySetResult(u.u(this.f11032j, list));
    }
}
