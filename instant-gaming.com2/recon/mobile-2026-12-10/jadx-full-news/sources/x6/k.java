package x6;

import b7.u;
import b7.v;
import b7.w;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends w6.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.l f18489d = w6.l.b(new w6.l.b() { // from class: x6.j
        @Override // w6.l.b
        public final Object a(p6.f fVar) {
            return new y6.c((i) fVar);
        }
    }, i.class, g.class);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends w6.m {
        a(Class cls) {
            super(cls);
        }

        @Override // w6.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p6.m a(u uVar) throws GeneralSecurityException {
            HashType hashTypeU = uVar.W().U();
            SecretKeySpec secretKeySpec = new SecretKeySpec(uVar.V().w(), "HMAC");
            int iV = uVar.W().V();
            int i10 = c.f18491a[hashTypeU.ordinal()];
            if (i10 == 1) {
                return new c7.o(new c7.n("HMACSHA1", secretKeySpec), iV);
            }
            if (i10 == 2) {
                return new c7.o(new c7.n("HMACSHA224", secretKeySpec), iV);
            }
            if (i10 == 3) {
                return new c7.o(new c7.n("HMACSHA256", secretKeySpec), iV);
            }
            if (i10 == 4) {
                return new c7.o(new c7.n("HMACSHA384", secretKeySpec), iV);
            }
            if (i10 == 5) {
                return new c7.o(new c7.n("HMACSHA512", secretKeySpec), iV);
            }
            throw new GeneralSecurityException("unknown hash");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends w6.d.a {
        b(Class cls) {
            super(cls);
        }

        @Override // w6.d.a
        public Map c() {
            HashMap map = new HashMap();
            HashType hashType = HashType.SHA256;
            KeyTemplate.OutputPrefixType outputPrefixType = KeyTemplate.OutputPrefixType.TINK;
            map.put("HMAC_SHA256_128BITTAG", k.m(32, 16, hashType, outputPrefixType));
            KeyTemplate.OutputPrefixType outputPrefixType2 = KeyTemplate.OutputPrefixType.RAW;
            map.put("HMAC_SHA256_128BITTAG_RAW", k.m(32, 16, hashType, outputPrefixType2));
            map.put("HMAC_SHA256_256BITTAG", k.m(32, 32, hashType, outputPrefixType));
            map.put("HMAC_SHA256_256BITTAG_RAW", k.m(32, 32, hashType, outputPrefixType2));
            HashType hashType2 = HashType.SHA512;
            map.put("HMAC_SHA512_128BITTAG", k.m(64, 16, hashType2, outputPrefixType));
            map.put("HMAC_SHA512_128BITTAG_RAW", k.m(64, 16, hashType2, outputPrefixType2));
            map.put("HMAC_SHA512_256BITTAG", k.m(64, 32, hashType2, outputPrefixType));
            map.put("HMAC_SHA512_256BITTAG_RAW", k.m(64, 32, hashType2, outputPrefixType2));
            map.put("HMAC_SHA512_512BITTAG", k.m(64, 64, hashType2, outputPrefixType));
            map.put("HMAC_SHA512_512BITTAG_RAW", k.m(64, 64, hashType2, outputPrefixType2));
            return Collections.unmodifiableMap(map);
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public u a(v vVar) {
            return (u) u.Y().s(k.this.n()).r(vVar.V()).q(ByteString.h(c7.p.c(vVar.U()))).h();
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public v d(ByteString byteString) {
            return v.X(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(v vVar) throws GeneralSecurityException {
            if (vVar.U() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            k.r(vVar.V());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18491a;

        static {
            int[] iArr = new int[HashType.values().length];
            f18491a = iArr;
            try {
                iArr[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18491a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18491a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18491a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18491a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public k() {
        super(u.class, new a(p6.m.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static w6.d.a.C0265a m(int i10, int i11, HashType hashType, KeyTemplate.OutputPrefixType outputPrefixType) {
        return new w6.d.a.C0265a((v) v.W().r((w) w.W().q(hashType).r(i11).h()).q(i10).h(), outputPrefixType);
    }

    public static void p(boolean z10) {
        com.google.crypto.tink.h.l(new k(), z10);
        n.c();
        w6.h.c().d(f18489d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(w wVar) throws GeneralSecurityException {
        if (wVar.V() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i10 = c.f18491a[wVar.U().ordinal()];
        if (i10 == 1) {
            if (wVar.V() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i10 == 2) {
            if (wVar.V() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i10 == 3) {
            if (wVar.V() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i10 == 4) {
            if (wVar.V() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i10 != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (wVar.V() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // w6.d
    public TinkFipsUtil.AlgorithmFipsCompatibility a() {
        return TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // w6.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // w6.d
    public w6.d.a f() {
        return new b(v.class);
    }

    @Override // w6.d
    public KeyData.KeyMaterialType g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    public int n() {
        return 0;
    }

    @Override // w6.d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public u h(ByteString byteString) {
        return u.Z(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
    }

    @Override // w6.d
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void j(u uVar) throws GeneralSecurityException {
        c7.r.c(uVar.X(), n());
        if (uVar.V().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        r(uVar.W());
    }
}
