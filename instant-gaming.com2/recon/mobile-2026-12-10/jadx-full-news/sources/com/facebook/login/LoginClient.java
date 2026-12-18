package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookException;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.w0;
import com.facebook.internal.x0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class LoginClient implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LoginMethodHandler[] f8401a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8402c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Fragment f8403e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f8404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f8405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f8406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Request f8407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map f8408l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Map f8409m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private q f8410n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f8411o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8412p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c f8399q = new c(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f8400r = LoginClient.class.getSimpleName();
    public static final Parcelable.Creator<LoginClient> CREATOR = new b();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Request implements Parcelable {
        public static final b A = new b(null);
        public static final Parcelable.Creator<Request> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LoginBehavior f8413a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set f8414c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final DefaultAudience f8415e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f8416h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f8417i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f8418j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f8419k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f8420l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f8421m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f8422n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f8423o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f8424p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f8425q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final LoginTargetApp f8426r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f8427s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f8428t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f8429u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private String f8430v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f8431w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f8432x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f8433y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final CodeChallengeMethod f8434z;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Request createFromParcel(Parcel source) {
                kotlin.jvm.internal.k.f(source, "source");
                return new Request(source, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Request[] newArray(int i10) {
                return new Request[i10];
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

        public /* synthetic */ Request(Parcel parcel, kotlin.jvm.internal.f fVar) {
            this(parcel);
        }

        public final void A(String str) {
            kotlin.jvm.internal.k.f(str, "<set-?>");
            this.f8419k = str;
        }

        public final void B(boolean z10) {
            this.f8427s = z10;
        }

        public final void C(String str) {
            this.f8424p = str;
        }

        public final void D(Set set) {
            kotlin.jvm.internal.k.f(set, "<set-?>");
            this.f8414c = set;
        }

        public final void E(boolean z10) {
            this.f8420l = z10;
        }

        public final void F(boolean z10) {
            this.f8425q = z10;
        }

        public final void G(boolean z10) {
            this.f8428t = z10;
        }

        public final boolean H() {
            return this.f8428t;
        }

        public final String a() {
            return this.f8430v;
        }

        public final String b() {
            return this.f8416h;
        }

        public final String c() {
            return this.f8419k;
        }

        public final String d() {
            return this.f8422n;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final String e() {
            return this.f8433y;
        }

        public final CodeChallengeMethod f() {
            return this.f8434z;
        }

        public final String g() {
            return this.f8432x;
        }

        public final DefaultAudience h() {
            return this.f8415e;
        }

        public final String i() {
            return this.f8423o;
        }

        public final String j() {
            return this.f8421m;
        }

        public final boolean k() {
            return this.f8429u;
        }

        public final String l() {
            return this.f8418j;
        }

        public final LoginBehavior m() {
            return this.f8413a;
        }

        public final LoginTargetApp n() {
            return this.f8426r;
        }

        public final String o() {
            return this.f8424p;
        }

        public final String p() {
            return this.f8431w;
        }

        public final Set q() {
            return this.f8414c;
        }

        public final String r() {
            return this.f8417i;
        }

        public final boolean s() {
            return this.f8425q;
        }

        public final boolean t() {
            Iterator it = this.f8414c.iterator();
            while (it.hasNext()) {
                if (t.f8573j.e((String) it.next())) {
                    return true;
                }
            }
            return false;
        }

        public final boolean u() {
            return this.f8427s;
        }

        public final boolean v() {
            return this.f8426r == LoginTargetApp.INSTAGRAM;
        }

        public final boolean w() {
            return this.f8420l;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i10) {
            kotlin.jvm.internal.k.f(dest, "dest");
            dest.writeString(this.f8413a.name());
            dest.writeStringList(new ArrayList(this.f8414c));
            dest.writeString(this.f8415e.name());
            dest.writeString(this.f8416h);
            dest.writeString(this.f8417i);
            dest.writeString(this.f8418j);
            dest.writeString(this.f8419k);
            dest.writeByte(this.f8420l ? (byte) 1 : (byte) 0);
            dest.writeString(this.f8421m);
            dest.writeString(this.f8422n);
            dest.writeString(this.f8423o);
            dest.writeString(this.f8424p);
            dest.writeByte(this.f8425q ? (byte) 1 : (byte) 0);
            dest.writeString(this.f8426r.name());
            dest.writeByte(this.f8427s ? (byte) 1 : (byte) 0);
            dest.writeByte(this.f8428t ? (byte) 1 : (byte) 0);
            dest.writeByte(this.f8429u ? (byte) 1 : (byte) 0);
            dest.writeString(this.f8430v);
            dest.writeString(this.f8431w);
            dest.writeString(this.f8432x);
            dest.writeString(this.f8433y);
            CodeChallengeMethod codeChallengeMethod = this.f8434z;
            dest.writeString(codeChallengeMethod != null ? codeChallengeMethod.name() : null);
        }

        public final void z(String str) {
            this.f8430v = str;
        }

        public Request(LoginBehavior loginBehavior, Set set, DefaultAudience defaultAudience, String authType, String applicationId, String authId, LoginTargetApp loginTargetApp, String str, String str2, String str3, CodeChallengeMethod codeChallengeMethod, String str4, String str5) {
            kotlin.jvm.internal.k.f(loginBehavior, "loginBehavior");
            kotlin.jvm.internal.k.f(defaultAudience, "defaultAudience");
            kotlin.jvm.internal.k.f(authType, "authType");
            kotlin.jvm.internal.k.f(applicationId, "applicationId");
            kotlin.jvm.internal.k.f(authId, "authId");
            this.f8413a = loginBehavior;
            this.f8414c = set == null ? new HashSet() : set;
            this.f8415e = defaultAudience;
            this.f8422n = authType;
            this.f8416h = applicationId;
            this.f8417i = str4;
            this.f8418j = str5;
            this.f8419k = authId;
            this.f8426r = loginTargetApp == null ? LoginTargetApp.FACEBOOK : loginTargetApp;
            if (str == null || str.length() == 0) {
                String string = UUID.randomUUID().toString();
                kotlin.jvm.internal.k.e(string, "randomUUID().toString()");
                this.f8431w = string;
            } else {
                this.f8431w = str;
            }
            this.f8432x = str2;
            this.f8433y = str3;
            this.f8434z = codeChallengeMethod;
        }

        private Request(Parcel parcel) {
            DefaultAudience defaultAudienceValueOf;
            LoginTargetApp loginTargetAppValueOf;
            this.f8413a = LoginBehavior.valueOf(x0.n(parcel.readString(), "loginBehavior"));
            ArrayList arrayList = new ArrayList();
            parcel.readStringList(arrayList);
            this.f8414c = new HashSet(arrayList);
            String string = parcel.readString();
            if (string != null) {
                defaultAudienceValueOf = DefaultAudience.valueOf(string);
            } else {
                defaultAudienceValueOf = DefaultAudience.NONE;
            }
            this.f8415e = defaultAudienceValueOf;
            this.f8416h = x0.n(parcel.readString(), "applicationId");
            this.f8417i = parcel.readString();
            this.f8418j = parcel.readString();
            this.f8419k = x0.n(parcel.readString(), "authId");
            this.f8420l = parcel.readByte() != 0;
            this.f8421m = parcel.readString();
            this.f8422n = x0.n(parcel.readString(), "authType");
            this.f8423o = parcel.readString();
            this.f8424p = parcel.readString();
            this.f8425q = parcel.readByte() != 0;
            String string2 = parcel.readString();
            if (string2 != null) {
                loginTargetAppValueOf = LoginTargetApp.valueOf(string2);
            } else {
                loginTargetAppValueOf = LoginTargetApp.FACEBOOK;
            }
            this.f8426r = loginTargetAppValueOf;
            this.f8427s = parcel.readByte() != 0;
            this.f8428t = parcel.readByte() != 0;
            this.f8429u = parcel.readByte() != 0;
            this.f8430v = parcel.readString();
            this.f8431w = x0.n(parcel.readString(), "nonce");
            this.f8432x = parcel.readString();
            this.f8433y = parcel.readString();
            String string3 = parcel.readString();
            this.f8434z = string3 != null ? CodeChallengeMethod.valueOf(string3) : null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Result implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Code f8436a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AccessToken f8437c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AuthenticationToken f8438e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f8439h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f8440i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Request f8441j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Map f8442k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Map f8443l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final b f8435m = new b(null);
        public static final Parcelable.Creator<Result> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public enum Code {
            SUCCESS(FirebaseAnalytics.Param.SUCCESS),
            CANCEL("cancel"),
            ERROR(Constants.IPC_BUNDLE_KEY_SEND_ERROR);

            private final String loggingValue;

            Code(String str) {
                this.loggingValue = str;
            }

            public final String b() {
                return this.loggingValue;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Result createFromParcel(Parcel source) {
                kotlin.jvm.internal.k.f(source, "source");
                return new Result(source, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Result[] newArray(int i10) {
                return new Result[i10];
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class b {
            public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
                this();
            }

            public static /* synthetic */ Result d(b bVar, Request request, String str, String str2, String str3, int i10, Object obj) {
                if ((i10 & 8) != 0) {
                    str3 = null;
                }
                return bVar.c(request, str, str2, str3);
            }

            public final Result a(Request request, String str) {
                return new Result(request, Code.CANCEL, null, str, null);
            }

            public final Result b(Request request, AccessToken accessToken, AuthenticationToken authenticationToken) {
                return new Result(request, Code.SUCCESS, accessToken, authenticationToken, null, null);
            }

            public final Result c(Request request, String str, String str2, String str3) {
                ArrayList arrayList = new ArrayList();
                if (str != null) {
                    arrayList.add(str);
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
                return new Result(request, Code.ERROR, null, TextUtils.join(": ", arrayList), str3);
            }

            public final Result e(Request request, AccessToken token) {
                kotlin.jvm.internal.k.f(token, "token");
                return new Result(request, Code.SUCCESS, token, null, null);
            }

            private b() {
            }
        }

        public /* synthetic */ Result(Parcel parcel, kotlin.jvm.internal.f fVar) {
            this(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i10) {
            kotlin.jvm.internal.k.f(dest, "dest");
            dest.writeString(this.f8436a.name());
            dest.writeParcelable(this.f8437c, i10);
            dest.writeParcelable(this.f8438e, i10);
            dest.writeString(this.f8439h);
            dest.writeString(this.f8440i);
            dest.writeParcelable(this.f8441j, i10);
            w0.J0(dest, this.f8442k);
            w0.J0(dest, this.f8443l);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(Request request, Code code, AccessToken accessToken, String str, String str2) {
            this(request, code, accessToken, null, str, str2);
            kotlin.jvm.internal.k.f(code, "code");
        }

        public Result(Request request, Code code, AccessToken accessToken, AuthenticationToken authenticationToken, String str, String str2) {
            kotlin.jvm.internal.k.f(code, "code");
            this.f8441j = request;
            this.f8437c = accessToken;
            this.f8438e = authenticationToken;
            this.f8439h = str;
            this.f8436a = code;
            this.f8440i = str2;
        }

        private Result(Parcel parcel) {
            String string = parcel.readString();
            this.f8436a = Code.valueOf(string == null ? Constants.IPC_BUNDLE_KEY_SEND_ERROR : string);
            this.f8437c = (AccessToken) parcel.readParcelable(AccessToken.class.getClassLoader());
            this.f8438e = (AuthenticationToken) parcel.readParcelable(AuthenticationToken.class.getClassLoader());
            this.f8439h = parcel.readString();
            this.f8440i = parcel.readString();
            this.f8441j = (Request) parcel.readParcelable(Request.class.getClassLoader());
            this.f8442k = w0.u0(parcel);
            this.f8443l = w0.u0(parcel);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LoginClient createFromParcel(Parcel source) {
            kotlin.jvm.internal.k.f(source, "source");
            return new LoginClient(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LoginClient[] newArray(int i10) {
            return new LoginClient[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("init", System.currentTimeMillis());
            } catch (JSONException e10) {
                w0.m0(LoginClient.f8400r, "Failed to create e2e JSON", e10);
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.k.e(string, "e2e.toString()");
            return string;
        }

        public final int b() {
            return CallbackManagerImpl.RequestCodeOffset.Login.b();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface d {
        void a(Result result);
    }

    public LoginClient(Fragment fragment) {
        kotlin.jvm.internal.k.f(fragment, "fragment");
        this.f8402c = -1;
        z(fragment);
    }

    private final void b(String str, String str2, boolean z10) {
        Map map = this.f8408l;
        if (map == null) {
            map = new HashMap();
        }
        if (this.f8408l == null) {
            this.f8408l = map;
        }
        if (map.containsKey(str) && z10) {
            str2 = ((String) map.get(str)) + ',' + str2;
        }
        map.put(str, str2);
    }

    private final void i() {
        g(Result.b.d(Result.f8435m, this.f8407k, "Login attempt failed.", null, null, 8, null));
    }

    private final q o() {
        String strN;
        q qVar = this.f8410n;
        if (qVar != null) {
            String strB = qVar.b();
            Request request = this.f8407k;
            if (kotlin.jvm.internal.k.a(strB, request != null ? request.b() : null)) {
                return qVar;
            }
        }
        Context contextJ = j();
        if (contextJ == null) {
            contextJ = com.facebook.z.m();
        }
        Request request2 = this.f8407k;
        if (request2 == null || (strN = request2.b()) == null) {
            strN = com.facebook.z.n();
        }
        q qVar2 = new q(contextJ, strN);
        this.f8410n = qVar2;
        return qVar2;
    }

    private final void q(String str, Result result, Map map) {
        r(str, result.f8436a.b(), result.f8439h, result.f8440i, map);
    }

    private final void r(String str, String str2, String str3, String str4, Map map) {
        Request request = this.f8407k;
        if (request == null) {
            o().k("fb_mobile_login_method_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", str);
        } else {
            o().d(request.c(), str, str2, str3, str4, map, request.u() ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete");
        }
    }

    private final void u(Result result) {
        d dVar = this.f8404h;
        if (dVar != null) {
            dVar.a(result);
        }
    }

    public final void A(d dVar) {
        this.f8404h = dVar;
    }

    public final void B(Request request) {
        if (n()) {
            return;
        }
        c(request);
    }

    public final boolean C() {
        LoginMethodHandler loginMethodHandlerK = k();
        if (loginMethodHandlerK == null) {
            return false;
        }
        if (loginMethodHandlerK.i() && !e()) {
            b("no_internet_permission", "1", false);
            return false;
        }
        Request request = this.f8407k;
        if (request == null) {
            return false;
        }
        int iO = loginMethodHandlerK.o(request);
        this.f8411o = 0;
        if (iO > 0) {
            o().f(request.c(), loginMethodHandlerK.f(), request.u() ? "foa_mobile_login_method_start" : "fb_mobile_login_method_start");
            this.f8412p = iO;
        } else {
            o().e(request.c(), loginMethodHandlerK.f(), request.u() ? "foa_mobile_login_method_not_tried" : "fb_mobile_login_method_not_tried");
            b("not_tried", loginMethodHandlerK.f(), true);
        }
        return iO > 0;
    }

    public final void D() {
        LoginClient loginClient;
        LoginMethodHandler loginMethodHandlerK = k();
        if (loginMethodHandlerK != null) {
            loginClient = this;
            loginClient.r(loginMethodHandlerK.f(), "skipped", null, null, loginMethodHandlerK.e());
        } else {
            loginClient = this;
        }
        LoginMethodHandler[] loginMethodHandlerArr = loginClient.f8401a;
        while (loginMethodHandlerArr != null) {
            int i10 = loginClient.f8402c;
            if (i10 >= loginMethodHandlerArr.length - 1) {
                break;
            }
            loginClient.f8402c = i10 + 1;
            if (C()) {
                return;
            }
        }
        if (loginClient.f8407k != null) {
            i();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031 A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:6:0x0013, B:8:0x0021, B:12:0x0040, B:11:0x0031), top: B:18:0x0013 }] */
    public final void E(Result pendingResult) {
        Result resultB;
        kotlin.jvm.internal.k.f(pendingResult, "pendingResult");
        if (pendingResult.f8437c == null) {
            throw new FacebookException("Can't validate without a token");
        }
        AccessToken accessTokenE = AccessToken.f7130p.e();
        AccessToken accessToken = pendingResult.f8437c;
        if (accessTokenE != null) {
            try {
                if (kotlin.jvm.internal.k.a(accessTokenE.m(), accessToken.m())) {
                    resultB = Result.f8435m.b(this.f8407k, pendingResult.f8437c, pendingResult.f8438e);
                } else {
                    resultB = Result.b.d(Result.f8435m, this.f8407k, "User logged in as different Facebook user.", null, null, 8, null);
                }
            } catch (Exception e10) {
                g(Result.b.d(Result.f8435m, this.f8407k, "Caught exception", e10.getMessage(), null, 8, null));
                return;
            }
        } else {
            resultB = Result.b.d(Result.f8435m, this.f8407k, "User logged in as different Facebook user.", null, null, 8, null);
        }
        g(resultB);
    }

    public final void c(Request request) {
        if (request == null) {
            return;
        }
        if (this.f8407k != null) {
            throw new FacebookException("Attempted to authorize while a request is pending.");
        }
        if (!AccessToken.f7130p.g() || e()) {
            this.f8407k = request;
            this.f8401a = m(request);
            D();
        }
    }

    public final void d() {
        LoginMethodHandler loginMethodHandlerK = k();
        if (loginMethodHandlerK != null) {
            loginMethodHandlerK.b();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean e() {
        if (this.f8406j) {
            return true;
        }
        if (f("android.permission.INTERNET") == 0) {
            this.f8406j = true;
            return true;
        }
        androidx.fragment.app.p pVarJ = j();
        g(Result.b.d(Result.f8435m, this.f8407k, pVarJ != null ? pVarJ.getString(f4.e.f13307c) : null, pVarJ != null ? pVarJ.getString(f4.e.f13306b) : null, null, 8, null));
        return false;
    }

    public final int f(String permission) {
        kotlin.jvm.internal.k.f(permission, "permission");
        androidx.fragment.app.p pVarJ = j();
        if (pVarJ != null) {
            return pVarJ.checkCallingOrSelfPermission(permission);
        }
        return -1;
    }

    public final void g(Result outcome) {
        kotlin.jvm.internal.k.f(outcome, "outcome");
        LoginMethodHandler loginMethodHandlerK = k();
        if (loginMethodHandlerK != null) {
            q(loginMethodHandlerK.f(), outcome, loginMethodHandlerK.e());
        }
        Map map = this.f8408l;
        if (map != null) {
            outcome.f8442k = map;
        }
        Map map2 = this.f8409m;
        if (map2 != null) {
            outcome.f8443l = map2;
        }
        this.f8401a = null;
        this.f8402c = -1;
        this.f8407k = null;
        this.f8408l = null;
        this.f8411o = 0;
        this.f8412p = 0;
        u(outcome);
    }

    public final void h(Result outcome) {
        kotlin.jvm.internal.k.f(outcome, "outcome");
        if (outcome.f8437c == null || !AccessToken.f7130p.g()) {
            g(outcome);
        } else {
            E(outcome);
        }
    }

    public final androidx.fragment.app.p j() {
        Fragment fragment = this.f8403e;
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    public final LoginMethodHandler k() {
        LoginMethodHandler[] loginMethodHandlerArr;
        int i10 = this.f8402c;
        if (i10 < 0 || (loginMethodHandlerArr = this.f8401a) == null) {
            return null;
        }
        return loginMethodHandlerArr[i10];
    }

    public final Fragment l() {
        return this.f8403e;
    }

    public LoginMethodHandler[] m(Request request) {
        kotlin.jvm.internal.k.f(request, "request");
        ArrayList arrayList = new ArrayList();
        LoginBehavior loginBehaviorM = request.m();
        if (!request.v()) {
            if (loginBehaviorM.d()) {
                arrayList.add(new GetTokenLoginMethodHandler(this));
            }
            if (!com.facebook.z.f8879u && loginBehaviorM.h()) {
                arrayList.add(new KatanaProxyLoginMethodHandler(this));
            }
        } else if (!com.facebook.z.f8879u && loginBehaviorM.g()) {
            arrayList.add(new InstagramAppLoginMethodHandler(this));
        }
        if (loginBehaviorM.b()) {
            arrayList.add(new CustomTabLoginMethodHandler(this));
        }
        if (loginBehaviorM.i()) {
            arrayList.add(new WebViewLoginMethodHandler(this));
        }
        if (!request.v() && loginBehaviorM.c()) {
            arrayList.add(new DeviceAuthMethodHandler(this));
        }
        return (LoginMethodHandler[]) arrayList.toArray(new LoginMethodHandler[0]);
    }

    public final boolean n() {
        return this.f8407k != null && this.f8402c >= 0;
    }

    public final Request p() {
        return this.f8407k;
    }

    public final void s() {
        a aVar = this.f8405i;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void t() {
        a aVar = this.f8405i;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final boolean v(int i10, int i11, Intent intent) {
        this.f8411o++;
        if (this.f8407k != null) {
            if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.f7208n, false)) {
                D();
                return false;
            }
            LoginMethodHandler loginMethodHandlerK = k();
            if (loginMethodHandlerK != null && (!loginMethodHandlerK.n() || intent != null || this.f8411o >= this.f8412p)) {
                return loginMethodHandlerK.j(i10, i11, intent);
            }
        }
        return false;
    }

    public final void w(a aVar) {
        this.f8405i = aVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeParcelableArray(this.f8401a, i10);
        dest.writeInt(this.f8402c);
        dest.writeParcelable(this.f8407k, i10);
        w0.J0(dest, this.f8408l);
        w0.J0(dest, this.f8409m);
    }

    public final void z(Fragment fragment) {
        if (this.f8403e != null) {
            throw new FacebookException("Can't set fragment once it is already set.");
        }
        this.f8403e = fragment;
    }

    public LoginClient(Parcel source) {
        kotlin.jvm.internal.k.f(source, "source");
        this.f8402c = -1;
        Parcelable[] parcelableArray = source.readParcelableArray(LoginMethodHandler.class.getClassLoader());
        parcelableArray = parcelableArray == null ? new Parcelable[0] : parcelableArray;
        ArrayList arrayList = new ArrayList();
        int length = parcelableArray.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Parcelable parcelable = parcelableArray[i10];
            LoginMethodHandler loginMethodHandler = parcelable instanceof LoginMethodHandler ? (LoginMethodHandler) parcelable : null;
            if (loginMethodHandler != null) {
                loginMethodHandler.m(this);
            }
            if (loginMethodHandler != null) {
                arrayList.add(loginMethodHandler);
            }
            i10++;
        }
        this.f8401a = (LoginMethodHandler[]) arrayList.toArray(new LoginMethodHandler[0]);
        this.f8402c = source.readInt();
        this.f8407k = (Request) source.readParcelable(Request.class.getClassLoader());
        Map mapU0 = w0.u0(source);
        this.f8408l = mapU0 != null ? kotlin.collections.w.t(mapU0) : null;
        Map mapU1 = w0.u0(source);
        this.f8409m = mapU1 != null ? kotlin.collections.w.t(mapU1) : null;
    }
}
