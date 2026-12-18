package a3;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h implements u2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f159h;

    public h(URL url) {
        this(url, i.f161b);
    }

    private byte[] d() {
        if (this.f158g == null) {
            this.f158g = c().getBytes(u2.b.f17591a);
        }
        return this.f158g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f156e)) {
            String string = this.f155d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) p3.k.e(this.f154c)).toString();
            }
            this.f156e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$[]");
        }
        return this.f156e;
    }

    private URL g() {
        if (this.f157f == null) {
            this.f157f = new URL(f());
        }
        return this.f157f;
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f155d;
        return str != null ? str : ((URL) p3.k.e(this.f154c)).toString();
    }

    public Map e() {
        return this.f153b.a();
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (c().equals(hVar.c()) && this.f153b.equals(hVar.f153b)) {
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
        if (this.f159h == 0) {
            int iHashCode = c().hashCode();
            this.f159h = iHashCode;
            this.f159h = (iHashCode * 31) + this.f153b.hashCode();
        }
        return this.f159h;
    }

    public String toString() {
        return c();
    }

    public h(String str) {
        this(str, i.f161b);
    }

    public h(URL url, i iVar) {
        this.f154c = (URL) p3.k.e(url);
        this.f155d = null;
        this.f153b = (i) p3.k.e(iVar);
    }

    public h(String str, i iVar) {
        this.f154c = null;
        this.f155d = p3.k.c(str);
        this.f153b = (i) p3.k.e(iVar);
    }
}
