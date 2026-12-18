package com.google.android.play.core.appupdate;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.install.InstallException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class v extends t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f10745k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ w f10746l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v(w wVar, TaskCompletionSource taskCompletionSource, String str) {
        super(wVar, new b6.s("OnRequestInstallCallback"), taskCompletionSource);
        this.f10746l = wVar;
        this.f10745k = str;
    }

    @Override // com.google.android.play.core.appupdate.t, b6.n
    public final void E(Bundle bundle) {
        super.E(bundle);
        if (bundle.getInt("error.code", -2) != 0) {
            this.f10743i.trySetException(new InstallException(bundle.getInt("error.code", -2)));
        } else {
            this.f10743i.trySetResult(w.f(this.f10746l, bundle, this.f10745k));
        }
    }
}
