package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class f extends i6.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f11242c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ i f11243e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(i iVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f11242c = taskCompletionSource2;
        this.f11243e = iVar;
    }

    @Override // i6.j
    protected final void a() {
        try {
            i6.f fVar = (i6.f) this.f11243e.f11248a.e();
            String str = this.f11243e.f11249b;
            Bundle bundle = new Bundle();
            Map mapA = j.a();
            bundle.putInt("playcore_version_code", ((Integer) mapA.get("java")).intValue());
            if (mapA.containsKey("native")) {
                bundle.putInt("playcore_native_version", ((Integer) mapA.get("native")).intValue());
            }
            if (mapA.containsKey("unity")) {
                bundle.putInt("playcore_unity_version", ((Integer) mapA.get("unity")).intValue());
            }
            i iVar = this.f11243e;
            fVar.d(str, bundle, new h(iVar, this.f11242c, iVar.f11249b));
        } catch (RemoteException e10) {
            i.f11247c.b(e10, "error requesting in-app review for %s", this.f11243e.f11249b);
            this.f11242c.trySetException(new RuntimeException(e10));
        }
    }
}
