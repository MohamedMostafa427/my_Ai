package w6;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.a f17986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteString f17987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final KeyData.KeyMaterialType f17988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final OutputPrefixType f17989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Integer f17990f;

    private o(String str, ByteString byteString, KeyData.KeyMaterialType keyMaterialType, OutputPrefixType outputPrefixType, Integer num) {
        this.f17985a = str;
        this.f17986b = s.e(str);
        this.f17987c = byteString;
        this.f17988d = keyMaterialType;
        this.f17989e = outputPrefixType;
        this.f17990f = num;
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
        return this.f17986b;
    }

    public Integer c() {
        return this.f17990f;
    }

    public KeyData.KeyMaterialType d() {
        return this.f17988d;
    }

    public OutputPrefixType e() {
        return this.f17989e;
    }

    public String f() {
        return this.f17985a;
    }

    public ByteString g() {
        return this.f17987c;
    }
}
