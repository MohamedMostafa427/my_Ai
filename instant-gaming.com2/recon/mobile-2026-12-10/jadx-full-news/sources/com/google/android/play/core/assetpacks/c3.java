package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class c3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c6.f0 f10805b = new c6.f0("MergeSliceTaskHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f10806a;

    c3(k0 k0Var) {
        this.f10806a = k0Var;
    }

    private static void b(File file, File file2) {
        if (!file.isDirectory()) {
            if (file2.exists()) {
                throw new cz("File clashing with existing file from other slice: ".concat(file2.toString()));
            }
            if (!file.renameTo(file2)) {
                throw new cz("Unable to move file: ".concat(String.valueOf(file)));
            }
            return;
        }
        file2.mkdirs();
        for (File file3 : file.listFiles()) {
            b(file3, new File(file2, file3.getName()));
        }
        if (!file.delete()) {
            throw new cz("Unable to delete directory: ".concat(String.valueOf(file)));
        }
    }

    public final void a(b3 b3Var) {
        File fileC = this.f10806a.C(b3Var.f11044b, b3Var.f10797c, b3Var.f10798d, b3Var.f10799e);
        if (!fileC.exists()) {
            throw new cz(String.format("Cannot find verified files for slice %s.", b3Var.f10799e), b3Var.f11043a);
        }
        File fileV = this.f10806a.v(b3Var.f11044b, b3Var.f10797c, b3Var.f10798d);
        if (!fileV.exists()) {
            fileV.mkdirs();
        }
        b(fileC, fileV);
        try {
            this.f10806a.a(b3Var.f11044b, b3Var.f10797c, b3Var.f10798d, this.f10806a.p(b3Var.f11044b, b3Var.f10797c, b3Var.f10798d) + 1);
        } catch (IOException e10) {
            f10805b.b("Writing merge checkpoint failed with %s.", e10.getMessage());
            throw new cz("Writing merge checkpoint failed.", e10, b3Var.f11043a);
        }
    }
}
