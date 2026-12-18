package c7;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements a7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f6486e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal f6487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Key f6489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6490d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mac initialValue() {
            try {
                Mac mac = (Mac) i.f6472c.a(n.this.f6488b);
                mac.init(n.this.f6489c);
                return mac;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public n(String str, Key key) throws GeneralSecurityException {
        a aVar = new a();
        this.f6487a = aVar;
        if (!f6486e.a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f6488b = str;
        this.f6489c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.getClass();
        switch (str) {
            case "HMACSHA1":
                this.f6490d = 20;
                break;
            case "HMACSHA224":
                this.f6490d = 28;
                break;
            case "HMACSHA256":
                this.f6490d = 32;
                break;
            case "HMACSHA384":
                this.f6490d = 48;
                break;
            case "HMACSHA512":
                this.f6490d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: " + str);
        }
        aVar.get();
    }

    @Override // a7.a
    public byte[] a(byte[] bArr, int i10) throws InvalidAlgorithmParameterException {
        if (i10 > this.f6490d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        ((Mac) this.f6487a.get()).update(bArr);
        return Arrays.copyOf(((Mac) this.f6487a.get()).doFinal(), i10);
    }
}
