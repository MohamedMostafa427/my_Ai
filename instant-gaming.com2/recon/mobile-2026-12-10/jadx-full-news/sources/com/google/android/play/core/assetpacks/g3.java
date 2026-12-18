package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f10863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n2 f10864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z1 f10865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k3 f10866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c6.m f10867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c6.m f10868f;

    g3(k0 k0Var, c6.m mVar, n2 n2Var, c6.m mVar2, z1 z1Var, k3 k3Var) {
        this.f10863a = k0Var;
        this.f10867e = mVar;
        this.f10864b = n2Var;
        this.f10868f = mVar2;
        this.f10865c = z1Var;
        this.f10866d = k3Var;
    }

    public final void b(final e3 e3Var) {
        k0 k0Var = this.f10863a;
        String str = e3Var.f11044b;
        int i10 = e3Var.f10827c;
        long j10 = e3Var.f10828d;
        File fileV = k0Var.v(str, i10, j10);
        File fileX = k0Var.x(str, i10, j10);
        if (!fileV.exists() || !fileX.exists()) {
            throw new cz(String.format("Cannot find pack files to move for pack %s.", e3Var.f11044b), e3Var.f11043a);
        }
        File fileT = this.f10863a.t(e3Var.f11044b, e3Var.f10827c, e3Var.f10828d);
        fileT.mkdirs();
        if (!fileV.renameTo(fileT)) {
            throw new cz("Cannot move merged pack files to final location.", e3Var.f11043a);
        }
        new File(this.f10863a.t(e3Var.f11044b, e3Var.f10827c, e3Var.f10828d), "merge.tmp").delete();
        File fileU = this.f10863a.u(e3Var.f11044b, e3Var.f10827c, e3Var.f10828d);
        fileU.mkdirs();
        if (!fileX.renameTo(fileU)) {
            throw new cz("Cannot move metadata files to final location.", e3Var.f11043a);
        }
        try {
            this.f10866d.b(e3Var.f11044b, e3Var.f10827c, e3Var.f10828d, e3Var.f10829e);
            ((Executor) this.f10868f.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.f3
                @Override // java.lang.Runnable
                public final void run() {
                    g3 g3Var = this.f10840a;
                    e3 e3Var2 = e3Var;
                    g3Var.f10863a.b(e3Var2.f11044b, e3Var2.f10827c, e3Var2.f10828d);
                }
            });
            this.f10864b.i(e3Var.f11044b, e3Var.f10827c, e3Var.f10828d);
            this.f10865c.c(e3Var.f11044b);
            ((t4) this.f10867e.a()).b(e3Var.f11043a, e3Var.f11044b);
        } catch (IOException e10) {
            throw new cz(String.format("Could not write asset pack version tag for pack %s: %s", e3Var.f11044b, e10.getMessage()), e3Var.f11043a);
        }
    }
}
