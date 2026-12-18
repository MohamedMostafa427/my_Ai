package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f10877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n2 f10878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z1 f10879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k3 f10880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c6.m f10881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c6.m f10882f;

    g3(k0 k0Var, c6.m mVar, n2 n2Var, c6.m mVar2, z1 z1Var, k3 k3Var) {
        this.f10877a = k0Var;
        this.f10881e = mVar;
        this.f10878b = n2Var;
        this.f10882f = mVar2;
        this.f10879c = z1Var;
        this.f10880d = k3Var;
    }

    public final void b(final e3 e3Var) {
        k0 k0Var = this.f10877a;
        String str = e3Var.f11058b;
        int i10 = e3Var.f10841c;
        long j10 = e3Var.f10842d;
        File fileV = k0Var.v(str, i10, j10);
        File fileX = k0Var.x(str, i10, j10);
        if (!fileV.exists() || !fileX.exists()) {
            throw new cz(String.format("Cannot find pack files to move for pack %s.", e3Var.f11058b), e3Var.f11057a);
        }
        File fileT = this.f10877a.t(e3Var.f11058b, e3Var.f10841c, e3Var.f10842d);
        fileT.mkdirs();
        if (!fileV.renameTo(fileT)) {
            throw new cz("Cannot move merged pack files to final location.", e3Var.f11057a);
        }
        new File(this.f10877a.t(e3Var.f11058b, e3Var.f10841c, e3Var.f10842d), "merge.tmp").delete();
        File fileU = this.f10877a.u(e3Var.f11058b, e3Var.f10841c, e3Var.f10842d);
        fileU.mkdirs();
        if (!fileX.renameTo(fileU)) {
            throw new cz("Cannot move metadata files to final location.", e3Var.f11057a);
        }
        try {
            this.f10880d.b(e3Var.f11058b, e3Var.f10841c, e3Var.f10842d, e3Var.f10843e);
            ((Executor) this.f10882f.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.f3
                @Override // java.lang.Runnable
                public final void run() {
                    g3 g3Var = this.f10854a;
                    e3 e3Var2 = e3Var;
                    g3Var.f10877a.b(e3Var2.f11058b, e3Var2.f10841c, e3Var2.f10842d);
                }
            });
            this.f10878b.i(e3Var.f11058b, e3Var.f10841c, e3Var.f10842d);
            this.f10879c.c(e3Var.f11058b);
            ((t4) this.f10881e.a()).b(e3Var.f11057a, e3Var.f11058b);
        } catch (IOException e10) {
            throw new cz(String.format("Could not write asset pack version tag for pack %s: %s", e3Var.f11058b, e10.getMessage()), e3Var.f11057a);
        }
    }
}
