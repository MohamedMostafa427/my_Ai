package c7;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements a7.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f6482d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f6483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f6484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f6485c;

    public m(byte[] bArr) throws GeneralSecurityException {
        r.a(bArr.length);
        this.f6483a = new SecretKeySpec(bArr, "AES");
        b();
    }

    private void b() throws GeneralSecurityException {
        Cipher cipherC = c();
        cipherC.init(1, this.f6483a);
        byte[] bArrB = y6.a.b(cipherC.doFinal(new byte[16]));
        this.f6484b = bArrB;
        this.f6485c = y6.a.b(bArrB);
    }

    private static Cipher c() throws GeneralSecurityException {
        if (f6482d.a()) {
            return (Cipher) i.f6471b.a("AES/ECB/NoPadding");
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    @Override // a7.a
    public byte[] a(byte[] bArr, int i10) throws GeneralSecurityException {
        if (i10 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherC = c();
        cipherC.init(1, this.f6483a);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        byte[] bArrD = iMax * 16 == bArr.length ? f.d(bArr, (iMax - 1) * 16, this.f6484b, 0, 16) : f.e(y6.a.a(Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length)), this.f6485c);
        byte[] bArrDoFinal = new byte[16];
        for (int i11 = 0; i11 < iMax - 1; i11++) {
            bArrDoFinal = cipherC.doFinal(f.d(bArrDoFinal, 0, bArr, i11 * 16, 16));
        }
        return Arrays.copyOf(cipherC.doFinal(f.e(bArrD, bArrDoFinal)), i10);
    }
}
