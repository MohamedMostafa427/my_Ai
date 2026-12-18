package q6;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class d0 extends w6.d {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends w6.m {
        a(Class cls) {
            super(cls);
        }

        @Override // w6.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p6.a a(b7.a0 a0Var) {
            String strS = a0Var.T().S();
            return p6.l.a(strS).b(strS);
        }
    }

    d0() {
        super(b7.a0.class, new a(p6.a.class));
    }

    public static void m(boolean z10) {
        com.google.crypto.tink.h.l(new d0(), z10);
    }

    @Override // w6.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @Override // w6.d
    public w6.d.a f() {
        return new b(b7.b0.class);
    }

    @Override // w6.d
    public KeyData.KeyMaterialType g() {
        return KeyData.KeyMaterialType.REMOTE;
    }

    public int k() {
        return 0;
    }

    @Override // w6.d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public b7.a0 h(ByteString byteString) {
        return b7.a0.W(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
    }

    @Override // w6.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(b7.a0 a0Var) throws GeneralSecurityException {
        c7.r.c(a0Var.U(), k());
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends w6.d.a {
        b(Class cls) {
            super(cls);
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b7.a0 a(b7.b0 b0Var) {
            return (b7.a0) b7.a0.V().q(b0Var).r(d0.this.k()).h();
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b7.b0 d(ByteString byteString) {
            return b7.b0.T(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(b7.b0 b0Var) {
        }
    }
}
