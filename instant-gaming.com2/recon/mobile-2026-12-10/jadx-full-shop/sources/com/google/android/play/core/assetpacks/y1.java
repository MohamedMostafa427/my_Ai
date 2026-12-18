package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class y1 extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a3 f11221a = new a3();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f11222c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x3 f11223e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private FileOutputStream f11226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private d4 f11227k;

    y1(File file, x3 x3Var) {
        this.f11222c = file;
        this.f11223e = x3Var;
    }

    @Override // java.io.OutputStream
    public final void write(int i10) throws IOException {
        write(new byte[]{(byte) i10}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        byte[] bArr2;
        int i12;
        while (i11 > 0) {
            if (this.f11224h == 0 && this.f11225i == 0) {
                int iB = this.f11221a.b(bArr, i10, i11);
                if (iB == -1) {
                    return;
                }
                i10 += iB;
                i11 -= iB;
                d4 d4VarC = this.f11221a.c();
                this.f11227k = d4VarC;
                if (d4VarC.d()) {
                    this.f11224h = 0L;
                    this.f11223e.l(this.f11227k.f(), 0, this.f11227k.f().length);
                    this.f11225i = this.f11227k.f().length;
                } else if (this.f11227k.h() && !this.f11227k.g()) {
                    this.f11223e.j(this.f11227k.f());
                    File file = new File(this.f11222c, this.f11227k.c());
                    file.getParentFile().mkdirs();
                    this.f11224h = this.f11227k.b();
                    this.f11226j = new FileOutputStream(file);
                } else {
                    byte[] bArrF = this.f11227k.f();
                    this.f11223e.l(bArrF, 0, bArrF.length);
                    this.f11224h = this.f11227k.b();
                }
            }
            int i13 = i10;
            int iMin = i11;
            if (this.f11227k.g()) {
                i11 = iMin;
                bArr = bArr;
                i10 = i13;
            } else {
                long j10 = iMin;
                if (this.f11227k.d()) {
                    bArr2 = bArr;
                    this.f11223e.e(this.f11225i, bArr2, i13, iMin);
                    i12 = iMin;
                    this.f11225i += j10;
                } else {
                    bArr2 = bArr;
                    i12 = iMin;
                    if (this.f11227k.h()) {
                        iMin = (int) Math.min(j10, this.f11224h);
                        this.f11226j.write(bArr2, i13, iMin);
                        long j11 = this.f11224h - ((long) iMin);
                        this.f11224h = j11;
                        if (j11 == 0) {
                            this.f11226j.close();
                        }
                    } else {
                        iMin = (int) Math.min(j10, this.f11224h);
                        this.f11223e.e((((long) this.f11227k.f().length) + this.f11227k.b()) - this.f11224h, bArr2, i13, iMin);
                        this.f11224h -= (long) iMin;
                    }
                }
                i10 = i13 + iMin;
                i11 = i12 - iMin;
                bArr = bArr2;
            }
        }
    }
}
