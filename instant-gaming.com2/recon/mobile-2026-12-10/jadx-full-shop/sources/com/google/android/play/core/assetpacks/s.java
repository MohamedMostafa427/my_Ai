package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class s extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f11096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final String f11097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f11098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ u f11099m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s(u uVar, TaskCompletionSource taskCompletionSource, int i10, String str, int i11) {
        super(uVar, taskCompletionSource);
        this.f11099m = uVar;
        this.f11096j = i10;
        this.f11097k = str;
        this.f11098l = i11;
    }

    @Override // com.google.android.play.core.assetpacks.m, c6.y
    public final void Q(Bundle bundle) {
        this.f11099m.f11133d.u(this.f10996h);
        u.f11128g.b("onError(%d), retrying notifyModuleCompleted...", Integer.valueOf(bundle.getInt("error_code")));
        int i10 = this.f11098l;
        if (i10 > 0) {
            this.f11099m.j(this.f11096j, this.f11097k, i10 - 1);
        }
    }
}
