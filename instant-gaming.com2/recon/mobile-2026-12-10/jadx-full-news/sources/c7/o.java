package c7;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class o implements p6.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a7.a f6492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6493b;

    public o(a7.a aVar, int i10) throws InvalidAlgorithmParameterException {
        this.f6492a = aVar;
        this.f6493b = i10;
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
        return this.f6492a.a(bArr, this.f6493b);
    }
}
