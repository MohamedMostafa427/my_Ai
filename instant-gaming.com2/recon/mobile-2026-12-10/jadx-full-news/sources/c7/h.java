package c7;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements p6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f6468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p6.m f6469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6470c;

    public h(l lVar, p6.m mVar, int i10) {
        this.f6468a = lVar;
        this.f6469b = mVar;
        this.f6470c = i10;
    }

    @Override // p6.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArrA = this.f6468a.a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return f.a(bArrA, this.f6469b.b(f.a(bArr2, bArrA, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // p6.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f6470c;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i10);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - this.f6470c, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f6469b.a(bArrCopyOfRange2, f.a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        return this.f6468a.b(bArrCopyOfRange);
    }
}
