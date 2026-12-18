package okhttp3;

import com.google.firebase.perf.FirebasePerformance;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f16492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f16494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y f16495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f16496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f16497f;

    public x(s url, String method, r headers, y yVar, Map tags) {
        kotlin.jvm.internal.j.f(url, "url");
        kotlin.jvm.internal.j.f(method, "method");
        kotlin.jvm.internal.j.f(headers, "headers");
        kotlin.jvm.internal.j.f(tags, "tags");
        this.f16492a = url;
        this.f16493b = method;
        this.f16494c = headers;
        this.f16495d = yVar;
        this.f16496e = tags;
    }

    public final y a() {
        return this.f16495d;
    }

    public final d b() {
        d dVar = this.f16497f;
        if (dVar != null) {
            return dVar;
        }
        d dVarB = d.f16022n.b(this.f16494c);
        this.f16497f = dVarB;
        return dVarB;
    }

    public final Map c() {
        return this.f16496e;
    }

    public final String d(String name) {
        kotlin.jvm.internal.j.f(name, "name");
        return this.f16494c.c(name);
    }

    public final r e() {
        return this.f16494c;
    }

    public final boolean f() {
        return this.f16492a.i();
    }

    public final String g() {
        return this.f16493b;
    }

    public final a h() {
        return new a(this);
    }

    public final s i() {
        return this.f16492a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f16493b);
        sb.append(", url=");
        sb.append(this.f16492a);
        if (this.f16494c.size() != 0) {
            sb.append(", headers=[");
            int i10 = 0;
            for (Object obj : this.f16494c) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.k.v();
                }
                Pair pair = (Pair) obj;
                String str = (String) pair.a();
                String str2 = (String) pair.b();
                if (i10 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i10 = i11;
            }
            sb.append(']');
        }
        if (!this.f16496e.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.f16496e);
        }
        sb.append('}');
        String string = sb.toString();
        kotlin.jvm.internal.j.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s f16498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f16499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private r.a f16500c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private y f16501d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f16502e;

        public a() {
            this.f16502e = new LinkedHashMap();
            this.f16499b = FirebasePerformance.HttpMethod.GET;
            this.f16500c = new r.a();
        }

        public a a(String name, String value) {
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(value, "value");
            this.f16500c.a(name, value);
            return this;
        }

        public x b() {
            s sVar = this.f16498a;
            if (sVar != null) {
                return new x(sVar, this.f16499b, this.f16500c.e(), this.f16501d, l9.d.T(this.f16502e));
            }
            throw new IllegalStateException("url == null");
        }

        public a c() {
            return f(FirebasePerformance.HttpMethod.GET, null);
        }

        public a d(String name, String value) {
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(value, "value");
            this.f16500c.h(name, value);
            return this;
        }

        public a e(r headers) {
            kotlin.jvm.internal.j.f(headers, "headers");
            this.f16500c = headers.g();
            return this;
        }

        public a f(String method, y yVar) {
            kotlin.jvm.internal.j.f(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (yVar == null) {
                if (p9.f.d(method)) {
                    throw new IllegalArgumentException(("method " + method + " must have a request body.").toString());
                }
            } else if (!p9.f.a(method)) {
                throw new IllegalArgumentException(("method " + method + " must not have a request body.").toString());
            }
            this.f16499b = method;
            this.f16501d = yVar;
            return this;
        }

        public a g(y body) {
            kotlin.jvm.internal.j.f(body, "body");
            return f(FirebasePerformance.HttpMethod.PATCH, body);
        }

        public a h(y body) {
            kotlin.jvm.internal.j.f(body, "body");
            return f(FirebasePerformance.HttpMethod.POST, body);
        }

        public a i(String name) {
            kotlin.jvm.internal.j.f(name, "name");
            this.f16500c.g(name);
            return this;
        }

        public a j(String url) {
            kotlin.jvm.internal.j.f(url, "url");
            if (kotlin.text.f.J(url, "ws:", true)) {
                StringBuilder sb = new StringBuilder();
                sb.append("http:");
                String strSubstring = url.substring(3);
                kotlin.jvm.internal.j.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring);
                url = sb.toString();
            } else if (kotlin.text.f.J(url, "wss:", true)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("https:");
                String strSubstring2 = url.substring(4);
                kotlin.jvm.internal.j.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb2.append(strSubstring2);
                url = sb2.toString();
            }
            return k(s.f16396k.d(url));
        }

        public a k(s url) {
            kotlin.jvm.internal.j.f(url, "url");
            this.f16498a = url;
            return this;
        }

        public a(x request) {
            Map mapT;
            kotlin.jvm.internal.j.f(request, "request");
            this.f16502e = new LinkedHashMap();
            this.f16498a = request.i();
            this.f16499b = request.g();
            this.f16501d = request.a();
            if (request.c().isEmpty()) {
                mapT = new LinkedHashMap();
            } else {
                mapT = kotlin.collections.w.t(request.c());
            }
            this.f16502e = mapT;
            this.f16500c = request.e().g();
        }
    }
}
