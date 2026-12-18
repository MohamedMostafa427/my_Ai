package com.google.android.play.core.assetpacks;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class p extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ u f11046j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    p(u uVar, TaskCompletionSource taskCompletionSource) {
        super(uVar, taskCompletionSource);
        this.f11046j = uVar;
    }

    @Override // com.google.android.play.core.assetpacks.m, c6.y
    public final void r(List list) {
        super.r(list);
        this.f10996h.trySetResult(u.u(this.f11046j, list));
    }
}
