package a3;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class h implements u2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f155h;

    public h(URL url) {
        this(url, i.f157b);
    }

    private byte[] d() {
        if (this.f154g == null) {
            this.f154g = c().getBytes(u2.b.f17606a);
        }
        return this.f154g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f152e)) {
            String string = this.f151d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) p3.k.e(this.f150c)).toString();
            }
            this.f152e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$[]");
        }
        return this.f152e;
    }

    private URL g() {
        if (this.f153f == null) {
            this.f153f = new URL(f());
        }
        return this.f153f;
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f151d;
        return str != null ? str : ((URL) p3.k.e(this.f150c)).toString();
    }

    public Map e() {
        return this.f149b.a();
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (c().equals(hVar.c()) && this.f149b.equals(hVar.f149b)) {
                return true;
            }
        }
        return false;
    }

    public URL h() {
        return g();
    }

    @Override // u2.b
    public int hashCode() {
        if (this.f155h == 0) {
            int iHashCode = c().hashCode();
            this.f155h = iHashCode;
            this.f155h = (iHashCode * 31) + this.f149b.hashCode();
        }
        return this.f155h;
    }

    public String toString() {
        return c();
    }

    public h(String str) {
        this(str, i.f157b);
    }

    public h(URL url, i iVar) {
        this.f150c = (URL) p3.k.e(url);
        this.f151d = null;
        this.f149b = (i) p3.k.e(iVar);
    }

    public h(String str, i iVar) {
        this.f150c = null;
        this.f151d = p3.k.c(str);
        this.f149b = (i) p3.k.e(iVar);
    }
}
