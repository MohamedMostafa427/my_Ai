package q6;

import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class h0 extends w6.d {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends w6.m {
        a(Class cls) {
            super(cls);
        }

        @Override // w6.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p6.a a(b7.f0 f0Var) {
            return new c7.s(f0Var.T().w());
        }
    }

    h0() {
        super(b7.f0.class, new a(p6.a.class));
    }

    public static void m(boolean z10) {
        com.google.crypto.tink.h.l(new h0(), z10);
        k0.c();
    }

    @Override // w6.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    @Override // w6.d
    public w6.d.a f() {
        return new b(b7.g0.class);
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
    public b7.f0 h(ByteString byteString) {
        return b7.f0.W(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
    }

    @Override // w6.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(b7.f0 f0Var) throws GeneralSecurityException {
        c7.r.c(f0Var.U(), k());
        if (f0Var.T().size() != 32) {
            throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends w6.d.a {
        b(Class cls) {
            super(cls);
        }

        @Override // w6.d.a
        public Map c() {
            HashMap map = new HashMap();
            map.put("XCHACHA20_POLY1305", new w6.d.a.C0266a(b7.g0.R(), KeyTemplate.OutputPrefixType.TINK));
            map.put("XCHACHA20_POLY1305_RAW", new w6.d.a.C0266a(b7.g0.R(), KeyTemplate.OutputPrefixType.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b7.f0 a(b7.g0 g0Var) {
            return (b7.f0) b7.f0.V().r(h0.this.k()).q(ByteString.h(c7.p.c(32))).h();
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b7.g0 d(ByteString byteString) {
            return b7.g0.S(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(b7.g0 g0Var) {
        }
    }
}
