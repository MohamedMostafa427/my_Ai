package com.facebook;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.internal.y0;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d0 extends AsyncTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f7839d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f7840e = d0.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f7841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f7842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Exception f7843c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public d0(HttpURLConnection httpURLConnection, e0 requests) {
        kotlin.jvm.internal.j.f(requests, "requests");
        this.f7841a = httpURLConnection;
        this.f7842b = requests;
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
                kotlin.jvm.internal.j.f(params, "params");
                try {
                    HttpURLConnection httpURLConnection = this.f7841a;
                    return httpURLConnection == null ? this.f7842b.h() : GraphRequest.f7260n.o(httpURLConnection, this.f7842b);
                } catch (Exception e10) {
                    this.f7843c = e10;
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
                kotlin.jvm.internal.j.f(result, "result");
                super.onPostExecute(result);
                Exception exc = this.f7843c;
                if (exc != null) {
                    String str = f7840e;
                    kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
                    String str2 = String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                    kotlin.jvm.internal.j.e(str2, "format(format, *args)");
                    y0.l0(str, str2);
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
                    String str = f7840e;
                    kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
                    String str2 = String.format("execute async task: %s", Arrays.copyOf(new Object[]{this}, 1));
                    kotlin.jvm.internal.j.e(str2, "format(format, *args)");
                    y0.l0(str, str2);
                }
                if (this.f7842b.q() == null) {
                    this.f7842b.D(Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper()));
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
        String str = "{RequestAsyncTask:  connection: " + this.f7841a + ", requests: " + this.f7842b + "}";
        kotlin.jvm.internal.j.e(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d0(e0 requests) {
        this(null, requests);
        kotlin.jvm.internal.j.f(requests, "requests");
    }
}
