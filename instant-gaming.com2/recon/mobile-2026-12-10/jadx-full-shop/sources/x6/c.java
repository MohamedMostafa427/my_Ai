package x6;

import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends w6.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.l f18477d = w6.l.b(new w6.l.b() { // from class: x6.b
        @Override // w6.l.b
        public final Object a(p6.f fVar) {
            return new y6.b((a) fVar);
        }
    }, x6.a.class, g.class);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends w6.m {
        a(Class cls) {
            super(cls);
        }

        @Override // w6.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p6.m a(b7.a aVar) {
            return new c7.o(new c7.m(aVar.U().w()), aVar.V().T());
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
            b7.b bVar = (b7.b) b7.b.V().q(32).r((b7.c) b7.c.U().q(16).h()).h();
            KeyTemplate.OutputPrefixType outputPrefixType = KeyTemplate.OutputPrefixType.TINK;
            map.put("AES_CMAC", new w6.d.a.C0266a(bVar, outputPrefixType));
            map.put("AES256_CMAC", new w6.d.a.C0266a((b7.b) b7.b.V().q(32).r((b7.c) b7.c.U().q(16).h()).h(), outputPrefixType));
            map.put("AES256_CMAC_RAW", new w6.d.a.C0266a((b7.b) b7.b.V().q(32).r((b7.c) b7.c.U().q(16).h()).h(), KeyTemplate.OutputPrefixType.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b7.a a(b7.b bVar) {
            return (b7.a) b7.a.X().s(0).q(ByteString.h(c7.p.c(bVar.T()))).r(bVar.U()).h();
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b7.b d(ByteString byteString) {
            return b7.b.W(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(b7.b bVar) throws GeneralSecurityException {
            c.q(bVar.U());
            c.r(bVar.T());
        }
    }

    c() {
        super(b7.a.class, new a(p6.m.class));
    }

    public static void o(boolean z10) {
        com.google.crypto.tink.h.l(new c(), z10);
        f.c();
        w6.h.c().d(f18477d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(b7.c cVar) throws GeneralSecurityException {
        if (cVar.T() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (cVar.T() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(int i10) throws GeneralSecurityException {
        if (i10 != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    @Override // w6.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // w6.d
    public w6.d.a f() {
        return new b(b7.b.class);
    }

    @Override // w6.d
    public KeyData.KeyMaterialType g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    public int m() {
        return 0;
    }

    @Override // w6.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public b7.a h(ByteString byteString) {
        return b7.a.Y(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
    }

    @Override // w6.d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void j(b7.a aVar) throws GeneralSecurityException {
        c7.r.c(aVar.W(), m());
        r(aVar.U().size());
        q(aVar.V());
    }
}
