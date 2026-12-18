package com.google.android.play.core.assetpacks;

import androidx.work.WorkManager;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class s4 implements c6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c6.r f11103a;

    public s4(c6.r rVar) {
        this.f11103a = rVar;
    }

    @Override // c6.r
    public final /* bridge */ /* synthetic */ Object a() {
        WorkManager workManagerE = WorkManager.e(((o4) this.f11103a).b());
        c6.n.a(workManagerE);
        return workManagerE;
    }
}
