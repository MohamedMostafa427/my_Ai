package com.google.android.play.core.review;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import i6.t;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class g extends i6.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final i6.i f11244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final TaskCompletionSource f11245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ i f11246j;

    g(i iVar, i6.i iVar2, TaskCompletionSource taskCompletionSource) {
        this.f11246j = iVar;
        this.f11244h = iVar2;
        this.f11245i = taskCompletionSource;
    }

    @Override // i6.h
    public void zzb(Bundle bundle) {
        t tVar = this.f11246j.f11248a;
        if (tVar != null) {
            tVar.u(this.f11245i);
        }
        this.f11244h.c("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
