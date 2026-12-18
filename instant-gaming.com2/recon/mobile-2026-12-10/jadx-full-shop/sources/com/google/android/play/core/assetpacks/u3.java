package com.google.android.play.core.assetpacks;

import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f11140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n2 f11141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z1 f11142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c6.m f11143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c6.m f11144e;

    u3(k0 k0Var, c6.m mVar, n2 n2Var, c6.m mVar2, z1 z1Var) {
        this.f11140a = k0Var;
        this.f11143d = mVar;
        this.f11141b = n2Var;
        this.f11144e = mVar2;
        this.f11142c = z1Var;
    }

    public final void b(final r3 r3Var) {
        File fileT = this.f11140a.t(r3Var.f11058b, r3Var.f11093c, r3Var.f11095e);
        if (!fileT.exists()) {
            throw new cz(String.format("Cannot find pack files to promote for pack %s at %s", r3Var.f11058b, fileT.getAbsolutePath()), r3Var.f11057a);
        }
        File fileT2 = this.f11140a.t(r3Var.f11058b, r3Var.f11094d, r3Var.f11095e);
        fileT2.mkdirs();
        if (!fileT.renameTo(fileT2)) {
            throw new cz(String.format("Cannot promote pack %s from %s to %s", r3Var.f11058b, fileT.getAbsolutePath(), fileT2.getAbsolutePath()), r3Var.f11057a);
        }
        ((Executor) this.f11144e.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.s3
            @Override // java.lang.Runnable
            public final void run() {
                u3 u3Var = this.f11115a;
                r3 r3Var2 = r3Var;
                u3Var.f11140a.b(r3Var2.f11058b, r3Var2.f11094d, r3Var2.f11095e);
            }
        });
        this.f11141b.i(r3Var.f11058b, r3Var.f11094d, r3Var.f11095e);
        this.f11142c.c(r3Var.f11058b);
        ((t4) this.f11143d.a()).b(r3Var.f11057a, r3Var.f11058b);
    }
}
