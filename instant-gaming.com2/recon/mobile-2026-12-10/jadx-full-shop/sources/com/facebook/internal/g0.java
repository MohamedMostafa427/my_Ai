package com.facebook.internal;

import android.net.Uri;
import com.facebook.LoggingBehavior;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f8143a = new g0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8144b = g0.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a0 f8145c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a extends BufferedInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HttpURLConnection f8146a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InputStream inputStream, HttpURLConnection connection) {
            super(inputStream, UserMetadata.MAX_INTERNAL_KEY_SIZE);
            kotlin.jvm.internal.j.f(connection, "connection");
            this.f8146a = connection;
        }

        @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            y0.r(this.f8146a);
        }
    }

    private g0() {
    }

    public static final synchronized a0 a() {
        a0 a0Var;
        try {
            if (f8145c == null) {
                String TAG = f8144b;
                kotlin.jvm.internal.j.e(TAG, "TAG");
                f8145c = new a0(TAG, new a0.e());
            }
            a0Var = f8145c;
            if (a0Var == null) {
                kotlin.jvm.internal.j.u("imageCache");
                a0Var = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return a0Var;
    }

    public static final InputStream b(Uri uri) {
        if (uri != null && f8143a.d(uri)) {
            try {
                a0 a0VarA = a();
                String string = uri.toString();
                kotlin.jvm.internal.j.e(string, "uri.toString()");
                return a0.g(a0VarA, string, null, 2, null);
            } catch (IOException e10) {
                n0.a aVar = n0.f8195e;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String TAG = f8144b;
                kotlin.jvm.internal.j.e(TAG, "TAG");
                aVar.a(loggingBehavior, 5, TAG, e10.toString());
            }
        }
        return null;
    }

    public static final InputStream c(HttpURLConnection connection) throws IOException {
        kotlin.jvm.internal.j.f(connection, "connection");
        if (connection.getResponseCode() != 200) {
            return null;
        }
        Uri uri = Uri.parse(connection.getURL().toString());
        InputStream inputStream = connection.getInputStream();
        try {
            if (f8143a.d(uri)) {
                a0 a0VarA = a();
                String string = uri.toString();
                kotlin.jvm.internal.j.e(string, "uri.toString()");
                return a0VarA.h(string, new a(inputStream, connection));
            }
        } catch (IOException unused) {
        }
        return inputStream;
    }

    private final boolean d(Uri uri) {
        String host;
        return (uri == null || (host = uri.getHost()) == null || (!kotlin.jvm.internal.j.a(host, "fbcdn.net") && !kotlin.text.f.z(host, ".fbcdn.net", false, 2, null) && (!kotlin.text.f.L(host, "fbcdn", false, 2, null) || !kotlin.text.f.z(host, ".akamaihd.net", false, 2, null)))) ? false : true;
    }
}
