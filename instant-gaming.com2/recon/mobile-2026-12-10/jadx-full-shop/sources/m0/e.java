package m0;

import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f15566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15567e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f15568f;

    public e(String str, String str2, String str3, List list) {
        this.f15563a = (String) p0.g.g(str);
        this.f15564b = (String) p0.g.g(str2);
        this.f15565c = (String) p0.g.g(str3);
        this.f15566d = (List) p0.g.g(list);
        this.f15568f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List b() {
        return this.f15566d;
    }

    public int c() {
        return this.f15567e;
    }

    String d() {
        return this.f15568f;
    }

    public String e() {
        return this.f15563a;
    }

    public String f() {
        return this.f15564b;
    }

    public String g() {
        return this.f15565c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f15563a + ", mProviderPackage: " + this.f15564b + ", mQuery: " + this.f15565c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f15566d.size(); i10++) {
            sb.append(" [");
            List list = (List) this.f15566d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list.get(i11), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f15567e);
        return sb.toString();
    }
}
