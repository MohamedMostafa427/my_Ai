package com.google.android.play.core.assetpacks;

import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f11126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n2 f11127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z1 f11128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c6.m f11129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c6.m f11130e;

    u3(k0 k0Var, c6.m mVar, n2 n2Var, c6.m mVar2, z1 z1Var) {
        this.f11126a = k0Var;
        this.f11129d = mVar;
        this.f11127b = n2Var;
        this.f11130e = mVar2;
        this.f11128c = z1Var;
    }

    public final void b(final r3 r3Var) {
        File fileT = this.f11126a.t(r3Var.f11044b, r3Var.f11079c, r3Var.f11081e);
        if (!fileT.exists()) {
            throw new cz(String.format("Cannot find pack files to promote for pack %s at %s", r3Var.f11044b, fileT.getAbsolutePath()), r3Var.f11043a);
        }
        File fileT2 = this.f11126a.t(r3Var.f11044b, r3Var.f11080d, r3Var.f11081e);
        fileT2.mkdirs();
        if (!fileT.renameTo(fileT2)) {
            throw new cz(String.format("Cannot promote pack %s from %s to %s", r3Var.f11044b, fileT.getAbsolutePath(), fileT2.getAbsolutePath()), r3Var.f11043a);
        }
        ((Executor) this.f11130e.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.s3
            @Override // java.lang.Runnable
            public final void run() {
                u3 u3Var = this.f11101a;
                r3 r3Var2 = r3Var;
                u3Var.f11126a.b(r3Var2.f11044b, r3Var2.f11080d, r3Var2.f11081e);
            }
        });
        this.f11127b.i(r3Var.f11044b, r3Var.f11080d, r3Var.f11081e);
        this.f11128c.c(r3Var.f11044b);
        ((t4) this.f11129d.a()).b(r3Var.f11043a, r3Var.f11044b);
    }
}
