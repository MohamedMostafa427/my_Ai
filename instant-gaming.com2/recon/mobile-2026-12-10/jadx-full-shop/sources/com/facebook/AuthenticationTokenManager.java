package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.internal.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationTokenManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f7204d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static AuthenticationTokenManager f7205e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q1.a f7206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f7207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AuthenticationToken f7208c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class CurrentAuthenticationTokenChangedBroadcastReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(intent, "intent");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final AuthenticationTokenManager a() {
            AuthenticationTokenManager authenticationTokenManager;
            AuthenticationTokenManager authenticationTokenManager2 = AuthenticationTokenManager.f7205e;
            if (authenticationTokenManager2 != null) {
                return authenticationTokenManager2;
            }
            synchronized (this) {
                authenticationTokenManager = AuthenticationTokenManager.f7205e;
                if (authenticationTokenManager == null) {
                    q1.a aVarB = q1.a.b(z.m());
                    kotlin.jvm.internal.j.e(aVarB, "getInstance(applicationContext)");
                    AuthenticationTokenManager authenticationTokenManager3 = new AuthenticationTokenManager(aVarB, new l());
                    AuthenticationTokenManager.f7205e = authenticationTokenManager3;
                    authenticationTokenManager = authenticationTokenManager3;
                }
            }
            return authenticationTokenManager;
        }

        private a() {
        }
    }

    public AuthenticationTokenManager(q1.a localBroadcastManager, l authenticationTokenCache) {
        kotlin.jvm.internal.j.f(localBroadcastManager, "localBroadcastManager");
        kotlin.jvm.internal.j.f(authenticationTokenCache, "authenticationTokenCache");
        this.f7206a = localBroadcastManager;
        this.f7207b = authenticationTokenCache;
    }

    private final void d(AuthenticationToken authenticationToken, AuthenticationToken authenticationToken2) {
        Intent intent = new Intent(z.m(), (Class<?>) CurrentAuthenticationTokenChangedBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN", authenticationToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN", authenticationToken2);
        this.f7206a.d(intent);
    }

    private final void f(AuthenticationToken authenticationToken, boolean z10) {
        AuthenticationToken authenticationTokenC = c();
        this.f7208c = authenticationToken;
        if (z10) {
            if (authenticationToken != null) {
                this.f7207b.b(authenticationToken);
            } else {
                this.f7207b.a();
                y0.i(z.m());
            }
        }
        if (y0.e(authenticationTokenC, authenticationToken)) {
            return;
        }
        d(authenticationTokenC, authenticationToken);
    }

    public final AuthenticationToken c() {
        return this.f7208c;
    }

    public final void e(AuthenticationToken authenticationToken) {
        f(authenticationToken, true);
    }
}
