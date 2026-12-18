package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class h extends g {
    h(i iVar, TaskCompletionSource taskCompletionSource, String str) {
        super(iVar, new i6.i("OnRequestInstallCallback"), taskCompletionSource);
    }

    @Override // com.google.android.play.core.review.g, i6.h
    public final void zzb(Bundle bundle) {
        super.zzb(bundle);
        this.f11245i.trySetResult(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
