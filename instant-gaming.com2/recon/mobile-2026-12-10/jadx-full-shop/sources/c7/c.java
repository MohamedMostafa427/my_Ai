package c7;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p6.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f6455b = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r6.b f6456a;

    public c(byte[] bArr) throws GeneralSecurityException {
        if (!f6455b.a()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f6456a = new r6.b(bArr, true);
    }

    @Override // p6.a
    public byte[] a(byte[] bArr, byte[] bArr2) {
        return this.f6456a.b(p.c(12), bArr, bArr2);
    }

    @Override // p6.a
    public byte[] b(byte[] bArr, byte[] bArr2) {
        return this.f6456a.a(Arrays.copyOf(bArr, 12), bArr, bArr2);
    }
}
