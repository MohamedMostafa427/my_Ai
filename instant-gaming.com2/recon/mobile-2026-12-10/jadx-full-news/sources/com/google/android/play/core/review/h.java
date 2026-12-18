package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class h extends g {
    h(i iVar, TaskCompletionSource taskCompletionSource, String str) {
        super(iVar, new i6.i("OnRequestInstallCallback"), taskCompletionSource);
    }

    @Override // com.google.android.play.core.review.g, i6.h
    public final void zzb(Bundle bundle) {
        super.zzb(bundle);
        this.f11231i.trySetResult(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
