package q6;

import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends w6.d {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends w6.m {
        a(Class cls) {
            super(cls);
        }

        @Override // w6.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public p6.a a(b7.n nVar) {
            return new s6.a(nVar.T().w());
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
            map.put("AES128_GCM_SIV", u.m(16, outputPrefixType));
            KeyTemplate.OutputPrefixType outputPrefixType2 = KeyTemplate.OutputPrefixType.RAW;
            map.put("AES128_GCM_SIV_RAW", u.m(16, outputPrefixType2));
            map.put("AES256_GCM_SIV", u.m(32, outputPrefixType));
            map.put("AES256_GCM_SIV_RAW", u.m(32, outputPrefixType2));
            return Collections.unmodifiableMap(map);
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b7.n a(b7.o oVar) {
            return (b7.n) b7.n.V().q(ByteString.h(c7.p.c(oVar.S()))).r(u.this.n()).h();
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b7.o d(ByteString byteString) {
            return b7.o.U(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
        }

        @Override // w6.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(b7.o oVar) throws InvalidAlgorithmParameterException {
            c7.r.a(oVar.S());
        }
    }

    u() {
        super(b7.n.class, new a(p6.a.class));
    }

    private static boolean l() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static w6.d.a.C0265a m(int i10, KeyTemplate.OutputPrefixType outputPrefixType) {
        return new w6.d.a.C0265a((b7.o) b7.o.T().q(i10).h(), outputPrefixType);
    }

    public static void p(boolean z10) {
        if (l()) {
            com.google.crypto.tink.h.l(new u(), z10);
            x.c();
        }
    }

    @Override // w6.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // w6.d
    public w6.d.a f() {
        return new b(b7.o.class);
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
    public b7.n h(ByteString byteString) {
        return b7.n.W(byteString, com.google.crypto.tink.shaded.protobuf.n.b());
    }

    @Override // w6.d
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void j(b7.n nVar) throws GeneralSecurityException {
        c7.r.c(nVar.U(), n());
        c7.r.a(nVar.T().size());
    }
}
