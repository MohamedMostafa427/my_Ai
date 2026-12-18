package c7;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements p6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f6481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p6.m f6482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6483c;

    public h(l lVar, p6.m mVar, int i10) {
        this.f6481a = lVar;
        this.f6482b = mVar;
        this.f6483c = i10;
    }

    @Override // p6.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArrA = this.f6481a.a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return f.a(bArrA, this.f6482b.b(f.a(bArr2, bArrA, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // p6.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f6483c;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i10);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - this.f6483c, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f6482b.a(bArrCopyOfRange2, f.a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        return this.f6481a.b(bArrCopyOfRange);
    }
}
