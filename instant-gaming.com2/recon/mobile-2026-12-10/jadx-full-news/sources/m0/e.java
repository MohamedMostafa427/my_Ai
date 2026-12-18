package m0;

import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f15550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15551e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f15552f;

    public e(String str, String str2, String str3, List list) {
        this.f15547a = (String) p0.g.g(str);
        this.f15548b = (String) p0.g.g(str2);
        this.f15549c = (String) p0.g.g(str3);
        this.f15550d = (List) p0.g.g(list);
        this.f15552f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List b() {
        return this.f15550d;
    }

    public int c() {
        return this.f15551e;
    }

    String d() {
        return this.f15552f;
    }

    public String e() {
        return this.f15547a;
    }

    public String f() {
        return this.f15548b;
    }

    public String g() {
        return this.f15549c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f15547a + ", mProviderPackage: " + this.f15548b + ", mQuery: " + this.f15549c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f15550d.size(); i10++) {
            sb.append(" [");
            List list = (List) this.f15550d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list.get(i11), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f15551e);
        return sb.toString();
    }
}
