package com.google.android.play.core.review;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import i6.t;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class g extends i6.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final i6.i f11230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final TaskCompletionSource f11231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ i f11232j;

    g(i iVar, i6.i iVar2, TaskCompletionSource taskCompletionSource) {
        this.f11232j = iVar;
        this.f11230h = iVar2;
        this.f11231i = taskCompletionSource;
    }

    @Override // i6.h
    public void zzb(Bundle bundle) {
        t tVar = this.f11232j.f11234a;
        if (tVar != null) {
            tVar.u(this.f11231i);
        }
        this.f11230h.c("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
