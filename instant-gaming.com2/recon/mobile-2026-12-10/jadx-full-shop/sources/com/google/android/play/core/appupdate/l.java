package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class l implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f10739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f10740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f10741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f10742d = new Handler(Looper.getMainLooper());

    l(w wVar, i iVar, Context context) {
        this.f10739a = wVar;
        this.f10740b = iVar;
        this.f10741c = context;
    }

    @Override // com.google.android.play.core.appupdate.b
    public final synchronized void a(f6.a aVar) {
        this.f10740b.b(aVar);
    }

    @Override // com.google.android.play.core.appupdate.b
    public final Task b() {
        return this.f10739a.d(this.f10741c.getPackageName());
    }

    @Override // com.google.android.play.core.appupdate.b
    public final Task c() {
        return this.f10739a.e(this.f10741c.getPackageName());
    }

    @Override // com.google.android.play.core.appupdate.b
    public final synchronized void d(f6.a aVar) {
        this.f10740b.c(aVar);
    }

    @Override // com.google.android.play.core.appupdate.b
    public final boolean e(a aVar, int i10, Activity activity, int i11) {
        d dVarC = d.c(i10);
        if (activity == null) {
            return false;
        }
        return f(aVar, new k(this, activity), dVarC, i11);
    }

    public final boolean f(a aVar, e6.a aVar2, d dVar, int i10) {
        if (aVar == null || aVar2 == null || dVar == null || !aVar.c(dVar) || aVar.h()) {
            return false;
        }
        aVar.g();
        aVar2.a(aVar.e(dVar).getIntentSender(), i10, null, 0, 0, 0, null);
        return true;
    }
}
