package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class l implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f10725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f10726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f10727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f10728d = new Handler(Looper.getMainLooper());

    l(w wVar, i iVar, Context context) {
        this.f10725a = wVar;
        this.f10726b = iVar;
        this.f10727c = context;
    }

    @Override // com.google.android.play.core.appupdate.b
    public final synchronized void a(f6.a aVar) {
        this.f10726b.b(aVar);
    }

    @Override // com.google.android.play.core.appupdate.b
    public final Task b() {
        return this.f10725a.d(this.f10727c.getPackageName());
    }

    @Override // com.google.android.play.core.appupdate.b
    public final Task c() {
        return this.f10725a.e(this.f10727c.getPackageName());
    }

    @Override // com.google.android.play.core.appupdate.b
    public final synchronized void d(f6.a aVar) {
        this.f10726b.c(aVar);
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
