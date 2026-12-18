package com.google.android.play.core.appupdate;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class t extends b6.m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final b6.s f10742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final TaskCompletionSource f10743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ w f10744j;

    t(w wVar, b6.s sVar, TaskCompletionSource taskCompletionSource) {
        this.f10744j = wVar;
        this.f10742h = sVar;
        this.f10743i = taskCompletionSource;
    }

    @Override // b6.n
    public void E(Bundle bundle) {
        this.f10744j.f10749a.u(this.f10743i);
        this.f10742h.d("onRequestInfo", new Object[0]);
    }

    @Override // b6.n
    public void zzb(Bundle bundle) {
        this.f10744j.f10749a.u(this.f10743i);
        this.f10742h.d("onCompleteUpdate", new Object[0]);
    }
}
