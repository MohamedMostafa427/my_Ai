package okhttp3;

import com.google.firebase.perf.FirebasePerformance;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f16476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f16478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y f16479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f16480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f16481f;

    public x(s url, String method, r headers, y yVar, Map tags) {
        kotlin.jvm.internal.k.f(url, "url");
        kotlin.jvm.internal.k.f(method, "method");
        kotlin.jvm.internal.k.f(headers, "headers");
        kotlin.jvm.internal.k.f(tags, "tags");
        this.f16476a = url;
        this.f16477b = method;
        this.f16478c = headers;
        this.f16479d = yVar;
        this.f16480e = tags;
    }

    public final y a() {
        return this.f16479d;
    }

    public final d b() {
        d dVar = this.f16481f;
        if (dVar != null) {
            return dVar;
        }
        d dVarB = d.f16006n.b(this.f16478c);
        this.f16481f = dVarB;
        return dVarB;
    }

    public final Map c() {
        return this.f16480e;
    }

    public final String d(String name) {
        kotlin.jvm.internal.k.f(name, "name");
        return this.f16478c.c(name);
    }

    public final r e() {
        return this.f16478c;
    }

    public final boolean f() {
        return this.f16476a.i();
    }

    public final String g() {
        return this.f16477b;
    }

    public final a h() {
        return new a(this);
    }

    public final s i() {
        return this.f16476a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f16477b);
        sb.append(", url=");
        sb.append(this.f16476a);
        if (this.f16478c.size() != 0) {
            sb.append(", headers=[");
            int i10 = 0;
            for (Object obj : this.f16478c) {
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
        if (!this.f16480e.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.f16480e);
        }
        sb.append('}');
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s f16482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f16483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private r.a f16484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private y f16485d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f16486e;

        public a() {
            this.f16486e = new LinkedHashMap();
            this.f16483b = FirebasePerformance.HttpMethod.GET;
            this.f16484c = new r.a();
        }

        public a a(String name, String value) {
            kotlin.jvm.internal.k.f(name, "name");
            kotlin.jvm.internal.k.f(value, "value");
            this.f16484c.a(name, value);
            return this;
        }

        public x b() {
            s sVar = this.f16482a;
            if (sVar != null) {
                return new x(sVar, this.f16483b, this.f16484c.e(), this.f16485d, l9.d.T(this.f16486e));
            }
            throw new IllegalStateException("url == null");
        }

        public a c(String name, String value) {
            kotlin.jvm.internal.k.f(name, "name");
            kotlin.jvm.internal.k.f(value, "value");
            this.f16484c.h(name, value);
            return this;
        }

        public a d(r headers) {
            kotlin.jvm.internal.k.f(headers, "headers");
            this.f16484c = headers.g();
            return this;
        }

        public a e(String method, y yVar) {
            kotlin.jvm.internal.k.f(method, "method");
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
            this.f16483b = method;
            this.f16485d = yVar;
            return this;
        }

        public a f(y body) {
            kotlin.jvm.internal.k.f(body, "body");
            return e(FirebasePerformance.HttpMethod.PATCH, body);
        }

        public a g(String name) {
            kotlin.jvm.internal.k.f(name, "name");
            this.f16484c.g(name);
            return this;
        }

        public a h(String url) {
            kotlin.jvm.internal.k.f(url, "url");
            if (kotlin.text.f.J(url, "ws:", true)) {
                StringBuilder sb = new StringBuilder();
                sb.append("http:");
                String strSubstring = url.substring(3);
                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring);
                url = sb.toString();
            } else if (kotlin.text.f.J(url, "wss:", true)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("https:");
                String strSubstring2 = url.substring(4);
                kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb2.append(strSubstring2);
                url = sb2.toString();
            }
            return i(s.f16380k.d(url));
        }

        public a i(s url) {
            kotlin.jvm.internal.k.f(url, "url");
            this.f16482a = url;
            return this;
        }

        public a(x request) {
            Map mapT;
            kotlin.jvm.internal.k.f(request, "request");
            this.f16486e = new LinkedHashMap();
            this.f16482a = request.i();
            this.f16483b = request.g();
            this.f16485d = request.a();
            if (request.c().isEmpty()) {
                mapT = new LinkedHashMap();
            } else {
                mapT = kotlin.collections.w.t(request.c());
            }
            this.f16486e = mapT;
            this.f16484c = request.e().g();
        }
    }
}
