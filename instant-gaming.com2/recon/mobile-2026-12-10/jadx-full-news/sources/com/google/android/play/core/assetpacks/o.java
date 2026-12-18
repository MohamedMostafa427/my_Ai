package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class o extends m {
    o(u uVar, TaskCompletionSource taskCompletionSource) {
        super(uVar, taskCompletionSource);
    }

    @Override // com.google.android.play.core.assetpacks.m, c6.y
    public final void X(Bundle bundle, Bundle bundle2) {
        super.X(bundle, bundle2);
        this.f10982h.trySetResult((ParcelFileDescriptor) bundle.getParcelable("chunk_file_descriptor"));
    }
}
