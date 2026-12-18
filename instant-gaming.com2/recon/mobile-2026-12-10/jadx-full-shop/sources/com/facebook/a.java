package com.facebook;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0107a f7311d = new C0107a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f7312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f7313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g0 f7314c;

    /* JADX INFO: renamed from: com.facebook.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0107a {
        public /* synthetic */ C0107a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0107a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public final g0 a() {
            return new g0(z.m(), null, 2, null);
        }
    }

    public a(SharedPreferences sharedPreferences, b tokenCachingStrategyFactory) {
        kotlin.jvm.internal.j.f(sharedPreferences, "sharedPreferences");
        kotlin.jvm.internal.j.f(tokenCachingStrategyFactory, "tokenCachingStrategyFactory");
        this.f7312a = sharedPreferences;
        this.f7313b = tokenCachingStrategyFactory;
    }

    private final AccessToken b() {
        String string = this.f7312a.getString("com.facebook.AccessTokenManager.CachedAccessToken", null);
        if (string == null) {
            return null;
        }
        try {
            return AccessToken.f7143p.b(new JSONObject(string));
        } catch (JSONException unused) {
            return null;
        }
    }

    private final AccessToken c() {
        Bundle bundleC = d().c();
        if (bundleC == null || !g0.f7873c.g(bundleC)) {
            return null;
        }
        return AccessToken.f7143p.c(bundleC);
    }

    private final g0 d() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            if (this.f7314c == null) {
                synchronized (this) {
                    try {
                        if (this.f7314c == null) {
                            this.f7314c = this.f7313b.a();
                        }
                        z7.m mVar = z7.m.f18844a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            g0 g0Var = this.f7314c;
            if (g0Var != null) {
                return g0Var;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th2) {
            m4.a.b(th2, this);
            return null;
        }
    }

    private final boolean e() {
        return this.f7312a.contains("com.facebook.AccessTokenManager.CachedAccessToken");
    }

    private final boolean h() {
        return z.M();
    }

    public final void a() {
        this.f7312a.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
        if (h()) {
            d().a();
        }
    }

    public final AccessToken f() {
        if (e()) {
            return b();
        }
        if (!h()) {
            return null;
        }
        AccessToken accessTokenC = c();
        if (accessTokenC != null) {
            g(accessTokenC);
            d().a();
        }
        return accessTokenC;
    }

    public final void g(AccessToken accessToken) {
        kotlin.jvm.internal.j.f(accessToken, "accessToken");
        try {
            this.f7312a.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.p().toString()).apply();
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a() {
        SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        kotlin.jvm.internal.j.e(sharedPreferences, "getApplicationContext()\n…ME, Context.MODE_PRIVATE)");
        this(sharedPreferences, new b());
    }
}
