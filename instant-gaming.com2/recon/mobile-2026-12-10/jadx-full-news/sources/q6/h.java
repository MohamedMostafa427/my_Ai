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
public final class h extends w6.d {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends w6.m {
        a(Class cls) {
            super(cls);
        }

        @Override // w6.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p6.a a(b7.i iVar) {
            return new c7.b(iVar.U().w(), iVar.V().T());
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
            KeyTemplate.OutputPrefixType outputPrefixType = KeyTemplate.OutputPrefixType.TINK;
            map.put("AES128_EAX", h.l(16, 16, outputPrefixType));
            KeyTemplate.OutputPrefixType outputPrefixType2 = KeyTemplate.OutputPrefixType.RAW;
            map.put("AES128_EAX_RAW", h.l(16, 16, outputPrefixType2));
            map.put("AES256_EAX", h.l(32, 16, outputPrefixType));
            map.put("AES256_EAX_RAW", h.l(32, 16, outputPrefixType2));
            return Collections.unmodifiableMap(map);
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b7.i a(b7.j jVar) {
            return (b7.i) b7.i.X().q(ByteString.h(c7.p.c(jVar.T()))).r(jVar.U()).s(h.this.m()).h();
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b7.j d(ByteString byteString) {
            return b7.j.W(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(b7.j jVar) throws GeneralSecurityException {
            c7.r.a(jVar.T());
            if (jVar.U().T() != 12 && jVar.U().T() != 16) {
                throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
            }
        }
    }

    h() {
        super(b7.i.class, new a(p6.a.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static w6.d.a.C0265a l(int i10, int i11, KeyTemplate.OutputPrefixType outputPrefixType) {
        return new w6.d.a.C0265a((b7.j) b7.j.V().q(i10).r((b7.k) b7.k.U().q(i11).h()).h(), outputPrefixType);
    }

    public static void o(boolean z10) {
        com.google.crypto.tink.h.l(new h(), z10);
        n.c();
    }

    @Override // w6.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // w6.d
    public w6.d.a f() {
        return new b(b7.j.class);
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
    public b7.i h(ByteString byteString) {
        return b7.i.Y(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
    }

    @Override // w6.d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void j(b7.i iVar) throws GeneralSecurityException {
        c7.r.c(iVar.W(), m());
        c7.r.a(iVar.U().size());
        if (iVar.V().T() != 12 && iVar.V().T() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
