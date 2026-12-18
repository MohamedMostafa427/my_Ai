package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class f extends i6.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f11228c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ i f11229e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(i iVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f11228c = taskCompletionSource2;
        this.f11229e = iVar;
    }

    @Override // i6.j
    protected final void a() {
        try {
            i6.f fVar = (i6.f) this.f11229e.f11234a.e();
            String str = this.f11229e.f11235b;
            Bundle bundle = new Bundle();
            Map mapA = j.a();
            bundle.putInt("playcore_version_code", ((Integer) mapA.get("java")).intValue());
            if (mapA.containsKey("native")) {
                bundle.putInt("playcore_native_version", ((Integer) mapA.get("native")).intValue());
            }
            if (mapA.containsKey("unity")) {
                bundle.putInt("playcore_unity_version", ((Integer) mapA.get("unity")).intValue());
            }
            i iVar = this.f11229e;
            fVar.d(str, bundle, new h(iVar, this.f11228c, iVar.f11235b));
        } catch (RemoteException e10) {
            i.f11233c.b(e10, "error requesting in-app review for %s", this.f11229e.f11235b);
            this.f11228c.trySetException(new RuntimeException(e10));
        }
    }
}
