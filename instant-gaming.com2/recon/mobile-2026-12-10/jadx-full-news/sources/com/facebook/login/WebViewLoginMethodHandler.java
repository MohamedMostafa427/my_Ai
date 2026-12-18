package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookDialogException;
import com.facebook.FacebookException;
import com.facebook.internal.WebDialog;
import com.facebook.internal.s0;
import com.facebook.internal.w0;
import com.google.firebase.messaging.Constants;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class WebViewLoginMethodHandler extends WebLoginMethodHandler {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private WebDialog f8466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f8467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f8468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AccessTokenSource f8469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f8465n = new c(null);
    public static final Parcelable.Creator<WebViewLoginMethodHandler> CREATOR = new b();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class a extends WebDialog.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f8470h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private LoginBehavior f8471i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private LoginTargetApp f8472j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f8473k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f8474l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private LoginClient.Request f8475m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f8476n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f8477o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ WebViewLoginMethodHandler f8478p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(WebViewLoginMethodHandler webViewLoginMethodHandler, Context context, String applicationId, Bundle parameters, LoginClient.Request request) {
            super(context, applicationId, "oauth", parameters);
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(applicationId, "applicationId");
            kotlin.jvm.internal.k.f(parameters, "parameters");
            kotlin.jvm.internal.k.f(request, "request");
            this.f8478p = webViewLoginMethodHandler;
            this.f8470h = "fbconnect://success";
            this.f8471i = LoginBehavior.NATIVE_WITH_FALLBACK;
            this.f8472j = LoginTargetApp.FACEBOOK;
            this.f8475m = request;
        }

        @Override // com.facebook.internal.WebDialog.a
        public WebDialog a() {
            Bundle bundleF = f();
            kotlin.jvm.internal.k.d(bundleF, "null cannot be cast to non-null type android.os.Bundle");
            String strR = this.f8475m.r();
            boolean z10 = strR == null || strR.length() == 0;
            if (!bundleF.containsKey("redirect_uri")) {
                bundleF.putString("redirect_uri", this.f8470h);
            }
            bundleF.putString("client_id", c());
            bundleF.putString("e2e", j());
            bundleF.putString("response_type", this.f8472j == LoginTargetApp.INSTAGRAM ? "token,signed_request,graph_domain,granted_scopes" : "token,signed_request,graph_domain");
            bundleF.putString("return_scopes", "true");
            bundleF.putString("auth_type", i());
            bundleF.putString("login_behavior", this.f8471i.name());
            if (this.f8473k) {
                bundleF.putString("fx_app", this.f8472j.toString());
            }
            if (this.f8474l) {
                bundleF.putString("skip_dedupe", "true");
            }
            if (z10) {
                WebDialog.b bVar = WebDialog.f7989q;
                Context contextD = d();
                kotlin.jvm.internal.k.d(contextD, "null cannot be cast to non-null type android.content.Context");
                return bVar.d(contextD, "oauth", bundleF, g(), this.f8472j, e());
            }
            d.a aVar = d.f8479u;
            Context contextD2 = d();
            kotlin.jvm.internal.k.d(contextD2, "null cannot be cast to non-null type android.content.Context");
            int iG = g();
            LoginTargetApp loginTargetApp = this.f8472j;
            WebDialog.d dVarE = e();
            String strR2 = this.f8475m.r();
            kotlin.jvm.internal.k.c(strR2);
            return aVar.a(contextD2, "oauth", bundleF, iG, loginTargetApp, dVarE, strR2);
        }

        public final String i() {
            String str = this.f8477o;
            if (str != null) {
                return str;
            }
            kotlin.jvm.internal.k.u("authType");
            return null;
        }

        public final String j() {
            String str = this.f8476n;
            if (str != null) {
                return str;
            }
            kotlin.jvm.internal.k.u("e2e");
            return null;
        }

        public final a k(String authType) {
            kotlin.jvm.internal.k.f(authType, "authType");
            l(authType);
            return this;
        }

        public final void l(String str) {
            kotlin.jvm.internal.k.f(str, "<set-?>");
            this.f8477o = str;
        }

        public final a m(String e2e) {
            kotlin.jvm.internal.k.f(e2e, "e2e");
            n(e2e);
            return this;
        }

        public final void n(String str) {
            kotlin.jvm.internal.k.f(str, "<set-?>");
            this.f8476n = str;
        }

        public final a o(boolean z10) {
            this.f8473k = z10;
            return this;
        }

        public final a p(boolean z10) {
            this.f8470h = z10 ? "fbconnect://chrome_os_success" : "fbconnect://success";
            return this;
        }

        public final a q(LoginBehavior loginBehavior) {
            kotlin.jvm.internal.k.f(loginBehavior, "loginBehavior");
            this.f8471i = loginBehavior;
            return this;
        }

        public final a r(LoginTargetApp targetApp) {
            kotlin.jvm.internal.k.f(targetApp, "targetApp");
            this.f8472j = targetApp;
            return this;
        }

        public final a s(boolean z10) {
            this.f8474l = z10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WebViewLoginMethodHandler createFromParcel(Parcel source) {
            kotlin.jvm.internal.k.f(source, "source");
            return new WebViewLoginMethodHandler(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public WebViewLoginMethodHandler[] newArray(int i10) {
            return new WebViewLoginMethodHandler[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class d extends WebDialog {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f8479u = new a(null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final String f8480t;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {

            /* JADX INFO: renamed from: com.facebook.login.WebViewLoginMethodHandler$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            public /* synthetic */ class C0117a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f8481a;

                static {
                    int[] iArr = new int[LoginTargetApp.values().length];
                    try {
                        iArr[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f8481a = iArr;
                }
            }

            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final WebDialog a(Context context, String str, Bundle bundle, int i10, LoginTargetApp targetApp, WebDialog.d dVar, String customRedirectUri) {
                Uri uriG;
                kotlin.jvm.internal.k.f(context, "context");
                kotlin.jvm.internal.k.f(targetApp, "targetApp");
                kotlin.jvm.internal.k.f(customRedirectUri, "customRedirectUri");
                if (bundle == null) {
                    bundle = new Bundle();
                }
                Bundle bundle2 = new Bundle(bundle);
                bundle2.putString(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "touch");
                bundle2.putString("client_id", com.facebook.z.n());
                bundle2.putString("sdk", "android-" + com.facebook.z.G());
                if (C0117a.f8481a[targetApp.ordinal()] == 1) {
                    uriG = w0.g(s0.k(), "oauth/authorize", bundle2);
                } else {
                    uriG = w0.g(s0.b(), com.facebook.z.z() + "/dialog/" + str, bundle2);
                }
                WebDialog.b bVar = WebDialog.f7989q;
                WebDialog.s(context);
                String string = uriG.toString();
                kotlin.jvm.internal.k.e(string, "uri.toString()");
                d dVar2 = new d(context, string, customRedirectUri);
                dVar2.B(dVar);
                return dVar2;
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, String url, String customRedirectUri) {
            super(context, url);
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(url, "url");
            kotlin.jvm.internal.k.f(customRedirectUri, "customRedirectUri");
            this.f8480t = customRedirectUri;
            A(customRedirectUri);
        }

        @Override // com.facebook.internal.WebDialog
        public Bundle w(String str) {
            if (str == null || this.f8480t.length() <= 0 || !kotlin.text.f.L(str, this.f8480t, false, 2, null)) {
                return super.w(str);
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.addFlags(268435456);
                getContext().startActivity(intent);
                dismiss();
            } catch (Exception e10) {
                y(new FacebookDialogException("Failed to launch custom redirect: " + e10.getMessage(), -1, str));
            }
            return new Bundle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class e implements WebDialog.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LoginClient.Request f8483b;

        e(LoginClient.Request request) {
            this.f8483b = request;
        }

        @Override // com.facebook.internal.WebDialog.d
        public void a(Bundle bundle, FacebookException facebookException) {
            WebViewLoginMethodHandler.this.w(this.f8483b, bundle, facebookException);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        kotlin.jvm.internal.k.f(loginClient, "loginClient");
        this.f8468l = "web_view";
        this.f8469m = AccessTokenSource.WEB_VIEW;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public void b() {
        WebDialog webDialog = this.f8466j;
        if (webDialog != null) {
            if (webDialog != null) {
                webDialog.cancel();
            }
            this.f8466j = null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public String f() {
        return this.f8468l;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean i() {
        return true;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int o(LoginClient.Request request) {
        kotlin.jvm.internal.k.f(request, "request");
        Bundle bundleP = p(q(request), request);
        e eVar = new e(request);
        String strA = LoginClient.f8399q.a();
        this.f8467k = strA;
        a("e2e", strA);
        androidx.fragment.app.p pVarJ = d().j();
        if (pVarJ == null) {
            return 0;
        }
        boolean zY = w0.Y(pVarJ);
        a aVar = new a(this, pVarJ, request.b(), bundleP, request);
        String str = this.f8467k;
        kotlin.jvm.internal.k.d(str, "null cannot be cast to non-null type kotlin.String");
        this.f8466j = aVar.m(str).p(zY).k(request.d()).q(request.m()).r(request.n()).o(request.u()).s(request.H()).h(eVar).a();
        com.facebook.internal.l lVar = new com.facebook.internal.l();
        lVar.setRetainInstance(true);
        lVar.r(this.f8466j);
        lVar.show(pVarJ.getSupportFragmentManager(), "FacebookDialogFragment");
        return 1;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    public AccessTokenSource s() {
        return this.f8469m;
    }

    public final void w(LoginClient.Request request, Bundle bundle, FacebookException facebookException) {
        kotlin.jvm.internal.k.f(request, "request");
        super.u(request, bundle, facebookException);
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.k.f(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeString(this.f8467k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewLoginMethodHandler(Parcel source) {
        super(source);
        kotlin.jvm.internal.k.f(source, "source");
        this.f8468l = "web_view";
        this.f8469m = AccessTokenSource.WEB_VIEW;
        this.f8467k = source.readString();
    }
}
