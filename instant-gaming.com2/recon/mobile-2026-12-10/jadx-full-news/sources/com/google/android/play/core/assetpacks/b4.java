package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class b4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c6.f0 f10800b = new c6.f0("VerifySliceTaskHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f10801a;

    b4(k0 k0Var) {
        this.f10801a = k0Var;
    }

    private final void b(a4 a4Var, File file) {
        try {
            File fileA = this.f10801a.A(a4Var.f11044b, a4Var.f10783c, a4Var.f10784d, a4Var.f10785e);
            if (!fileA.exists()) {
                throw new cz(String.format("Cannot find metadata files for slice %s.", a4Var.f10785e), a4Var.f11043a);
            }
            try {
                if (!y2.a(z3.a(file, fileA)).equals(a4Var.f10786f)) {
                    throw new cz(String.format("Verification failed for slice %s.", a4Var.f10785e), a4Var.f11043a);
                }
                f10800b.d("Verification of slice %s of pack %s successful.", a4Var.f10785e, a4Var.f11044b);
            } catch (IOException e10) {
                throw new cz(String.format("Could not digest file during verification for slice %s.", a4Var.f10785e), e10, a4Var.f11043a);
            } catch (NoSuchAlgorithmException e11) {
                throw new cz("SHA256 algorithm not supported.", e11, a4Var.f11043a);
            }
        } catch (IOException e12) {
            throw new cz(String.format("Could not reconstruct slice archive during verification for slice %s.", a4Var.f10785e), e12, a4Var.f11043a);
        }
    }

    public final void a(a4 a4Var) {
        File fileB = this.f10801a.B(a4Var.f11044b, a4Var.f10783c, a4Var.f10784d, a4Var.f10785e);
        if (!fileB.exists()) {
            throw new cz(String.format("Cannot find unverified files for slice %s.", a4Var.f10785e), a4Var.f11043a);
        }
        b(a4Var, fileB);
        File fileC = this.f10801a.C(a4Var.f11044b, a4Var.f10783c, a4Var.f10784d, a4Var.f10785e);
        if (!fileC.exists()) {
            fileC.mkdirs();
        }
        if (!fileB.renameTo(fileC)) {
            throw new cz(String.format("Failed to move slice %s after verification.", a4Var.f10785e), a4Var.f11043a);
        }
    }
}
