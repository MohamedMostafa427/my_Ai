package com.facebook.internal;

import android.net.Uri;
import com.facebook.LoggingBehavior;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f8129a = new g0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8130b = g0.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a0 f8131c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a extends BufferedInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HttpURLConnection f8132a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InputStream inputStream, HttpURLConnection connection) {
            super(inputStream, UserMetadata.MAX_INTERNAL_KEY_SIZE);
            kotlin.jvm.internal.k.f(connection, "connection");
            this.f8132a = connection;
        }

        @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            w0.r(this.f8132a);
        }
    }

    private g0() {
    }

    public static final synchronized a0 a() {
        a0 a0Var;
        try {
            if (f8131c == null) {
                String TAG = f8130b;
                kotlin.jvm.internal.k.e(TAG, "TAG");
                f8131c = new a0(TAG, new a0.e());
            }
            a0Var = f8131c;
            if (a0Var == null) {
                kotlin.jvm.internal.k.u("imageCache");
                a0Var = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return a0Var;
    }

    public static final InputStream b(Uri uri) {
        if (uri != null && f8129a.d(uri)) {
            try {
                a0 a0VarA = a();
                String string = uri.toString();
                kotlin.jvm.internal.k.e(string, "uri.toString()");
                return a0.g(a0VarA, string, null, 2, null);
            } catch (IOException e10) {
                m0.a aVar = m0.f8180e;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String TAG = f8130b;
                kotlin.jvm.internal.k.e(TAG, "TAG");
                aVar.a(loggingBehavior, 5, TAG, e10.toString());
            }
        }
        return null;
    }

    public static final InputStream c(HttpURLConnection connection) throws IOException {
        kotlin.jvm.internal.k.f(connection, "connection");
        if (connection.getResponseCode() != 200) {
            return null;
        }
        Uri uri = Uri.parse(connection.getURL().toString());
        InputStream inputStream = connection.getInputStream();
        try {
            if (f8129a.d(uri)) {
                a0 a0VarA = a();
                String string = uri.toString();
                kotlin.jvm.internal.k.e(string, "uri.toString()");
                return a0VarA.h(string, new a(inputStream, connection));
            }
        } catch (IOException unused) {
        }
        return inputStream;
    }

    private final boolean d(Uri uri) {
        String host;
        return (uri == null || (host = uri.getHost()) == null || (!kotlin.jvm.internal.k.a(host, "fbcdn.net") && !kotlin.text.f.z(host, ".fbcdn.net", false, 2, null) && (!kotlin.text.f.L(host, "fbcdn", false, 2, null) || !kotlin.text.f.z(host, ".akamaihd.net", false, 2, null)))) ? false : true;
    }
}
