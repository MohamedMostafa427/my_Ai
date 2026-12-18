package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class e extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ List f10819c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10820e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ u f10821h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(u uVar, TaskCompletionSource taskCompletionSource, List list, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10819c = list;
        this.f10820e = taskCompletionSource2;
        this.f10821h = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10821h.f11119d.e()).s(this.f10821h.f11116a, u.t(this.f10819c), u.g(), new n(this.f10821h, this.f10820e));
        } catch (RemoteException e10) {
            u.f11114g.c(e10, "cancelDownloads(%s)", this.f10819c);
        }
    }
}
