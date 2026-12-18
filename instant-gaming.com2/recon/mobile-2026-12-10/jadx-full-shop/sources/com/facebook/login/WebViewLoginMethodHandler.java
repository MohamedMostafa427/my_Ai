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
import com.facebook.internal.t0;
import com.facebook.internal.y0;
import com.google.firebase.messaging.Constants;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class WebViewLoginMethodHandler extends WebLoginMethodHandler {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private WebDialog f8480j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f8481k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f8482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AccessTokenSource f8483m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f8479n = new c(null);
    public static final Parcelable.Creator<WebViewLoginMethodHandler> CREATOR = new b();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class a extends WebDialog.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f8484h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private LoginBehavior f8485i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private LoginTargetApp f8486j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f8487k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f8488l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private LoginClient.Request f8489m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f8490n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f8491o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ WebViewLoginMethodHandler f8492p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(WebViewLoginMethodHandler webViewLoginMethodHandler, Context context, String applicationId, Bundle parameters, LoginClient.Request request) {
            super(context, applicationId, "oauth", parameters);
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(applicationId, "applicationId");
            kotlin.jvm.internal.j.f(parameters, "parameters");
            kotlin.jvm.internal.j.f(request, "request");
            this.f8492p = webViewLoginMethodHandler;
            this.f8484h = "fbconnect://success";
            this.f8485i = LoginBehavior.NATIVE_WITH_FALLBACK;
            this.f8486j = LoginTargetApp.FACEBOOK;
            this.f8489m = request;
        }

        @Override // com.facebook.internal.WebDialog.a
        public WebDialog a() {
            Bundle bundleF = f();
            kotlin.jvm.internal.j.d(bundleF, "null cannot be cast to non-null type android.os.Bundle");
            String strR = this.f8489m.r();
            boolean z10 = strR == null || strR.length() == 0;
            if (!bundleF.containsKey("redirect_uri")) {
                bundleF.putString("redirect_uri", this.f8484h);
            }
            bundleF.putString("client_id", c());
            bundleF.putString("e2e", j());
            bundleF.putString("response_type", this.f8486j == LoginTargetApp.INSTAGRAM ? "token,signed_request,graph_domain,granted_scopes" : "token,signed_request,graph_domain");
            bundleF.putString("return_scopes", "true");
            bundleF.putString("auth_type", i());
            bundleF.putString("login_behavior", this.f8485i.name());
            if (this.f8487k) {
                bundleF.putString("fx_app", this.f8486j.toString());
            }
            if (this.f8488l) {
                bundleF.putString("skip_dedupe", "true");
            }
            if (z10) {
                WebDialog.b bVar = WebDialog.f8002q;
                Context contextD = d();
                kotlin.jvm.internal.j.d(contextD, "null cannot be cast to non-null type android.content.Context");
                return bVar.d(contextD, "oauth", bundleF, g(), this.f8486j, e());
            }
            d.a aVar = d.f8493u;
            Context contextD2 = d();
            kotlin.jvm.internal.j.d(contextD2, "null cannot be cast to non-null type android.content.Context");
            int iG = g();
            LoginTargetApp loginTargetApp = this.f8486j;
            WebDialog.d dVarE = e();
            String strR2 = this.f8489m.r();
            kotlin.jvm.internal.j.c(strR2);
            return aVar.a(contextD2, "oauth", bundleF, iG, loginTargetApp, dVarE, strR2);
        }

        public final String i() {
            String str = this.f8491o;
            if (str != null) {
                return str;
            }
            kotlin.jvm.internal.j.u("authType");
            return null;
        }

        public final String j() {
            String str = this.f8490n;
            if (str != null) {
                return str;
            }
            kotlin.jvm.internal.j.u("e2e");
            return null;
        }

        public final a k(String authType) {
            kotlin.jvm.internal.j.f(authType, "authType");
            l(authType);
            return this;
        }

        public final void l(String str) {
            kotlin.jvm.internal.j.f(str, "<set-?>");
            this.f8491o = str;
        }

        public final a m(String e2e) {
            kotlin.jvm.internal.j.f(e2e, "e2e");
            n(e2e);
            return this;
        }

        public final void n(String str) {
            kotlin.jvm.internal.j.f(str, "<set-?>");
            this.f8490n = str;
        }

        public final a o(boolean z10) {
            this.f8487k = z10;
            return this;
        }

        public final a p(boolean z10) {
            this.f8484h = z10 ? "fbconnect://chrome_os_success" : "fbconnect://success";
            return this;
        }

        public final a q(LoginBehavior loginBehavior) {
            kotlin.jvm.internal.j.f(loginBehavior, "loginBehavior");
            this.f8485i = loginBehavior;
            return this;
        }

        public final a r(LoginTargetApp targetApp) {
            kotlin.jvm.internal.j.f(targetApp, "targetApp");
            this.f8486j = targetApp;
            return this;
        }

        public final a s(boolean z10) {
            this.f8488l = z10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WebViewLoginMethodHandler createFromParcel(Parcel source) {
            kotlin.jvm.internal.j.f(source, "source");
            return new WebViewLoginMethodHandler(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public WebViewLoginMethodHandler[] newArray(int i10) {
            return new WebViewLoginMethodHandler[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d extends WebDialog {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f8493u = new a(null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final String f8494t;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {

            /* JADX INFO: renamed from: com.facebook.login.WebViewLoginMethodHandler$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
            public /* synthetic */ class C0117a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f8495a;

                static {
                    int[] iArr = new int[LoginTargetApp.values().length];
                    try {
                        iArr[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f8495a = iArr;
                }
            }

            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final WebDialog a(Context context, String str, Bundle bundle, int i10, LoginTargetApp targetApp, WebDialog.d dVar, String customRedirectUri) {
                Uri uriG;
                kotlin.jvm.internal.j.f(context, "context");
                kotlin.jvm.internal.j.f(targetApp, "targetApp");
                kotlin.jvm.internal.j.f(customRedirectUri, "customRedirectUri");
                if (bundle == null) {
                    bundle = new Bundle();
                }
                Bundle bundle2 = new Bundle(bundle);
                bundle2.putString(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "touch");
                bundle2.putString("client_id", com.facebook.z.n());
                bundle2.putString("sdk", "android-" + com.facebook.z.G());
                if (C0117a.f8495a[targetApp.ordinal()] == 1) {
                    uriG = y0.g(t0.k(), "oauth/authorize", bundle2);
                } else {
                    uriG = y0.g(t0.b(), com.facebook.z.z() + "/dialog/" + str, bundle2);
                }
                WebDialog.b bVar = WebDialog.f8002q;
                WebDialog.s(context);
                String string = uriG.toString();
                kotlin.jvm.internal.j.e(string, "uri.toString()");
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
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(url, "url");
            kotlin.jvm.internal.j.f(customRedirectUri, "customRedirectUri");
            this.f8494t = customRedirectUri;
            A(customRedirectUri);
        }

        @Override // com.facebook.internal.WebDialog
        public Bundle w(String str) {
            if (str == null || this.f8494t.length() <= 0 || !kotlin.text.f.L(str, this.f8494t, false, 2, null)) {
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class e implements WebDialog.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LoginClient.Request f8497b;

        e(LoginClient.Request request) {
            this.f8497b = request;
        }

        @Override // com.facebook.internal.WebDialog.d
        public void a(Bundle bundle, FacebookException facebookException) {
            WebViewLoginMethodHandler.this.w(this.f8497b, bundle, facebookException);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        kotlin.jvm.internal.j.f(loginClient, "loginClient");
        this.f8482l = "web_view";
        this.f8483m = AccessTokenSource.WEB_VIEW;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public void b() {
        WebDialog webDialog = this.f8480j;
        if (webDialog != null) {
            if (webDialog != null) {
                webDialog.cancel();
            }
            this.f8480j = null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public String f() {
        return this.f8482l;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean i() {
        return true;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int o(LoginClient.Request request) {
        kotlin.jvm.internal.j.f(request, "request");
        Bundle bundleP = p(q(request), request);
        e eVar = new e(request);
        String strA = LoginClient.f8413q.a();
        this.f8481k = strA;
        a("e2e", strA);
        androidx.fragment.app.p pVarJ = d().j();
        if (pVarJ == null) {
            return 0;
        }
        boolean zY = y0.Y(pVarJ);
        a aVar = new a(this, pVarJ, request.b(), bundleP, request);
        String str = this.f8481k;
        kotlin.jvm.internal.j.d(str, "null cannot be cast to non-null type kotlin.String");
        this.f8480j = aVar.m(str).p(zY).k(request.d()).q(request.m()).r(request.n()).o(request.u()).s(request.H()).h(eVar).a();
        com.facebook.internal.l lVar = new com.facebook.internal.l();
        lVar.setRetainInstance(true);
        lVar.r(this.f8480j);
        lVar.show(pVarJ.getSupportFragmentManager(), "FacebookDialogFragment");
        return 1;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    public AccessTokenSource s() {
        return this.f8483m;
    }

    public final void w(LoginClient.Request request, Bundle bundle, FacebookException facebookException) {
        kotlin.jvm.internal.j.f(request, "request");
        super.u(request, bundle, facebookException);
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.j.f(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeString(this.f8481k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewLoginMethodHandler(Parcel source) {
        super(source);
        kotlin.jvm.internal.j.f(source, "source");
        this.f8482l = "web_view";
        this.f8483m = AccessTokenSource.WEB_VIEW;
        this.f8481k = source.readString();
    }
}
