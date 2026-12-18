package com.google.android.play.core.assetpacks;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class m4 implements c6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c6.r f11008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c6.r f11009b;

    public m4(c6.r rVar, c6.r rVar2) {
        this.f11008a = rVar;
        this.f11009b = rVar2;
    }

    @Override // c6.r
    public final /* bridge */ /* synthetic */ Object a() {
        Object objA = this.f11008a.a();
        Context contextB = ((o4) this.f11009b).b();
        f4 f4Var = (f4) objA;
        c6.d.a(contextB.getPackageManager(), new ComponentName(contextB.getPackageName(), "com.google.android.play.core.assetpacks.AssetPackExtractionService"), 4);
        c6.d.a(contextB.getPackageManager(), new ComponentName(contextB.getPackageName(), "com.google.android.play.core.assetpacks.ExtractionForegroundService"), 4);
        c6.n.a(f4Var);
        return f4Var;
    }
}
