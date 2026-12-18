package q6;

import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends w6.d {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends w6.m {
        a(Class cls) {
            super(cls);
        }

        @Override // w6.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p6.a a(b7.d dVar) {
            return new c7.h((c7.l) new f().e(dVar.U(), c7.l.class), (p6.m) new x6.k().e(dVar.V(), p6.m.class), dVar.V().W().V());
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
            map.put("AES128_CTR_HMAC_SHA256", e.m(16, 16, 32, 16, hashType, outputPrefixType));
            KeyTemplate.OutputPrefixType outputPrefixType2 = KeyTemplate.OutputPrefixType.RAW;
            map.put("AES128_CTR_HMAC_SHA256_RAW", e.m(16, 16, 32, 16, hashType, outputPrefixType2));
            map.put("AES256_CTR_HMAC_SHA256", e.m(32, 16, 32, 32, hashType, outputPrefixType));
            map.put("AES256_CTR_HMAC_SHA256_RAW", e.m(32, 16, 32, 32, hashType, outputPrefixType2));
            return Collections.unmodifiableMap(map);
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b7.d a(b7.e eVar) {
            b7.f fVar = (b7.f) new f().f().a(eVar.T());
            return (b7.d) b7.d.X().q(fVar).r((b7.u) new x6.k().f().a(eVar.U())).s(e.this.n()).h();
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b7.e d(ByteString byteString) {
            return b7.e.W(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(b7.e eVar) throws InvalidAlgorithmParameterException {
            new f().f().e(eVar.T());
            new x6.k().f().e(eVar.U());
            c7.r.a(eVar.T().U());
        }
    }

    e() {
        super(b7.d.class, new a(p6.a.class));
    }

    private static b7.e l(int i10, int i11, int i12, int i13, HashType hashType) {
        b7.g gVar = (b7.g) b7.g.W().r((b7.h) b7.h.U().q(i11).h()).q(i10).h();
        return (b7.e) b7.e.V().q(gVar).r((b7.v) b7.v.W().r((b7.w) b7.w.W().q(hashType).r(i13).h()).q(i12).h()).h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static w6.d.a.C0265a m(int i10, int i11, int i12, int i13, HashType hashType, KeyTemplate.OutputPrefixType outputPrefixType) {
        return new w6.d.a.C0265a(l(i10, i11, i12, i13, hashType), outputPrefixType);
    }

    public static void p(boolean z10) {
        com.google.crypto.tink.h.l(new e(), z10);
    }

    @Override // w6.d
    public TinkFipsUtil.AlgorithmFipsCompatibility a() {
        return TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // w6.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // w6.d
    public w6.d.a f() {
        return new b(b7.e.class);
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
    public b7.d h(ByteString byteString) {
        return b7.d.Y(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
    }

    @Override // w6.d
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void j(b7.d dVar) throws GeneralSecurityException {
        c7.r.c(dVar.W(), n());
        new f().j(dVar.U());
        new x6.k().j(dVar.V());
    }
}
