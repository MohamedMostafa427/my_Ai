package com.google.android.play.core.appupdate;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.install.InstallException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class v extends t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f10759k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ w f10760l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v(w wVar, TaskCompletionSource taskCompletionSource, String str) {
        super(wVar, new b6.s("OnRequestInstallCallback"), taskCompletionSource);
        this.f10760l = wVar;
        this.f10759k = str;
    }

    @Override // com.google.android.play.core.appupdate.t, b6.n
    public final void E(Bundle bundle) {
        super.E(bundle);
        if (bundle.getInt("error.code", -2) != 0) {
            this.f10757i.trySetException(new InstallException(bundle.getInt("error.code", -2)));
        } else {
            this.f10757i.trySetResult(w.f(this.f10760l, bundle, this.f10759k));
        }
    }
}
