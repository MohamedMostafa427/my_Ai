package com.google.android.play.core.assetpacks;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m4 implements c6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c6.r f10994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c6.r f10995b;

    public m4(c6.r rVar, c6.r rVar2) {
        this.f10994a = rVar;
        this.f10995b = rVar2;
    }

    @Override // c6.r
    public final /* bridge */ /* synthetic */ Object a() {
        Object objA = this.f10994a.a();
        Context contextB = ((o4) this.f10995b).b();
        f4 f4Var = (f4) objA;
        c6.d.a(contextB.getPackageManager(), new ComponentName(contextB.getPackageName(), "com.google.android.play.core.assetpacks.AssetPackExtractionService"), 4);
        c6.d.a(contextB.getPackageManager(), new ComponentName(contextB.getPackageName(), "com.google.android.play.core.assetpacks.ExtractionForegroundService"), 4);
        c6.n.a(f4Var);
        return f4Var;
    }
}
