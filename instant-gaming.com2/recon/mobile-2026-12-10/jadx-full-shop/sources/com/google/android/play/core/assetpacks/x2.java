package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class x2 implements c6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c6.r f11203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c6.r f11204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c6.r f11205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c6.r f11206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c6.r f11207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c6.r f11208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c6.r f11209g;

    public x2(c6.r rVar, c6.r rVar2, c6.r rVar3, c6.r rVar4, c6.r rVar5, c6.r rVar6, c6.r rVar7) {
        this.f11203a = rVar;
        this.f11204b = rVar2;
        this.f11205c = rVar3;
        this.f11206d = rVar4;
        this.f11207e = rVar5;
        this.f11208f = rVar6;
        this.f11209g = rVar7;
    }

    @Override // c6.r
    public final /* bridge */ /* synthetic */ Object a() {
        String str = (String) this.f11203a.a();
        Object objA = this.f11204b.a();
        Object objA2 = this.f11205c.a();
        Context contextB = ((o4) this.f11206d).b();
        Object objA3 = this.f11207e.a();
        return new w2(str != null ? new File(contextB.getExternalFilesDir(null), str) : contextB.getExternalFilesDir(null), (a0) objA, (z1) objA2, contextB, (m3) objA3, c6.m.c(c6.q.a(this.f11208f)), (k3) this.f11209g.a());
    }
}
