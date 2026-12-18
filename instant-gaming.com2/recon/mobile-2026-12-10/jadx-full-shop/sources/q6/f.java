package q6;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class f extends w6.d {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends w6.m {
        a(Class cls) {
            super(cls);
        }

        @Override // w6.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public c7.l a(b7.f fVar) {
            return new c7.a(fVar.V().w(), fVar.W().T());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends w6.d.a {
        b(Class cls) {
            super(cls);
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b7.f a(b7.g gVar) {
            return (b7.f) b7.f.Y().r(gVar.V()).q(ByteString.h(c7.p.c(gVar.U()))).s(f.this.l()).h();
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b7.g d(ByteString byteString) {
            return b7.g.X(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(b7.g gVar) throws GeneralSecurityException {
            c7.r.a(gVar.U());
            f.this.o(gVar.V());
        }
    }

    f() {
        super(b7.f.class, new a(c7.l.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(b7.h hVar) throws GeneralSecurityException {
        if (hVar.T() < 12 || hVar.T() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }

    @Override // w6.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // w6.d
    public w6.d.a f() {
        return new b(b7.g.class);
    }

    @Override // w6.d
    public KeyData.KeyMaterialType g() {
        return KeyData.KeyMaterialType.SYMMETRIC;
    }

    public int l() {
        return 0;
    }

    @Override // w6.d
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public b7.f h(ByteString byteString) {
        return b7.f.Z(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
    }

    @Override // w6.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(b7.f fVar) {
        c7.r.c(fVar.X(), l());
        c7.r.a(fVar.V().size());
        o(fVar.W());
    }
}
