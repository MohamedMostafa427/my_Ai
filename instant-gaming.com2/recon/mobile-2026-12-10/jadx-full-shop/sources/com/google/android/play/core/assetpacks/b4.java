package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class b4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c6.f0 f10814b = new c6.f0("VerifySliceTaskHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f10815a;

    b4(k0 k0Var) {
        this.f10815a = k0Var;
    }

    private final void b(a4 a4Var, File file) {
        try {
            File fileA = this.f10815a.A(a4Var.f11058b, a4Var.f10797c, a4Var.f10798d, a4Var.f10799e);
            if (!fileA.exists()) {
                throw new cz(String.format("Cannot find metadata files for slice %s.", a4Var.f10799e), a4Var.f11057a);
            }
            try {
                if (!y2.a(z3.a(file, fileA)).equals(a4Var.f10800f)) {
                    throw new cz(String.format("Verification failed for slice %s.", a4Var.f10799e), a4Var.f11057a);
                }
                f10814b.d("Verification of slice %s of pack %s successful.", a4Var.f10799e, a4Var.f11058b);
            } catch (IOException e10) {
                throw new cz(String.format("Could not digest file during verification for slice %s.", a4Var.f10799e), e10, a4Var.f11057a);
            } catch (NoSuchAlgorithmException e11) {
                throw new cz("SHA256 algorithm not supported.", e11, a4Var.f11057a);
            }
        } catch (IOException e12) {
            throw new cz(String.format("Could not reconstruct slice archive during verification for slice %s.", a4Var.f10799e), e12, a4Var.f11057a);
        }
    }

    public final void a(a4 a4Var) {
        File fileB = this.f10815a.B(a4Var.f11058b, a4Var.f10797c, a4Var.f10798d, a4Var.f10799e);
        if (!fileB.exists()) {
            throw new cz(String.format("Cannot find unverified files for slice %s.", a4Var.f10799e), a4Var.f11057a);
        }
        b(a4Var, fileB);
        File fileC = this.f10815a.C(a4Var.f11058b, a4Var.f10797c, a4Var.f10798d, a4Var.f10799e);
        if (!fileC.exists()) {
            fileC.mkdirs();
        }
        if (!fileB.renameTo(fileC)) {
            throw new cz(String.format("Failed to move slice %s after verification.", a4Var.f10799e), a4Var.f11057a);
        }
    }
}
