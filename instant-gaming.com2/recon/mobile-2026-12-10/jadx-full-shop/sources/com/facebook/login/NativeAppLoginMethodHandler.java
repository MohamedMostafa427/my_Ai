package com.facebook.login;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import androidx.fragment.app.Fragment;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.t0;
import com.facebook.internal.y0;
import com.google.firebase.messaging.Constants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class NativeAppLoginMethodHandler extends LoginMethodHandler {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AccessTokenSource f8476h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        kotlin.jvm.internal.j.f(loginClient, "loginClient");
        this.f8476h = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
    }

    private final void A(final LoginClient.Request request, final Bundle bundle) {
        if (!bundle.containsKey("code") || y0.e0(bundle.getString("code"))) {
            w(request, bundle);
        } else {
            com.facebook.z.w().execute(new Runnable() { // from class: com.facebook.login.v
                @Override // java.lang.Runnable
                public final void run() {
                    NativeAppLoginMethodHandler.B(this.f8612a, request, bundle);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(NativeAppLoginMethodHandler this$0, LoginClient.Request request, Bundle extras) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        kotlin.jvm.internal.j.f(request, "$request");
        kotlin.jvm.internal.j.f(extras, "$extras");
        try {
            this$0.w(request, this$0.k(request, extras));
        } catch (FacebookServiceException e10) {
            FacebookRequestError facebookRequestErrorC = e10.c();
            this$0.v(request, facebookRequestErrorC.d(), facebookRequestErrorC.c(), String.valueOf(facebookRequestErrorC.b()));
        } catch (FacebookException e11) {
            this$0.v(request, null, e11.getMessage(), null);
        }
    }

    private final void q(LoginClient.Result result) {
        if (result != null) {
            d().h(result);
        } else {
            d().D();
        }
    }

    private final boolean z(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = com.facebook.z.m().getPackageManager().queryIntentActivities(intent, 65536);
        kotlin.jvm.internal.j.e(listQueryIntentActivities, "getApplicationContext()\n…nager.MATCH_DEFAULT_ONLY)");
        return !listQueryIntentActivities.isEmpty();
    }

    protected boolean C(Intent intent, int i10) {
        h.b bVarN;
        if (intent == null || !z(intent)) {
            return false;
        }
        Fragment fragmentL = d().l();
        z7.m mVar = null;
        LoginFragment loginFragment = fragmentL instanceof LoginFragment ? (LoginFragment) fragmentL : null;
        if (loginFragment != null && (bVarN = loginFragment.n()) != null) {
            bVarN.b(intent);
            mVar = z7.m.f18844a;
        }
        return mVar != null;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean j(int i10, int i11, Intent intent) {
        LoginClient.Request requestP = d().p();
        if (intent == null) {
            q(LoginClient.Result.f8449m.a(requestP, "Operation canceled"));
        } else if (i11 == 0) {
            u(requestP, intent);
        } else if (i11 != -1) {
            q(LoginClient.Result.b.d(LoginClient.Result.f8449m, requestP, "Unexpected resultCode from authorization.", null, null, 8, null));
        } else {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                q(LoginClient.Result.b.d(LoginClient.Result.f8449m, requestP, "Unexpected null from returned authorization data.", null, null, 8, null));
                return true;
            }
            String strR = r(extras);
            Object obj = extras.get("error_code");
            String string = obj != null ? obj.toString() : null;
            String strS = s(extras);
            String string2 = extras.getString("e2e");
            if (!y0.e0(string2)) {
                h(string2);
            }
            if (strR == null && string == null && strS == null && requestP != null) {
                A(requestP, extras);
            } else {
                v(requestP, strR, strS, string);
            }
        }
        return true;
    }

    protected String r(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) != null) {
            return string;
        }
        if (bundle != null) {
            return bundle.getString("error_type");
        }
        return null;
    }

    protected String s(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString("error_message")) != null) {
            return string;
        }
        if (bundle != null) {
            return bundle.getString("error_description");
        }
        return null;
    }

    public AccessTokenSource t() {
        return this.f8476h;
    }

    protected void u(LoginClient.Request request, Intent data) {
        Object obj;
        kotlin.jvm.internal.j.f(data, "data");
        Bundle extras = data.getExtras();
        String strR = r(extras);
        String string = (extras == null || (obj = extras.get("error_code")) == null) ? null : obj.toString();
        if (kotlin.jvm.internal.j.a(t0.c(), string)) {
            q(LoginClient.Result.f8449m.c(request, strR, s(extras), string));
        } else {
            q(LoginClient.Result.f8449m.a(request, strR));
        }
    }

    protected void v(LoginClient.Request request, String str, String str2, String str3) {
        if (str != null && kotlin.jvm.internal.j.a(str, "logged_out")) {
            CustomTabLoginMethodHandler.f8352p = true;
            q(null);
        } else if (kotlin.collections.k.F(t0.d(), str)) {
            q(null);
        } else if (kotlin.collections.k.F(t0.e(), str)) {
            q(LoginClient.Result.f8449m.a(request, null));
        } else {
            q(LoginClient.Result.f8449m.c(request, str, str2, str3));
        }
    }

    protected void w(LoginClient.Request request, Bundle extras) {
        kotlin.jvm.internal.j.f(request, "request");
        kotlin.jvm.internal.j.f(extras, "extras");
        try {
            LoginMethodHandler.a aVar = LoginMethodHandler.f8469e;
            q(LoginClient.Result.f8449m.b(request, aVar.b(request.q(), extras, t(), request.b()), aVar.d(extras, request.p())));
        } catch (FacebookException e10) {
            q(LoginClient.Result.b.d(LoginClient.Result.f8449m, request, null, e10.getMessage(), null, 8, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(Parcel source) {
        super(source);
        kotlin.jvm.internal.j.f(source, "source");
        this.f8476h = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
    }
}
