package com.google.android.play.core.assetpacks;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class p3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c6.f0 f11045c = new c6.f0("PatchSliceTaskHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f11046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c6.m f11047b;

    p3(k0 k0Var, c6.m mVar) {
        this.f11046a = k0Var;
        this.f11047b = mVar;
    }

    public final void a(o3 o3Var) {
        k0 k0Var = this.f11046a;
        String str = o3Var.f11044b;
        int i10 = o3Var.f11023c;
        long j10 = o3Var.f11024d;
        File fileT = k0Var.t(str, i10, j10);
        File file = new File(k0Var.u(str, i10, j10), o3Var.f11028h);
        try {
            InputStream inputStream = o3Var.f11030j;
            InputStream gZIPInputStream = o3Var.f11027g != 2 ? inputStream : new GZIPInputStream(inputStream, UserMetadata.MAX_INTERNAL_KEY_SIZE);
            try {
                n0 n0Var = new n0(fileT, file);
                File fileB = this.f11046a.B(o3Var.f11044b, o3Var.f11025e, o3Var.f11026f, o3Var.f11028h);
                if (!fileB.exists()) {
                    fileB.mkdirs();
                }
                x3 x3Var = new x3(this.f11046a, o3Var.f11044b, o3Var.f11025e, o3Var.f11026f, o3Var.f11028h);
                c6.i.a(n0Var, gZIPInputStream, new y1(fileB, x3Var), o3Var.f11029i);
                x3Var.i(0);
                gZIPInputStream.close();
                f11045c.d("Patching and extraction finished for slice %s of pack %s.", o3Var.f11028h, o3Var.f11044b);
                ((t4) this.f11047b.a()).e(o3Var.f11043a, o3Var.f11044b, o3Var.f11028h, 0);
                try {
                    o3Var.f11030j.close();
                } catch (IOException unused) {
                    f11045c.e("Could not close file for slice %s of pack %s.", o3Var.f11028h, o3Var.f11044b);
                }
            } catch (Throwable th) {
                try {
                    gZIPInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (IOException e10) {
            f11045c.b("IOException during patching %s.", e10.getMessage());
            throw new cz(String.format("Error patching slice %s of pack %s.", o3Var.f11028h, o3Var.f11044b), e10, o3Var.f11043a);
        }
    }
}
