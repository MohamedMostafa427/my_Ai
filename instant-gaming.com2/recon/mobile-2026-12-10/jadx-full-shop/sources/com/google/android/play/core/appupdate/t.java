package com.google.android.play.core.appupdate;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class t extends b6.m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final b6.s f10756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final TaskCompletionSource f10757i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ w f10758j;

    t(w wVar, b6.s sVar, TaskCompletionSource taskCompletionSource) {
        this.f10758j = wVar;
        this.f10756h = sVar;
        this.f10757i = taskCompletionSource;
    }

    @Override // b6.n
    public void E(Bundle bundle) {
        this.f10758j.f10763a.u(this.f10757i);
        this.f10756h.d("onRequestInfo", new Object[0]);
    }

    @Override // b6.n
    public void zzb(Bundle bundle) {
        this.f10758j.f10763a.u(this.f10757i);
        this.f10756h.d("onCompleteUpdate", new Object[0]);
    }
}
