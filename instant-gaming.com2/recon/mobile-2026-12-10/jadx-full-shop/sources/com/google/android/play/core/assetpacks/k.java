package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class k extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10953a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f4 f10954c;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        if (i10 == 1) {
            this.f10953a.trySetResult(-1);
            this.f10954c.f10863g.a(null);
        } else if (i10 != 2) {
            this.f10953a.trySetException(new AssetPackException(-100));
        } else {
            this.f10953a.trySetResult(0);
        }
    }
}
