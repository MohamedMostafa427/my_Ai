package com.google.android.play.core.assetpacks;

import androidx.work.WorkManager;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class s4 implements c6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c6.r f11117a;

    public s4(c6.r rVar) {
        this.f11117a = rVar;
    }

    @Override // c6.r
    public final /* bridge */ /* synthetic */ Object a() {
        WorkManager workManagerE = WorkManager.e(((o4) this.f11117a).b());
        c6.n.a(workManagerE);
        return workManagerE;
    }
}
