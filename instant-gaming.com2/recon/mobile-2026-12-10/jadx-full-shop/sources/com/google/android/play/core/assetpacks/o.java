package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class o extends m {
    o(u uVar, TaskCompletionSource taskCompletionSource) {
        super(uVar, taskCompletionSource);
    }

    @Override // com.google.android.play.core.assetpacks.m, c6.y
    public final void X(Bundle bundle, Bundle bundle2) {
        super.X(bundle, bundle2);
        this.f10996h.trySetResult((ParcelFileDescriptor) bundle.getParcelable("chunk_file_descriptor"));
    }
}
