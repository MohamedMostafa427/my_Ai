package com.facebook.login;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.AccessTokenSource;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.h0;
import com.facebook.internal.w0;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class CustomTabLoginMethodHandler extends WebLoginMethodHandler {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f8338p;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f8339j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f8340k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f8341l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f8342m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AccessTokenSource f8343n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f8337o = new b(null);
    public static final Parcelable.Creator<CustomTabLoginMethodHandler> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CustomTabLoginMethodHandler createFromParcel(Parcel source) {
            kotlin.jvm.internal.k.f(source, "source");
            return new CustomTabLoginMethodHandler(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CustomTabLoginMethodHandler[] newArray(int i10) {
            return new CustomTabLoginMethodHandler[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        kotlin.jvm.internal.k.f(loginClient, "loginClient");
        this.f8342m = "custom_tab";
        this.f8343n = AccessTokenSource.CHROME_CUSTOM_TAB;
        this.f8340k = w0.t(20);
        f8338p = false;
        this.f8341l = com.facebook.internal.e.c(B());
    }

    private final String A() {
        String str = this.f8339j;
        if (str != null) {
            return str;
        }
        String strA = com.facebook.internal.e.a();
        this.f8339j = strA;
        return strA;
    }

    private final String B() {
        return super.g();
    }

    private final void C(String str, final LoginClient.Request request) {
        int i10;
        if (str != null) {
            if (kotlin.text.f.L(str, "fbconnect://cct.", false, 2, null) || kotlin.text.f.L(str, super.g(), false, 2, null)) {
                Uri uri = Uri.parse(str);
                final Bundle bundleQ0 = w0.q0(uri.getQuery());
                bundleQ0.putAll(w0.q0(uri.getFragment()));
                if (!E(bundleQ0)) {
                    super.u(request, null, new FacebookException("Invalid state parameter"));
                    return;
                }
                String string = bundleQ0.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                if (string == null) {
                    string = bundleQ0.getString("error_type");
                }
                String string2 = bundleQ0.getString("error_msg");
                if (string2 == null) {
                    string2 = bundleQ0.getString("error_message");
                }
                if (string2 == null) {
                    string2 = bundleQ0.getString("error_description");
                }
                String string3 = bundleQ0.getString("error_code");
                if (string3 != null) {
                    try {
                        i10 = Integer.parseInt(string3);
                    } catch (NumberFormatException unused) {
                        i10 = -1;
                    }
                } else {
                    i10 = -1;
                }
                if (w0.e0(string) && w0.e0(string2) && i10 == -1) {
                    if (bundleQ0.containsKey("access_token")) {
                        super.u(request, bundleQ0, null);
                        return;
                    } else {
                        com.facebook.z.w().execute(new Runnable() { // from class: com.facebook.login.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                CustomTabLoginMethodHandler.D(this.f8484a, request, bundleQ0);
                            }
                        });
                        return;
                    }
                }
                if (string != null && (kotlin.jvm.internal.k.a(string, "access_denied") || kotlin.jvm.internal.k.a(string, "OAuthAccessDeniedException"))) {
                    super.u(request, null, new FacebookOperationCanceledException());
                } else if (i10 == 4201) {
                    super.u(request, null, new FacebookOperationCanceledException());
                } else {
                    super.u(request, null, new FacebookServiceException(new FacebookRequestError(i10, string, string2), string2));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(CustomTabLoginMethodHandler this$0, LoginClient.Request request, Bundle values) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(request, "$request");
        kotlin.jvm.internal.k.f(values, "$values");
        try {
            this$0.u(request, this$0.k(request, values), null);
        } catch (FacebookException e10) {
            this$0.u(request, null, e10);
        }
    }

    private final boolean E(Bundle bundle) {
        try {
            String string = bundle.getString(RemoteConfigConstants.ResponseFieldKey.STATE);
            if (string == null) {
                return false;
            }
            return kotlin.jvm.internal.k.a(new JSONObject(string).getString("7_challenge"), this.f8340k);
        } catch (JSONException unused) {
            return false;
        }
    }

    private final String z(String str) {
        return "intent://" + str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public String f() {
        return this.f8342m;
    }

    @Override // com.facebook.login.LoginMethodHandler
    protected String g() {
        return this.f8341l;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean j(int i10, int i11, Intent intent) {
        if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.f7208n, false)) {
            return super.j(i10, i11, intent);
        }
        if (i10 != 1) {
            return super.j(i10, i11, intent);
        }
        LoginClient.Request requestP = d().p();
        if (requestP == null) {
            return false;
        }
        if (i11 == -1) {
            C(intent != null ? intent.getStringExtra(CustomTabMainActivity.f7205k) : null, requestP);
            return true;
        }
        super.u(requestP, null, new FacebookOperationCanceledException());
        return false;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public void l(JSONObject param) throws JSONException {
        kotlin.jvm.internal.k.f(param, "param");
        param.put("7_challenge", this.f8340k);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int o(LoginClient.Request request) {
        kotlin.jvm.internal.k.f(request, "request");
        LoginClient loginClientD = d();
        if (g().length() == 0) {
            return 0;
        }
        Bundle bundleP = p(q(request), request);
        if (f8338p) {
            bundleP.putString("cct_over_app_switch", "1");
        }
        if (com.facebook.z.f8877s) {
            if (request.v()) {
                com.facebook.login.b.f8492a.c(h0.f8134c.a("oauth", bundleP));
            } else {
                com.facebook.login.b.f8492a.c(com.facebook.internal.d.f8081b.a("oauth", bundleP));
            }
        }
        androidx.fragment.app.p pVarJ = loginClientD.j();
        if (pVarJ == null) {
            return 0;
        }
        Intent intent = new Intent(pVarJ, (Class<?>) CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.f7202h, "oauth");
        intent.putExtra(CustomTabMainActivity.f7203i, bundleP);
        intent.putExtra(CustomTabMainActivity.f7204j, A());
        intent.putExtra(CustomTabMainActivity.f7206l, request.n().toString());
        Fragment fragmentL = loginClientD.l();
        if (fragmentL != null) {
            fragmentL.startActivityForResult(intent, 1);
        }
        return 1;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    protected Bundle p(Bundle parameters, LoginClient.Request request) {
        String strG;
        kotlin.jvm.internal.k.f(parameters, "parameters");
        kotlin.jvm.internal.k.f(request, "request");
        Bundle bundleP = super.p(parameters, request);
        String strR = request.r();
        if (strR == null || strR.length() == 0) {
            String strL = request.l();
            if (strL == null || strL.length() == 0) {
                strG = g();
            } else {
                String strL2 = request.l();
                kotlin.jvm.internal.k.c(strL2);
                strG = z(strL2);
            }
        } else {
            strG = request.r();
        }
        bundleP.putString("redirect_uri", strG);
        return bundleP;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    protected String r() {
        return "chrome_custom_tab";
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    public AccessTokenSource s() {
        return this.f8343n;
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.k.f(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeString(this.f8340k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLoginMethodHandler(Parcel source) {
        super(source);
        kotlin.jvm.internal.k.f(source, "source");
        this.f8342m = "custom_tab";
        this.f8343n = AccessTokenSource.CHROME_CUSTOM_TAB;
        this.f8340k = source.readString();
        this.f8341l = com.facebook.internal.e.c(B());
    }
}
