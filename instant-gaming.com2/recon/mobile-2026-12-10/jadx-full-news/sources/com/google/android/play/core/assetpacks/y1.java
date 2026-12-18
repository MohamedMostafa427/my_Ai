package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class y1 extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a3 f11207a = new a3();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f11208c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x3 f11209e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private FileOutputStream f11212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private d4 f11213k;

    y1(File file, x3 x3Var) {
        this.f11208c = file;
        this.f11209e = x3Var;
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
            if (this.f11210h == 0 && this.f11211i == 0) {
                int iB = this.f11207a.b(bArr, i10, i11);
                if (iB == -1) {
                    return;
                }
                i10 += iB;
                i11 -= iB;
                d4 d4VarC = this.f11207a.c();
                this.f11213k = d4VarC;
                if (d4VarC.d()) {
                    this.f11210h = 0L;
                    this.f11209e.l(this.f11213k.f(), 0, this.f11213k.f().length);
                    this.f11211i = this.f11213k.f().length;
                } else if (this.f11213k.h() && !this.f11213k.g()) {
                    this.f11209e.j(this.f11213k.f());
                    File file = new File(this.f11208c, this.f11213k.c());
                    file.getParentFile().mkdirs();
                    this.f11210h = this.f11213k.b();
                    this.f11212j = new FileOutputStream(file);
                } else {
                    byte[] bArrF = this.f11213k.f();
                    this.f11209e.l(bArrF, 0, bArrF.length);
                    this.f11210h = this.f11213k.b();
                }
            }
            int i13 = i10;
            int iMin = i11;
            if (this.f11213k.g()) {
                i11 = iMin;
                bArr = bArr;
                i10 = i13;
            } else {
                long j10 = iMin;
                if (this.f11213k.d()) {
                    bArr2 = bArr;
                    this.f11209e.e(this.f11211i, bArr2, i13, iMin);
                    i12 = iMin;
                    this.f11211i += j10;
                } else {
                    bArr2 = bArr;
                    i12 = iMin;
                    if (this.f11213k.h()) {
                        iMin = (int) Math.min(j10, this.f11210h);
                        this.f11212j.write(bArr2, i13, iMin);
                        long j11 = this.f11210h - ((long) iMin);
                        this.f11210h = j11;
                        if (j11 == 0) {
                            this.f11212j.close();
                        }
                    } else {
                        iMin = (int) Math.min(j10, this.f11210h);
                        this.f11209e.e((((long) this.f11213k.f().length) + this.f11213k.b()) - this.f11210h, bArr2, i13, iMin);
                        this.f11210h -= (long) iMin;
                    }
                }
                i10 = i13 + iMin;
                i11 = i12 - iMin;
                bArr = bArr2;
            }
        }
    }
}
