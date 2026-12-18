package com.google.android.play.core.assetpacks;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class p3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c6.f0 f11059c = new c6.f0("PatchSliceTaskHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f11060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c6.m f11061b;

    p3(k0 k0Var, c6.m mVar) {
        this.f11060a = k0Var;
        this.f11061b = mVar;
    }

    public final void a(o3 o3Var) {
        k0 k0Var = this.f11060a;
        String str = o3Var.f11058b;
        int i10 = o3Var.f11037c;
        long j10 = o3Var.f11038d;
        File fileT = k0Var.t(str, i10, j10);
        File file = new File(k0Var.u(str, i10, j10), o3Var.f11042h);
        try {
            InputStream inputStream = o3Var.f11044j;
            InputStream gZIPInputStream = o3Var.f11041g != 2 ? inputStream : new GZIPInputStream(inputStream, UserMetadata.MAX_INTERNAL_KEY_SIZE);
            try {
                n0 n0Var = new n0(fileT, file);
                File fileB = this.f11060a.B(o3Var.f11058b, o3Var.f11039e, o3Var.f11040f, o3Var.f11042h);
                if (!fileB.exists()) {
                    fileB.mkdirs();
                }
                x3 x3Var = new x3(this.f11060a, o3Var.f11058b, o3Var.f11039e, o3Var.f11040f, o3Var.f11042h);
                c6.i.a(n0Var, gZIPInputStream, new y1(fileB, x3Var), o3Var.f11043i);
                x3Var.i(0);
                gZIPInputStream.close();
                f11059c.d("Patching and extraction finished for slice %s of pack %s.", o3Var.f11042h, o3Var.f11058b);
                ((t4) this.f11061b.a()).e(o3Var.f11057a, o3Var.f11058b, o3Var.f11042h, 0);
                try {
                    o3Var.f11044j.close();
                } catch (IOException unused) {
                    f11059c.e("Could not close file for slice %s of pack %s.", o3Var.f11042h, o3Var.f11058b);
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
            f11059c.b("IOException during patching %s.", e10.getMessage());
            throw new cz(String.format("Error patching slice %s of pack %s.", o3Var.f11042h, o3Var.f11058b), e10, o3Var.f11057a);
        }
    }
}
