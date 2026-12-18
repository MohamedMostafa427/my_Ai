package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.w0;
import com.google.android.gms.common.Scopes;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class WebLoginMethodHandler extends LoginMethodHandler {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f8463i = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f8464h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        kotlin.jvm.internal.k.f(loginClient, "loginClient");
    }

    private final String t() {
        Context contextJ = d().j();
        if (contextJ == null) {
            contextJ = com.facebook.z.m();
        }
        return contextJ.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).getString("TOKEN", "");
    }

    private final void v(String str) {
        Context contextJ = d().j();
        if (contextJ == null) {
            contextJ = com.facebook.z.m();
        }
        contextJ.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", str).apply();
    }

    protected Bundle p(Bundle parameters, LoginClient.Request request) {
        kotlin.jvm.internal.k.f(parameters, "parameters");
        kotlin.jvm.internal.k.f(request, "request");
        String strR = request.r();
        parameters.putString("redirect_uri", (strR == null || strR.length() == 0) ? g() : request.r());
        if (request.v()) {
            parameters.putString("app_id", request.b());
        } else {
            parameters.putString("client_id", request.b());
        }
        parameters.putString("e2e", LoginClient.f8399q.a());
        if (request.v()) {
            parameters.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
        } else {
            if (request.q().contains(Scopes.OPEN_ID)) {
                parameters.putString("nonce", request.p());
            }
            parameters.putString("response_type", "id_token,token,signed_request,graph_domain");
        }
        parameters.putString("code_challenge", request.e());
        CodeChallengeMethod codeChallengeMethodF = request.f();
        parameters.putString("code_challenge_method", codeChallengeMethodF != null ? codeChallengeMethodF.name() : null);
        parameters.putString("return_scopes", "true");
        parameters.putString("auth_type", request.d());
        parameters.putString("login_behavior", request.m().name());
        parameters.putString("sdk", "android-" + com.facebook.z.G());
        if (r() != null) {
            parameters.putString("sso", r());
        }
        parameters.putString("cct_prefetching", com.facebook.z.f8877s ? "1" : "0");
        if (request.u()) {
            parameters.putString("fx_app", request.n().toString());
        }
        if (request.H()) {
            parameters.putString("skip_dedupe", "true");
        }
        if (request.k()) {
            parameters.putString("force_confirmation", "true");
        }
        String strA = request.a();
        if (strA != null && strA.length() != 0) {
            parameters.putString("android_sso_context", request.a());
        }
        if (request.o() != null) {
            parameters.putString("messenger_page_id", request.o());
            parameters.putString("reset_messenger_state", request.s() ? "1" : "0");
        }
        return parameters;
    }

    protected Bundle q(LoginClient.Request request) {
        kotlin.jvm.internal.k.f(request, "request");
        Bundle bundle = new Bundle();
        if (!w0.f0(request.q())) {
            String strJoin = TextUtils.join(",", request.q());
            bundle.putString("scope", strJoin);
            a("scope", strJoin);
        }
        DefaultAudience defaultAudienceH = request.h();
        if (defaultAudienceH == null) {
            defaultAudienceH = DefaultAudience.NONE;
        }
        bundle.putString("default_audience", defaultAudienceH.b());
        bundle.putString(RemoteConfigConstants.ResponseFieldKey.STATE, c(request.c()));
        AccessToken accessTokenE = AccessToken.f7130p.e();
        String strL = accessTokenE != null ? accessTokenE.l() : null;
        if (strL == null || !kotlin.jvm.internal.k.a(strL, t())) {
            androidx.fragment.app.p pVarJ = d().j();
            if (pVarJ != null) {
                w0.i(pVarJ);
            }
            a("access_token", "0");
        } else {
            bundle.putString("access_token", strL);
            a("access_token", "1");
        }
        bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
        bundle.putString("ies", com.facebook.z.q() ? "1" : "0");
        return bundle;
    }

    protected String r() {
        return null;
    }

    public abstract AccessTokenSource s();

    public void u(LoginClient.Request request, Bundle bundle, FacebookException facebookException) {
        String strValueOf;
        LoginClient.Result resultC;
        String strValueOf2;
        kotlin.jvm.internal.k.f(request, "request");
        LoginClient loginClientD = d();
        this.f8464h = null;
        String strR = request.r();
        if (strR != null && strR.length() != 0 && !kotlin.jvm.internal.k.a(request.r(), g())) {
            if (facebookException instanceof FacebookOperationCanceledException) {
                loginClientD.h(LoginClient.Result.f8435m.a(loginClientD.p(), "User canceled log in."));
                return;
            }
            if (facebookException != null) {
                this.f8464h = null;
                String message = facebookException.getMessage();
                if (facebookException instanceof FacebookServiceException) {
                    FacebookRequestError facebookRequestErrorC = ((FacebookServiceException) facebookException).c();
                    strValueOf2 = String.valueOf(facebookRequestErrorC.b());
                    message = facebookRequestErrorC.toString();
                } else {
                    strValueOf2 = null;
                }
                loginClientD.h(LoginClient.Result.f8435m.c(loginClientD.p(), null, message, strValueOf2));
                return;
            }
            return;
        }
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.f8464h = bundle.getString("e2e");
            }
            try {
                LoginMethodHandler.a aVar = LoginMethodHandler.f8455e;
                AccessToken accessTokenB = aVar.b(request.q(), bundle, s(), request.b());
                resultC = LoginClient.Result.f8435m.b(loginClientD.p(), accessTokenB, aVar.d(bundle, request.p()));
                if (loginClientD.j() != null) {
                    try {
                        CookieSyncManager.createInstance(loginClientD.j()).sync();
                    } catch (Exception unused) {
                    }
                    if (accessTokenB != null) {
                        v(accessTokenB.l());
                    }
                }
            } catch (FacebookException e10) {
                resultC = LoginClient.Result.b.d(LoginClient.Result.f8435m, loginClientD.p(), null, e10.getMessage(), null, 8, null);
            }
        } else if (facebookException instanceof FacebookOperationCanceledException) {
            resultC = LoginClient.Result.f8435m.a(loginClientD.p(), "User canceled log in.");
        } else {
            this.f8464h = null;
            String message2 = facebookException != null ? facebookException.getMessage() : null;
            if (facebookException instanceof FacebookServiceException) {
                FacebookRequestError facebookRequestErrorC2 = ((FacebookServiceException) facebookException).c();
                strValueOf = String.valueOf(facebookRequestErrorC2.b());
                message2 = facebookRequestErrorC2.toString();
            } else {
                strValueOf = null;
            }
            resultC = LoginClient.Result.f8435m.c(loginClientD.p(), null, message2, strValueOf);
        }
        if (!w0.e0(this.f8464h)) {
            h(this.f8464h);
        }
        loginClientD.h(resultC);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(Parcel source) {
        super(source);
        kotlin.jvm.internal.k.f(source, "source");
    }
}
