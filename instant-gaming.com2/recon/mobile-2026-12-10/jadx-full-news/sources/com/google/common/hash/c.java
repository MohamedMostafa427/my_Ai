package com.google.common.hash;

import com.google.common.base.j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f11362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11364c;

    protected c(int i10) {
        this(i10, i10);
    }

    private void f() {
        g.a(this.f11362a);
        while (this.f11362a.remaining() >= this.f11364c) {
            h(this.f11362a);
        }
        this.f11362a.compact();
    }

    private void g() {
        if (this.f11362a.remaining() < 8) {
            f();
        }
    }

    private e j(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= this.f11362a.remaining()) {
            this.f11362a.put(byteBuffer);
            g();
            return this;
        }
        int iPosition = this.f11363b - this.f11362a.position();
        for (int i10 = 0; i10 < iPosition; i10++) {
            this.f11362a.put(byteBuffer.get());
        }
        f();
        while (byteBuffer.remaining() >= this.f11364c) {
            h(byteBuffer);
        }
        this.f11362a.put(byteBuffer);
        return this;
    }

    @Override // com.google.common.hash.e
    public final e b(byte b10) {
        this.f11362a.put(b10);
        g();
        return this;
    }

    @Override // com.google.common.hash.e
    public final HashCode c() {
        f();
        g.a(this.f11362a);
        if (this.f11362a.remaining() > 0) {
            i(this.f11362a);
            ByteBuffer byteBuffer = this.f11362a;
            g.b(byteBuffer, byteBuffer.limit());
        }
        return e();
    }

    @Override // com.google.common.hash.b
    public final e d(byte[] bArr, int i10, int i11) {
        return j(ByteBuffer.wrap(bArr, i10, i11).order(ByteOrder.LITTLE_ENDIAN));
    }

    protected abstract HashCode e();

    protected abstract void h(ByteBuffer byteBuffer);

    protected abstract void i(ByteBuffer byteBuffer);

    protected c(int i10, int i11) {
        j.d(i11 % i10 == 0);
        this.f11362a = ByteBuffer.allocate(i11 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f11363b = i11;
        this.f11364c = i10;
    }
}
