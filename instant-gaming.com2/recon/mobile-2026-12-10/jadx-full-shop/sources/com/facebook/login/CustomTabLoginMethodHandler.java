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
import com.facebook.internal.y0;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class CustomTabLoginMethodHandler extends WebLoginMethodHandler {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f8352p;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f8353j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f8354k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f8355l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f8356m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AccessTokenSource f8357n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f8351o = new b(null);
    public static final Parcelable.Creator<CustomTabLoginMethodHandler> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CustomTabLoginMethodHandler createFromParcel(Parcel source) {
            kotlin.jvm.internal.j.f(source, "source");
            return new CustomTabLoginMethodHandler(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CustomTabLoginMethodHandler[] newArray(int i10) {
            return new CustomTabLoginMethodHandler[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        kotlin.jvm.internal.j.f(loginClient, "loginClient");
        this.f8356m = "custom_tab";
        this.f8357n = AccessTokenSource.CHROME_CUSTOM_TAB;
        this.f8354k = y0.t(20);
        f8352p = false;
        this.f8355l = com.facebook.internal.e.c(B());
    }

    private final String A() {
        String str = this.f8353j;
        if (str != null) {
            return str;
        }
        String strA = com.facebook.internal.e.a();
        this.f8353j = strA;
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
                final Bundle bundleQ0 = y0.q0(uri.getQuery());
                bundleQ0.putAll(y0.q0(uri.getFragment()));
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
                if (y0.e0(string) && y0.e0(string2) && i10 == -1) {
                    if (bundleQ0.containsKey("access_token")) {
                        super.u(request, bundleQ0, null);
                        return;
                    } else {
                        com.facebook.z.w().execute(new Runnable() { // from class: com.facebook.login.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                CustomTabLoginMethodHandler.D(this.f8498a, request, bundleQ0);
                            }
                        });
                        return;
                    }
                }
                if (string != null && (kotlin.jvm.internal.j.a(string, "access_denied") || kotlin.jvm.internal.j.a(string, "OAuthAccessDeniedException"))) {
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
        kotlin.jvm.internal.j.f(this$0, "this$0");
        kotlin.jvm.internal.j.f(request, "$request");
        kotlin.jvm.internal.j.f(values, "$values");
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
            return kotlin.jvm.internal.j.a(new JSONObject(string).getString("7_challenge"), this.f8354k);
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
        return this.f8356m;
    }

    @Override // com.facebook.login.LoginMethodHandler
    protected String g() {
        return this.f8355l;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean j(int i10, int i11, Intent intent) {
        if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.f7221n, false)) {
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
            C(intent != null ? intent.getStringExtra(CustomTabMainActivity.f7218k) : null, requestP);
            return true;
        }
        super.u(requestP, null, new FacebookOperationCanceledException());
        return false;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public void l(JSONObject param) throws JSONException {
        kotlin.jvm.internal.j.f(param, "param");
        param.put("7_challenge", this.f8354k);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int o(LoginClient.Request request) {
        kotlin.jvm.internal.j.f(request, "request");
        LoginClient loginClientD = d();
        if (g().length() == 0) {
            return 0;
        }
        Bundle bundleP = p(q(request), request);
        if (f8352p) {
            bundleP.putString("cct_over_app_switch", "1");
        }
        if (com.facebook.z.f8891s) {
            if (request.v()) {
                com.facebook.login.b.f8506a.c(h0.f8148c.a("oauth", bundleP));
            } else {
                com.facebook.login.b.f8506a.c(com.facebook.internal.d.f8089b.a("oauth", bundleP));
            }
        }
        androidx.fragment.app.p pVarJ = loginClientD.j();
        if (pVarJ == null) {
            return 0;
        }
        Intent intent = new Intent(pVarJ, (Class<?>) CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.f7215h, "oauth");
        intent.putExtra(CustomTabMainActivity.f7216i, bundleP);
        intent.putExtra(CustomTabMainActivity.f7217j, A());
        intent.putExtra(CustomTabMainActivity.f7219l, request.n().toString());
        Fragment fragmentL = loginClientD.l();
        if (fragmentL != null) {
            fragmentL.startActivityForResult(intent, 1);
        }
        return 1;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    protected Bundle p(Bundle parameters, LoginClient.Request request) {
        String strG;
        kotlin.jvm.internal.j.f(parameters, "parameters");
        kotlin.jvm.internal.j.f(request, "request");
        Bundle bundleP = super.p(parameters, request);
        String strR = request.r();
        if (strR == null || strR.length() == 0) {
            String strL = request.l();
            if (strL == null || strL.length() == 0) {
                strG = g();
            } else {
                String strL2 = request.l();
                kotlin.jvm.internal.j.c(strL2);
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
        return this.f8357n;
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.j.f(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeString(this.f8354k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLoginMethodHandler(Parcel source) {
        super(source);
        kotlin.jvm.internal.j.f(source, "source");
        this.f8356m = "custom_tab";
        this.f8357n = AccessTokenSource.CHROME_CUSTOM_TAB;
        this.f8354k = source.readString();
        this.f8355l = com.facebook.internal.e.c(B());
    }
}
