package w6;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.a f17971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteString f17972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final KeyData.KeyMaterialType f17973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final OutputPrefixType f17974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Integer f17975f;

    private o(String str, ByteString byteString, KeyData.KeyMaterialType keyMaterialType, OutputPrefixType outputPrefixType, Integer num) {
        this.f17970a = str;
        this.f17971b = s.e(str);
        this.f17972c = byteString;
        this.f17973d = keyMaterialType;
        this.f17974e = outputPrefixType;
        this.f17975f = num;
    }

    public static o b(String str, ByteString byteString, KeyData.KeyMaterialType keyMaterialType, OutputPrefixType outputPrefixType, Integer num) throws GeneralSecurityException {
        if (outputPrefixType == OutputPrefixType.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new o(str, byteString, keyMaterialType, outputPrefixType, num);
    }

    @Override // w6.q
    public d7.a a() {
        return this.f17971b;
    }

    public Integer c() {
        return this.f17975f;
    }

    public KeyData.KeyMaterialType d() {
        return this.f17973d;
    }

    public OutputPrefixType e() {
        return this.f17974e;
    }

    public String f() {
        return this.f17970a;
    }

    public ByteString g() {
        return this.f17972c;
    }
}
