package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class x2 implements c6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c6.r f11189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c6.r f11190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c6.r f11191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c6.r f11192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c6.r f11193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c6.r f11194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c6.r f11195g;

    public x2(c6.r rVar, c6.r rVar2, c6.r rVar3, c6.r rVar4, c6.r rVar5, c6.r rVar6, c6.r rVar7) {
        this.f11189a = rVar;
        this.f11190b = rVar2;
        this.f11191c = rVar3;
        this.f11192d = rVar4;
        this.f11193e = rVar5;
        this.f11194f = rVar6;
        this.f11195g = rVar7;
    }

    @Override // c6.r
    public final /* bridge */ /* synthetic */ Object a() {
        String str = (String) this.f11189a.a();
        Object objA = this.f11190b.a();
        Object objA2 = this.f11191c.a();
        Context contextB = ((o4) this.f11192d).b();
        Object objA3 = this.f11193e.a();
        return new w2(str != null ? new File(contextB.getExternalFilesDir(null), str) : contextB.getExternalFilesDir(null), (a0) objA, (z1) objA2, contextB, (m3) objA3, c6.m.c(c6.q.a(this.f11194f)), (k3) this.f11195g.a());
    }
}
