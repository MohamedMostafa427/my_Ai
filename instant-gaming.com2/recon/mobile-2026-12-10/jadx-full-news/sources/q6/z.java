package q6;

import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class z extends w6.d {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends w6.m {
        a(Class cls) {
            super(cls);
        }

        @Override // w6.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p6.a a(b7.r rVar) {
            return new c7.g(rVar.T().w());
        }
    }

    z() {
        super(b7.r.class, new a(p6.a.class));
    }

    public static void m(boolean z10) {
        com.google.crypto.tink.h.l(new z(), z10);
        c0.c();
    }

    @Override // w6.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    @Override // w6.d
    public w6.d.a f() {
        return new b(b7.s.class);
    }

    @Override // w6.d
    public KeyData.KeyMaterialType g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    public int k() {
        return 0;
    }

    @Override // w6.d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public b7.r h(ByteString byteString) {
        return b7.r.W(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
    }

    @Override // w6.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(b7.r rVar) throws GeneralSecurityException {
        c7.r.c(rVar.U(), k());
        if (rVar.T().size() != 32) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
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
            map.put("CHACHA20_POLY1305", new w6.d.a.C0265a(b7.s.R(), KeyTemplate.OutputPrefixType.TINK));
            map.put("CHACHA20_POLY1305_RAW", new w6.d.a.C0265a(b7.s.R(), KeyTemplate.OutputPrefixType.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b7.r a(b7.s sVar) {
            return (b7.r) b7.r.V().r(z.this.k()).q(ByteString.h(c7.p.c(32))).h();
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b7.s d(ByteString byteString) {
            return b7.s.S(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(b7.s sVar) {
        }
    }
}
