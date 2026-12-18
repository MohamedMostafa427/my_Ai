package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.internal.q0;
import com.facebook.internal.w0;
import com.google.android.gms.common.Scopes;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class GetTokenLoginMethodHandler extends LoginMethodHandler {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k f8382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f8381j = new b(null);
    public static final Parcelable.Creator<GetTokenLoginMethodHandler> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GetTokenLoginMethodHandler createFromParcel(Parcel source) {
            kotlin.jvm.internal.k.f(source, "source");
            return new GetTokenLoginMethodHandler(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GetTokenLoginMethodHandler[] newArray(int i10) {
            return new GetTokenLoginMethodHandler[i10];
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c implements w0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bundle f8384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GetTokenLoginMethodHandler f8385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LoginClient.Request f8386c;

        c(Bundle bundle, GetTokenLoginMethodHandler getTokenLoginMethodHandler, LoginClient.Request request) {
            this.f8384a = bundle;
            this.f8385b = getTokenLoginMethodHandler;
            this.f8386c = request;
        }

        @Override // com.facebook.internal.w0.a
        public void a(JSONObject jSONObject) {
            try {
                this.f8384a.putString("com.facebook.platform.extra.USER_ID", jSONObject != null ? jSONObject.getString("id") : null);
                this.f8385b.s(this.f8386c, this.f8384a);
            } catch (JSONException e10) {
                this.f8385b.d().g(LoginClient.Result.b.d(LoginClient.Result.f8435m, this.f8385b.d().p(), "Caught exception", e10.getMessage(), null, 8, null));
            }
        }

        @Override // com.facebook.internal.w0.a
        public void b(FacebookException facebookException) {
            this.f8385b.d().g(LoginClient.Result.b.d(LoginClient.Result.f8435m, this.f8385b.d().p(), "Caught exception", facebookException != null ? facebookException.getMessage() : null, null, 8, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        kotlin.jvm.internal.k.f(loginClient, "loginClient");
        this.f8383i = "get_token";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(GetTokenLoginMethodHandler this$0, LoginClient.Request request, Bundle bundle) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(request, "$request");
        this$0.r(request, bundle);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public void b() {
        k kVar = this.f8382h;
        if (kVar != null) {
            kVar.b();
            kVar.f(null);
            this.f8382h = null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public String f() {
        return this.f8383i;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int o(final LoginClient.Request request) {
        kotlin.jvm.internal.k.f(request, "request");
        Context contextJ = d().j();
        if (contextJ == null) {
            contextJ = com.facebook.z.m();
        }
        k kVar = new k(contextJ, request);
        this.f8382h = kVar;
        if (!kVar.g()) {
            return 0;
        }
        d().s();
        q0.b bVar = new q0.b() { // from class: com.facebook.login.l
            @Override // com.facebook.internal.q0.b
            public final void a(Bundle bundle) {
                GetTokenLoginMethodHandler.t(this.f8555a, request, bundle);
            }
        };
        k kVar2 = this.f8382h;
        if (kVar2 == null) {
            return 1;
        }
        kVar2.f(bVar);
        return 1;
    }

    public final void q(LoginClient.Request request, Bundle result) {
        kotlin.jvm.internal.k.f(request, "request");
        kotlin.jvm.internal.k.f(result, "result");
        String string = result.getString("com.facebook.platform.extra.USER_ID");
        if (string != null && string.length() != 0) {
            s(request, result);
            return;
        }
        d().s();
        String string2 = result.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        if (string2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        kotlin.jvm.internal.k.e(string2, "checkNotNull(result.getS…ocol.EXTRA_ACCESS_TOKEN))");
        w0.H(string2, new c(result, this, request));
    }

    public final void r(LoginClient.Request request, Bundle bundle) {
        kotlin.jvm.internal.k.f(request, "request");
        k kVar = this.f8382h;
        if (kVar != null) {
            kVar.f(null);
        }
        this.f8382h = null;
        d().t();
        if (bundle != null) {
            List stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            if (stringArrayList == null) {
                stringArrayList = kotlin.collections.k.l();
            }
            Set<String> setQ = request.q();
            if (setQ == null) {
                setQ = kotlin.collections.c0.e();
            }
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (setQ.contains(Scopes.OPEN_ID) && (string == null || string.length() == 0)) {
                d().D();
                return;
            }
            if (stringArrayList.containsAll(setQ)) {
                q(request, bundle);
                return;
            }
            HashSet hashSet = new HashSet();
            for (String str : setQ) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                a("new_permissions", TextUtils.join(",", hashSet));
            }
            request.D(hashSet);
        }
        d().D();
    }

    public final void s(LoginClient.Request request, Bundle result) {
        LoginClient.Result resultD;
        kotlin.jvm.internal.k.f(request, "request");
        kotlin.jvm.internal.k.f(result, "result");
        try {
            LoginMethodHandler.a aVar = LoginMethodHandler.f8455e;
            resultD = LoginClient.Result.f8435m.b(request, aVar.a(result, AccessTokenSource.FACEBOOK_APPLICATION_SERVICE, request.b()), aVar.c(result, request.p()));
        } catch (FacebookException e10) {
            resultD = LoginClient.Result.b.d(LoginClient.Result.f8435m, d().p(), null, e10.getMessage(), null, 8, null);
        }
        d().h(resultD);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(Parcel source) {
        super(source);
        kotlin.jvm.internal.k.f(source, "source");
        this.f8383i = "get_token";
    }
}
