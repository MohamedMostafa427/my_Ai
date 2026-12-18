package c7;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class o implements p6.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a7.a f6505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6506b;

    public o(a7.a aVar, int i10) throws InvalidAlgorithmParameterException {
        this.f6505a = aVar;
        this.f6506b = i10;
        if (i10 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        aVar.a(new byte[0], i10);
    }

    @Override // p6.m
    public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!f.b(b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // p6.m
    public byte[] b(byte[] bArr) {
        return this.f6505a.a(bArr, this.f6506b);
    }
}
