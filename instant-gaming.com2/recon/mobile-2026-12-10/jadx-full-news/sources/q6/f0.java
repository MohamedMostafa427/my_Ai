package q6;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class f0 extends w6.d {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends w6.m {
        a(Class cls) {
            super(cls);
        }

        @Override // w6.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p6.a a(b7.c0 c0Var) {
            String strT = c0Var.T().T();
            return new e0(c0Var.T().S(), p6.l.a(strT).b(strT));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends w6.d.a {
        b(Class cls) {
            super(cls);
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b7.c0 a(b7.d0 d0Var) {
            return (b7.c0) b7.c0.V().q(d0Var).r(f0.this.k()).h();
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b7.d0 d(ByteString byteString) {
            return b7.d0.V(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(b7.d0 d0Var) throws GeneralSecurityException {
            if (d0Var.T().isEmpty() || !d0Var.U()) {
                throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
            }
        }
    }

    f0() {
        super(b7.c0.class, new a(p6.a.class));
    }

    public static void m(boolean z10) {
        com.google.crypto.tink.h.l(new f0(), z10);
    }

    @Override // w6.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    @Override // w6.d
    public w6.d.a f() {
        return new b(b7.d0.class);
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
    public b7.c0 h(ByteString byteString) {
        return b7.c0.W(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
    }

    @Override // w6.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(b7.c0 c0Var) throws GeneralSecurityException {
        c7.r.c(c0Var.U(), k());
    }
}
