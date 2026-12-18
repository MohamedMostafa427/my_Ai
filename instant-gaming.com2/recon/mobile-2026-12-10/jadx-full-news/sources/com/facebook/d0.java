package com.facebook;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.internal.w0;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d0 extends AsyncTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f7826d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f7827e = d0.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f7828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f7829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Exception f7830c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public d0(HttpURLConnection httpURLConnection, e0 requests) {
        kotlin.jvm.internal.k.f(requests, "requests");
        this.f7828a = httpURLConnection;
        this.f7829b = requests;
    }

    public List a(Void... params) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                kotlin.jvm.internal.k.f(params, "params");
                try {
                    HttpURLConnection httpURLConnection = this.f7828a;
                    return httpURLConnection == null ? this.f7829b.h() : GraphRequest.f7247n.o(httpURLConnection, this.f7829b);
                } catch (Exception e10) {
                    this.f7830c = e10;
                    return null;
                }
            } catch (Throwable th) {
                m4.a.b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            m4.a.b(th2, this);
            return null;
        }
    }

    protected void b(List result) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (m4.a.c(this)) {
                return;
            }
            try {
                kotlin.jvm.internal.k.f(result, "result");
                super.onPostExecute(result);
                Exception exc = this.f7830c;
                if (exc != null) {
                    String str = f7827e;
                    kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                    String str2 = String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                    kotlin.jvm.internal.k.e(str2, "format(format, *args)");
                    w0.l0(str, str2);
                    return;
                }
                return;
            } catch (Throwable th) {
                m4.a.b(th, this);
                return;
            }
            m4.a.b(th, this);
        } catch (Throwable th2) {
            m4.a.b(th2, this);
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                return a((Void[]) objArr);
            } catch (Throwable th) {
                m4.a.b(th, this);
                return null;
            }
        } catch (Throwable th2) {
            m4.a.b(th2, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (m4.a.c(this)) {
                return;
            }
            try {
                b((List) obj);
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        } catch (Throwable th2) {
            m4.a.b(th2, this);
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (m4.a.c(this)) {
                return;
            }
            try {
                super.onPreExecute();
                if (z.I()) {
                    String str = f7827e;
                    kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                    String str2 = String.format("execute async task: %s", Arrays.copyOf(new Object[]{this}, 1));
                    kotlin.jvm.internal.k.e(str2, "format(format, *args)");
                    w0.l0(str, str2);
                }
                if (this.f7829b.q() == null) {
                    this.f7829b.D(Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper()));
                    return;
                }
                return;
            } catch (Throwable th) {
                m4.a.b(th, this);
                return;
            }
            m4.a.b(th, this);
        } catch (Throwable th2) {
            m4.a.b(th2, this);
        }
    }

    public String toString() {
        String str = "{RequestAsyncTask:  connection: " + this.f7828a + ", requests: " + this.f7829b + "}";
        kotlin.jvm.internal.k.e(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d0(e0 requests) {
        this(null, requests);
        kotlin.jvm.internal.k.f(requests, "requests");
    }
}
