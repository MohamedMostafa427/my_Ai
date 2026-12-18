package q6;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 implements p6.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f16908c = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b7.x f16909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p6.a f16910b;

    public e0(b7.x xVar, p6.a aVar) {
        this.f16909a = xVar;
        this.f16910b = aVar;
    }

    private byte[] c(byte[] bArr, byte[] bArr2) {
        return ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }

    @Override // p6.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArrF = com.google.crypto.tink.h.j(this.f16909a).f();
        return c(this.f16910b.a(bArrF, f16908c), ((p6.a) com.google.crypto.tink.h.g(this.f16909a.W(), bArrF, p6.a.class)).a(bArr, bArr2));
    }

    @Override // p6.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i10 = byteBufferWrap.getInt();
            if (i10 <= 0 || i10 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i10];
            byteBufferWrap.get(bArr3, 0, i10);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((p6.a) com.google.crypto.tink.h.g(this.f16909a.W(), this.f16910b.b(bArr3, f16908c), p6.a.class)).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e12) {
            e = e12;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
