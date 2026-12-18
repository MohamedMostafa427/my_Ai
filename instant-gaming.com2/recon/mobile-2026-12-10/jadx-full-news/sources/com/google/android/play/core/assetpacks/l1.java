package com.google.android.play.core.assetpacks;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SequenceInputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class l1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c6.f0 f10967g = new c6.f0("ExtractChunkTaskHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f10968a = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k0 f10969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z1 f10970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k3 f10971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c6.m f10972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c6.m f10973f;

    l1(k0 k0Var, c6.m mVar, c6.m mVar2, z1 z1Var, k3 k3Var) {
        this.f10969b = k0Var;
        this.f10972e = mVar;
        this.f10973f = mVar2;
        this.f10970c = z1Var;
        this.f10971d = k3Var;
    }

    private final File b(k1 k1Var) {
        File fileB = this.f10969b.B(k1Var.f11044b, k1Var.f10946c, k1Var.f10947d, k1Var.f10949f);
        if (!fileB.exists()) {
            fileB.mkdirs();
        }
        return fileB;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0164  */
    public final void a(k1 k1Var) {
        InputStream sequenceInputStream;
        d4 d4VarB;
        File fileC;
        long length;
        int iMin;
        int iMax;
        k0 k0Var = this.f10969b;
        String str = k1Var.f11044b;
        int i10 = k1Var.f10946c;
        long j10 = k1Var.f10947d;
        String str2 = k1Var.f10949f;
        x3 x3Var = new x3(k0Var, str, i10, j10, str2);
        File fileA = k0Var.A(str, i10, j10, str2);
        if (!fileA.exists()) {
            fileA.mkdirs();
        }
        try {
            InputStream inputStream = k1Var.f10955l;
            InputStream gZIPInputStream = k1Var.f10950g != 1 ? inputStream : new GZIPInputStream(inputStream, UserMetadata.MAX_INTERNAL_KEY_SIZE);
            try {
                if (k1Var.f10951h > 0) {
                    w3 w3VarB = x3Var.b();
                    int iB = w3VarB.b();
                    int i11 = k1Var.f10951h;
                    if (iB != i11 - 1) {
                        throw new cz(String.format("Trying to resume with chunk number %s when previously processed chunk was number %s.", Integer.valueOf(i11), Integer.valueOf(w3VarB.b())), k1Var.f11043a);
                    }
                    int iA = w3VarB.a();
                    if (iA == 1) {
                        f10967g.a("Resuming zip entry from last chunk during file %s.", w3VarB.e());
                        File file = new File(w3VarB.e());
                        if (!file.exists()) {
                            throw new cz("Partial file specified in checkpoint does not exist. Corrupt directory.", k1Var.f11043a);
                        }
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                        randomAccessFile.seek(w3VarB.c());
                        long jD = w3VarB.d();
                        do {
                            iMin = (int) Math.min(jD, 8192L);
                            iMax = Math.max(gZIPInputStream.read(this.f10968a, 0, iMin), 0);
                            if (iMax > 0) {
                                randomAccessFile.write(this.f10968a, 0, iMax);
                            }
                            jD -= (long) iMax;
                            if (jD <= 0) {
                                break;
                            }
                        } while (iMax > 0);
                        long length2 = randomAccessFile.length();
                        randomAccessFile.close();
                        if (iMax != iMin) {
                            f10967g.a("Chunk has ended while resuming the previous chunks file content.", new Object[0]);
                            x3Var.g(file.getCanonicalPath(), length2, jD, k1Var.f10951h);
                        } else {
                            sequenceInputStream = gZIPInputStream;
                        }
                    } else if (iA == 2) {
                        f10967g.a("Resuming zip entry from last chunk during local file header.", new Object[0]);
                        File fileY = this.f10969b.y(k1Var.f11044b, k1Var.f10946c, k1Var.f10947d, k1Var.f10949f);
                        if (!fileY.exists()) {
                            throw new cz("Checkpoint extension file not found.", k1Var.f11043a);
                        }
                        sequenceInputStream = new SequenceInputStream(new FileInputStream(fileY), gZIPInputStream);
                    } else {
                        if (iA != 3) {
                            throw new cz(String.format("Slice checkpoint file corrupt. Unexpected FileExtractionStatus %s.", Integer.valueOf(w3VarB.a())), k1Var.f11043a);
                        }
                        f10967g.a("Resuming central directory from last chunk.", new Object[0]);
                        x3Var.d(gZIPInputStream, w3VarB.c());
                        if (!k1Var.a()) {
                            throw new cz("Chunk has ended twice during central directory. This should not be possible with chunk sizes of 50MB.", k1Var.f11043a);
                        }
                    }
                    sequenceInputStream = null;
                } else {
                    sequenceInputStream = gZIPInputStream;
                }
                if (sequenceInputStream != null) {
                    d1 d1Var = new d1(sequenceInputStream);
                    File fileB = b(k1Var);
                    do {
                        d4VarB = d1Var.b();
                        if (!d4VarB.e() && !d1Var.d()) {
                            if (!d4VarB.h() || d4VarB.g()) {
                                x3Var.k(d4VarB.f(), d1Var);
                            } else {
                                x3Var.j(d4VarB.f());
                                File file2 = new File(fileB, d4VarB.c());
                                file2.getParentFile().mkdirs();
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                int i12 = d1Var.read(this.f10968a, 0, UserMetadata.MAX_INTERNAL_KEY_SIZE);
                                while (i12 > 0) {
                                    fileOutputStream.write(this.f10968a, 0, i12);
                                    i12 = d1Var.read(this.f10968a, 0, UserMetadata.MAX_INTERNAL_KEY_SIZE);
                                }
                                fileOutputStream.close();
                            }
                        }
                        if (d1Var.e()) {
                            break;
                        }
                    } while (!d1Var.d());
                    if (d1Var.d()) {
                        f10967g.a("Writing central directory metadata.", new Object[0]);
                        x3Var.k(d4VarB.f(), sequenceInputStream);
                    }
                    if (!k1Var.a()) {
                        if (d4VarB.e()) {
                            f10967g.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                            x3Var.h(d4VarB.f(), k1Var.f10951h);
                        } else if (d1Var.d()) {
                            f10967g.a("Writing slice checkpoint for central directory.", new Object[0]);
                            x3Var.f(k1Var.f10951h);
                        } else {
                            if (d4VarB.a() == 0) {
                                f10967g.a("Writing slice checkpoint for partial file.", new Object[0]);
                                fileC = new File(b(k1Var), d4VarB.c());
                                length = d4VarB.b() - d1Var.a();
                                if (fileC.length() != length) {
                                    throw new cz("Partial file is of unexpected size.");
                                }
                            } else {
                                f10967g.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                fileC = x3Var.c();
                                length = fileC.length();
                            }
                            x3Var.g(fileC.getCanonicalPath(), length, d1Var.a(), k1Var.f10951h);
                        }
                    }
                }
                gZIPInputStream.close();
                if (k1Var.a()) {
                    try {
                        x3Var.i(k1Var.f10951h);
                    } catch (IOException e10) {
                        f10967g.b("Writing extraction finished checkpoint failed with %s.", e10.getMessage());
                        throw new cz("Writing extraction finished checkpoint failed.", e10, k1Var.f11043a);
                    }
                }
                f10967g.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(k1Var.f10951h), k1Var.f10949f, k1Var.f11044b, Integer.valueOf(k1Var.f11043a));
                ((t4) this.f10972e.a()).e(k1Var.f11043a, k1Var.f11044b, k1Var.f10949f, k1Var.f10951h);
                try {
                    k1Var.f10955l.close();
                } catch (IOException unused) {
                    f10967g.e("Could not close file for chunk %s of slice %s of pack %s.", Integer.valueOf(k1Var.f10951h), k1Var.f10949f, k1Var.f11044b);
                }
                if (k1Var.f10954k == 3) {
                    f0 f0Var = (f0) this.f10973f.a();
                    String str3 = k1Var.f11044b;
                    long j11 = k1Var.f10953j;
                    f0Var.b(AssetPackState.a(str3, 3, 0, j11, j11, this.f10970c.b(str3, k1Var), 1, k1Var.f10948e, this.f10971d.a(k1Var.f11044b)));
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
        } catch (IOException e11) {
            f10967g.b("IOException during extraction %s.", e11.getMessage());
            throw new cz(String.format("Error extracting chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(k1Var.f10951h), k1Var.f10949f, k1Var.f11044b, Integer.valueOf(k1Var.f11043a)), e11, k1Var.f11043a);
        }
    }
}
