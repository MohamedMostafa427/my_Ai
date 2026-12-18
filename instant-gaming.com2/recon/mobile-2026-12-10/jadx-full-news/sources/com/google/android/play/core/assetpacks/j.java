package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class j extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f10925c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f10926e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f10927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f10928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ u f10930k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(u uVar, TaskCompletionSource taskCompletionSource, int i10, String str, String str2, int i11, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10925c = i10;
        this.f10926e = str;
        this.f10927h = str2;
        this.f10928i = i11;
        this.f10929j = taskCompletionSource2;
        this.f10930k = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10930k.f11119d.e()).B(this.f10930k.f11116a, u.k(this.f10925c, this.f10926e, this.f10927h, this.f10928i), u.g(), new o(this.f10930k, this.f10929j));
        } catch (RemoteException e10) {
            u.f11114g.b("getChunkFileDescriptor(%s, %s, %d, session=%d)", this.f10926e, this.f10927h, Integer.valueOf(this.f10928i), Integer.valueOf(this.f10925c));
            this.f10929j.trySetException(new RuntimeException(e10));
        }
    }
}
