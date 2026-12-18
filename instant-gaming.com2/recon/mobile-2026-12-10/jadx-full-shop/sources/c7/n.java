package c7;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements a7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f6499e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal f6500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Key f6502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6503d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mac initialValue() {
            try {
                Mac mac = (Mac) i.f6485c.a(n.this.f6501b);
                mac.init(n.this.f6502c);
                return mac;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public n(String str, Key key) throws GeneralSecurityException {
        a aVar = new a();
        this.f6500a = aVar;
        if (!f6499e.a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f6501b = str;
        this.f6502c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.getClass();
        switch (str) {
            case "HMACSHA1":
                this.f6503d = 20;
                break;
            case "HMACSHA224":
                this.f6503d = 28;
                break;
            case "HMACSHA256":
                this.f6503d = 32;
                break;
            case "HMACSHA384":
                this.f6503d = 48;
                break;
            case "HMACSHA512":
                this.f6503d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: " + str);
        }
        aVar.get();
    }

    @Override // a7.a
    public byte[] a(byte[] bArr, int i10) throws InvalidAlgorithmParameterException {
        if (i10 > this.f6503d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        ((Mac) this.f6500a.get()).update(bArr);
        return Arrays.copyOf(((Mac) this.f6500a.get()).doFinal(), i10);
    }
}
