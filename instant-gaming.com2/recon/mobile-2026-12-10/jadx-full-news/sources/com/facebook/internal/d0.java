package com.facebook.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.facebook.FacebookException;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f8084b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f8083a = new d0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d1 f8085c = new d1(8, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d1 f8086d = new d1(2, null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f8087e = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f8088a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f8089c;

        public a(d key, boolean z10) {
            kotlin.jvm.internal.k.f(key, "key");
            this.f8088a = key;
            this.f8089c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m4.a.c(this)) {
                return;
            }
            try {
                if (m4.a.c(this)) {
                    return;
                }
                try {
                    d0.f8083a.m(this.f8088a, this.f8089c);
                } catch (Throwable th) {
                    m4.a.b(th, this);
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f8090a;

        public b(d key) {
            kotlin.jvm.internal.k.f(key, "key");
            this.f8090a = key;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m4.a.c(this)) {
                return;
            }
            try {
                if (m4.a.c(this)) {
                    return;
                }
                try {
                    d0.f8083a.e(this.f8090a);
                } catch (Throwable th) {
                    m4.a.b(th, this);
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e0 f8091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d1.b f8092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8093c;

        public c(e0 request) {
            kotlin.jvm.internal.k.f(request, "request");
            this.f8091a = request;
        }

        public final e0 a() {
            return this.f8091a;
        }

        public final d1.b b() {
            return this.f8092b;
        }

        public final boolean c() {
            return this.f8093c;
        }

        public final void d(boolean z10) {
            this.f8093c = z10;
        }

        public final void e(e0 e0Var) {
            kotlin.jvm.internal.k.f(e0Var, "<set-?>");
            this.f8091a = e0Var;
        }

        public final void f(d1.b bVar) {
            this.f8092b = bVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f8094c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f8095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f8096b;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private a() {
            }
        }

        public d(Uri uri, Object tag) {
            kotlin.jvm.internal.k.f(uri, "uri");
            kotlin.jvm.internal.k.f(tag, "tag");
            this.f8095a = uri;
            this.f8096b = tag;
        }

        public final Object a() {
            return this.f8096b;
        }

        public final Uri b() {
            return this.f8095a;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof d)) {
                d dVar = (d) obj;
                if (kotlin.jvm.internal.k.a(dVar.f8095a, this.f8095a) && kotlin.jvm.internal.k.a(dVar.f8096b, this.f8096b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((1073 + this.f8095a.hashCode()) * 37) + this.f8096b.hashCode();
        }
    }

    private d0() {
    }

    public static final boolean d(e0 request) {
        boolean z10;
        kotlin.jvm.internal.k.f(request, "request");
        d dVar = new d(request.c(), request.b());
        Map map = f8087e;
        synchronized (map) {
            try {
                c cVar = (c) map.get(dVar);
                if (cVar != null) {
                    d1.b bVarB = cVar.b();
                    z10 = true;
                    if (bVarB == null || !bVarB.cancel()) {
                        cVar.d(true);
                    } else {
                        map.remove(dVar);
                    }
                } else {
                    z10 = false;
                }
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    public final void e(d dVar) throws Throwable {
        HttpURLConnection httpURLConnection;
        ?? r10;
        Exception facebookException;
        InputStream inputStreamC;
        Bitmap bitmapDecodeStream;
        ?? r11 = 0;
        InputStream inputStream = null;
        r11 = 0;
        Bitmap bitmap = null;
        boolean z10 = true;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(dVar.b().toString()).openConnection();
            kotlin.jvm.internal.k.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    ?? responseCode = httpURLConnection.getResponseCode();
                    try {
                        if (responseCode != 200) {
                            if (responseCode == 301 || responseCode == 302) {
                                try {
                                    String headerField = httpURLConnection.getHeaderField(FirebaseAnalytics.Param.LOCATION);
                                    if (!w0.e0(headerField)) {
                                        Uri redirectUri = Uri.parse(headerField);
                                        t0.a(dVar.b(), redirectUri);
                                        c cVarN = n(dVar);
                                        if (cVarN != null && !cVarN.c()) {
                                            e0 e0VarA = cVarN.a();
                                            kotlin.jvm.internal.k.e(redirectUri, "redirectUri");
                                            g(e0VarA, new d(redirectUri, dVar.a()), false);
                                        }
                                    }
                                    z10 = false;
                                    bitmapDecodeStream = null;
                                    facebookException = null;
                                } catch (IOException e10) {
                                    e = e10;
                                    z10 = false;
                                    r10 = 0;
                                    w0.j(r10);
                                    w0.r(httpURLConnection);
                                    facebookException = e;
                                }
                            } else {
                                inputStreamC = httpURLConnection.getErrorStream();
                                StringBuilder sb = new StringBuilder();
                                if (inputStreamC != null) {
                                    InputStreamReader inputStreamReader = new InputStreamReader(inputStreamC);
                                    char[] cArr = new char[128];
                                    while (true) {
                                        int i10 = inputStreamReader.read(cArr, 0, 128);
                                        if (i10 <= 0) {
                                            break;
                                        } else {
                                            sb.append(cArr, 0, i10);
                                        }
                                    }
                                    w0.j(inputStreamReader);
                                } else {
                                    sb.append("Unexpected error while downloading an image.");
                                }
                                facebookException = new FacebookException(sb.toString());
                                bitmapDecodeStream = null;
                            }
                            w0.j(inputStream);
                            w0.r(httpURLConnection);
                            bitmap = bitmapDecodeStream;
                            if (z10) {
                                k(dVar, facebookException, bitmap, false);
                            }
                        }
                        inputStreamC = g0.c(httpURLConnection);
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamC);
                        facebookException = null;
                        inputStream = inputStreamC;
                        w0.j(inputStream);
                        w0.r(httpURLConnection);
                        bitmap = bitmapDecodeStream;
                    } catch (IOException e11) {
                        e = e11;
                        r10 = responseCode;
                        w0.j(r10);
                        w0.r(httpURLConnection);
                        facebookException = e;
                    } catch (Throwable th) {
                        th = th;
                        r11 = responseCode;
                        w0.j(r11);
                        w0.r(httpURLConnection);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e12) {
                e = e12;
            }
        } catch (IOException e13) {
            e = e13;
            httpURLConnection = null;
            r10 = 0;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
        if (z10) {
            k(dVar, facebookException, bitmap, false);
        }
    }

    public static final void f(e0 e0Var) {
        if (e0Var == null) {
            return;
        }
        d dVar = new d(e0Var.c(), e0Var.b());
        Map map = f8087e;
        synchronized (map) {
            try {
                c cVar = (c) map.get(dVar);
                if (cVar != null) {
                    cVar.e(e0Var);
                    cVar.d(false);
                    d1.b bVarB = cVar.b();
                    if (bVarB != null) {
                        bVarB.a();
                        z7.m mVar = z7.m.f18828a;
                    }
                } else {
                    f8083a.g(e0Var, dVar, e0Var.d());
                    z7.m mVar2 = z7.m.f18828a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void g(e0 e0Var, d dVar, boolean z10) {
        i(e0Var, dVar, f8086d, new a(dVar, z10));
    }

    private final void h(e0 e0Var, d dVar) {
        i(e0Var, dVar, f8085c, new b(dVar));
    }

    private final void i(e0 e0Var, d dVar, d1 d1Var, Runnable runnable) {
        Map map = f8087e;
        synchronized (map) {
            c cVar = new c(e0Var);
            map.put(dVar, cVar);
            cVar.f(d1.f(d1Var, runnable, false, 2, null));
            z7.m mVar = z7.m.f18828a;
        }
    }

    private final synchronized Handler j() {
        try {
            if (f8084b == null) {
                f8084b = new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8084b;
    }

    private final void k(d dVar, final Exception exc, final Bitmap bitmap, final boolean z10) {
        Handler handlerJ;
        c cVarN = n(dVar);
        if (cVarN == null || cVarN.c()) {
            return;
        }
        final e0 e0VarA = cVarN.a();
        final e0.b bVarA = e0VarA != null ? e0VarA.a() : null;
        if (bVarA == null || (handlerJ = j()) == null) {
            return;
        }
        handlerJ.post(new Runnable() { // from class: com.facebook.internal.c0
            @Override // java.lang.Runnable
            public final void run() {
                d0.l(e0VarA, exc, z10, bitmap, bVarA);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(e0 request, Exception exc, boolean z10, Bitmap bitmap, e0.b bVar) {
        kotlin.jvm.internal.k.f(request, "$request");
        bVar.a(new f0(request, exc, z10, bitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(d dVar, boolean z10) {
        InputStream inputStreamB;
        Uri uriC;
        boolean z11 = false;
        if (!z10 || (uriC = t0.c(dVar.b())) == null) {
            inputStreamB = null;
        } else {
            inputStreamB = g0.b(uriC);
            if (inputStreamB != null) {
                z11 = true;
            }
        }
        if (!z11) {
            inputStreamB = g0.b(dVar.b());
        }
        if (inputStreamB != null) {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamB);
            w0.j(inputStreamB);
            k(dVar, null, bitmapDecodeStream, z11);
            return;
        }
        c cVarN = n(dVar);
        e0 e0VarA = cVarN != null ? cVarN.a() : null;
        if (cVarN == null || cVarN.c() || e0VarA == null) {
            return;
        }
        h(e0VarA, dVar);
    }

    private final c n(d dVar) {
        c cVar;
        Map map = f8087e;
        synchronized (map) {
            cVar = (c) map.remove(dVar);
        }
        return cVar;
    }
}
