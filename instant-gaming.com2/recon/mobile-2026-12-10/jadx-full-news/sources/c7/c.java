package c7;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p6.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f6442b = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r6.b f6443a;

    public c(byte[] bArr) throws GeneralSecurityException {
        if (!f6442b.a()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f6443a = new r6.b(bArr, true);
    }

    @Override // p6.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        return this.f6443a.b(p.c(12), bArr, bArr2);
    }

    @Override // p6.a
    public byte[] b(byte[] bArr, byte[] bArr2) {
        return this.f6443a.a(Arrays.copyOf(bArr, 12), bArr, bArr2);
    }
}
