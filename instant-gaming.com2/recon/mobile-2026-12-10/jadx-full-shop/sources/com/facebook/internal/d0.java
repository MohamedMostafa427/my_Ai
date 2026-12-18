package com.facebook.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.facebook.FacebookException;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f8092b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f8091a = new d0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f1 f8093c = new f1(8, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f1 f8094d = new f1(2, null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f8095e = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f8096a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f8097c;

        public a(d key, boolean z10) {
            kotlin.jvm.internal.j.f(key, "key");
            this.f8096a = key;
            this.f8097c = z10;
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
                    d0.f8091a.m(this.f8096a, this.f8097c);
                } catch (Throwable th) {
                    m4.a.b(th, this);
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f8098a;

        public b(d key) {
            kotlin.jvm.internal.j.f(key, "key");
            this.f8098a = key;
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
                    d0.f8091a.e(this.f8098a);
                } catch (Throwable th) {
                    m4.a.b(th, this);
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e0 f8099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f1.b f8100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8101c;

        public c(e0 request) {
            kotlin.jvm.internal.j.f(request, "request");
            this.f8099a = request;
        }

        public final e0 a() {
            return this.f8099a;
        }

        public final f1.b b() {
            return this.f8100b;
        }

        public final boolean c() {
            return this.f8101c;
        }

        public final void d(boolean z10) {
            this.f8101c = z10;
        }

        public final void e(e0 e0Var) {
            kotlin.jvm.internal.j.f(e0Var, "<set-?>");
            this.f8099a = e0Var;
        }

        public final void f(f1.b bVar) {
            this.f8100b = bVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f8102c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f8103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f8104b;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private a() {
            }
        }

        public d(Uri uri, Object tag) {
            kotlin.jvm.internal.j.f(uri, "uri");
            kotlin.jvm.internal.j.f(tag, "tag");
            this.f8103a = uri;
            this.f8104b = tag;
        }

        public final Object a() {
            return this.f8104b;
        }

        public final Uri b() {
            return this.f8103a;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof d)) {
                d dVar = (d) obj;
                if (kotlin.jvm.internal.j.a(dVar.f8103a, this.f8103a) && kotlin.jvm.internal.j.a(dVar.f8104b, this.f8104b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((1073 + this.f8103a.hashCode()) * 37) + this.f8104b.hashCode();
        }
    }

    private d0() {
    }

    public static final boolean d(e0 request) {
        boolean z10;
        kotlin.jvm.internal.j.f(request, "request");
        d dVar = new d(request.c(), request.b());
        Map map = f8095e;
        synchronized (map) {
            try {
                c cVar = (c) map.get(dVar);
                if (cVar != null) {
                    f1.b bVarB = cVar.b();
                    z10 = true;
                    if (bVarB == null || !bVarB.cancel()) {
                        cVar.d(true);
                    } else {
                        map.remove(dVar);
                    }
                } else {
                    z10 = false;
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x00de  */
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
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(dVar.b().toString()).openConnection());
            kotlin.jvm.internal.j.d(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) uRLConnection;
            try {
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    ?? responseCode = httpURLConnection.getResponseCode();
                    try {
                        if (responseCode != 200) {
                            if (responseCode == 301 || responseCode == 302) {
                                try {
                                    String headerField = httpURLConnection.getHeaderField(FirebaseAnalytics.Param.LOCATION);
                                    if (!y0.e0(headerField)) {
                                        Uri redirectUri = Uri.parse(headerField);
                                        v0.a(dVar.b(), redirectUri);
                                        c cVarN = n(dVar);
                                        if (cVarN != null && !cVarN.c()) {
                                            e0 e0VarA = cVarN.a();
                                            kotlin.jvm.internal.j.e(redirectUri, "redirectUri");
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
                                    y0.j(r10);
                                    y0.r(httpURLConnection);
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
                                    y0.j(inputStreamReader);
                                } else {
                                    sb.append("Unexpected error while downloading an image.");
                                }
                                facebookException = new FacebookException(sb.toString());
                                bitmapDecodeStream = null;
                            }
                            y0.j(inputStream);
                            y0.r(httpURLConnection);
                            bitmap = bitmapDecodeStream;
                            if (z10) {
                                k(dVar, facebookException, bitmap, false);
                            }
                        }
                        inputStreamC = g0.c(httpURLConnection);
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamC);
                        facebookException = null;
                        inputStream = inputStreamC;
                        y0.j(inputStream);
                        y0.r(httpURLConnection);
                        bitmap = bitmapDecodeStream;
                    } catch (IOException e11) {
                        e = e11;
                        r10 = responseCode;
                        y0.j(r10);
                        y0.r(httpURLConnection);
                        facebookException = e;
                    } catch (Throwable th) {
                        th = th;
                        r11 = responseCode;
                        y0.j(r11);
                        y0.r(httpURLConnection);
                        throw th;
                    }
                } catch (IOException e12) {
                    e = e12;
                }
            } catch (Throwable th2) {
                th = th2;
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
        Map map = f8095e;
        synchronized (map) {
            try {
                c cVar = (c) map.get(dVar);
                if (cVar != null) {
                    cVar.e(e0Var);
                    cVar.d(false);
                    f1.b bVarB = cVar.b();
                    if (bVarB != null) {
                        bVarB.a();
                        z7.m mVar = z7.m.f18844a;
                    }
                } else {
                    f8091a.g(e0Var, dVar, e0Var.d());
                    z7.m mVar2 = z7.m.f18844a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void g(e0 e0Var, d dVar, boolean z10) {
        i(e0Var, dVar, f8094d, new a(dVar, z10));
    }

    private final void h(e0 e0Var, d dVar) {
        i(e0Var, dVar, f8093c, new b(dVar));
    }

    private final void i(e0 e0Var, d dVar, f1 f1Var, Runnable runnable) {
        Map map = f8095e;
        synchronized (map) {
            c cVar = new c(e0Var);
            map.put(dVar, cVar);
            cVar.f(f1.f(f1Var, runnable, false, 2, null));
            z7.m mVar = z7.m.f18844a;
        }
    }

    private final synchronized Handler j() {
        try {
            if (f8092b == null) {
                f8092b = new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8092b;
    }

    private final void k(d dVar, final Exception exc, final Bitmap bitmap, final boolean z10) {
        final e0 e0VarA;
        final e0.b bVarA;
        Handler handlerJ;
        c cVarN = n(dVar);
        if (cVarN == null || cVarN.c() || (bVarA = (e0VarA = cVarN.a()).a()) == null || (handlerJ = j()) == null) {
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
        kotlin.jvm.internal.j.f(request, "$request");
        bVar.a(new f0(request, exc, z10, bitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(d dVar, boolean z10) {
        InputStream inputStreamB;
        Uri uriC;
        boolean z11 = false;
        if (!z10 || (uriC = v0.c(dVar.b())) == null) {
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
            y0.j(inputStreamB);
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
        Map map = f8095e;
        synchronized (map) {
            cVar = (c) map.remove(dVar);
        }
        return cVar;
    }
}
