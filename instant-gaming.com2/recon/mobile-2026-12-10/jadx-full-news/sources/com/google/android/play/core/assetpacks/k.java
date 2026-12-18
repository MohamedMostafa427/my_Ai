package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class k extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10939a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f4 f10940c;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        if (i10 == 1) {
            this.f10939a.trySetResult(-1);
            this.f10940c.f10849g.a(null);
        } else if (i10 != 2) {
            this.f10939a.trySetException(new AssetPackException(-100));
        } else {
            this.f10939a.trySetResult(0);
        }
    }
}
