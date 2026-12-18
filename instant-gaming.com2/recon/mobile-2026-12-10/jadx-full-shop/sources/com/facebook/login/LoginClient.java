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
import com.facebook.internal.y0;
import com.facebook.internal.z0;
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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class LoginClient implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LoginMethodHandler[] f8415a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8416c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Fragment f8417e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f8418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f8419i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f8420j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Request f8421k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map f8422l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Map f8423m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private q f8424n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f8425o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8426p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c f8413q = new c(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f8414r = LoginClient.class.getSimpleName();
    public static final Parcelable.Creator<LoginClient> CREATOR = new b();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Request implements Parcelable {
        public static final b A = new b(null);
        public static final Parcelable.Creator<Request> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LoginBehavior f8427a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set f8428c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final DefaultAudience f8429e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f8430h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f8431i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f8432j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f8433k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f8434l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f8435m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f8436n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f8437o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f8438p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f8439q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final LoginTargetApp f8440r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f8441s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f8442t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f8443u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private String f8444v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f8445w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f8446x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f8447y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final CodeChallengeMethod f8448z;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Request createFromParcel(Parcel source) {
                kotlin.jvm.internal.j.f(source, "source");
                return new Request(source, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Request[] newArray(int i10) {
                return new Request[i10];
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

        public /* synthetic */ Request(Parcel parcel, kotlin.jvm.internal.f fVar) {
            this(parcel);
        }

        public final void A(String str) {
            kotlin.jvm.internal.j.f(str, "<set-?>");
            this.f8433k = str;
        }

        public final void B(boolean z10) {
            this.f8441s = z10;
        }

        public final void C(String str) {
            this.f8438p = str;
        }

        public final void D(Set set) {
            kotlin.jvm.internal.j.f(set, "<set-?>");
            this.f8428c = set;
        }

        public final void E(boolean z10) {
            this.f8434l = z10;
        }

        public final void F(boolean z10) {
            this.f8439q = z10;
        }

        public final void G(boolean z10) {
            this.f8442t = z10;
        }

        public final boolean H() {
            return this.f8442t;
        }

        public final String a() {
            return this.f8444v;
        }

        public final String b() {
            return this.f8430h;
        }

        public final String c() {
            return this.f8433k;
        }

        public final String d() {
            return this.f8436n;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final String e() {
            return this.f8447y;
        }

        public final CodeChallengeMethod f() {
            return this.f8448z;
        }

        public final String g() {
            return this.f8446x;
        }

        public final DefaultAudience h() {
            return this.f8429e;
        }

        public final String i() {
            return this.f8437o;
        }

        public final String j() {
            return this.f8435m;
        }

        public final boolean k() {
            return this.f8443u;
        }

        public final String l() {
            return this.f8432j;
        }

        public final LoginBehavior m() {
            return this.f8427a;
        }

        public final LoginTargetApp n() {
            return this.f8440r;
        }

        public final String o() {
            return this.f8438p;
        }

        public final String p() {
            return this.f8445w;
        }

        public final Set q() {
            return this.f8428c;
        }

        public final String r() {
            return this.f8431i;
        }

        public final boolean s() {
            return this.f8439q;
        }

        public final boolean t() {
            Iterator it = this.f8428c.iterator();
            while (it.hasNext()) {
                if (t.f8587j.e((String) it.next())) {
                    return true;
                }
            }
            return false;
        }

        public final boolean u() {
            return this.f8441s;
        }

        public final boolean v() {
            return this.f8440r == LoginTargetApp.INSTAGRAM;
        }

        public final boolean w() {
            return this.f8434l;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i10) {
            kotlin.jvm.internal.j.f(dest, "dest");
            dest.writeString(this.f8427a.name());
            dest.writeStringList(new ArrayList(this.f8428c));
            dest.writeString(this.f8429e.name());
            dest.writeString(this.f8430h);
            dest.writeString(this.f8431i);
            dest.writeString(this.f8432j);
            dest.writeString(this.f8433k);
            dest.writeByte(this.f8434l ? (byte) 1 : (byte) 0);
            dest.writeString(this.f8435m);
            dest.writeString(this.f8436n);
            dest.writeString(this.f8437o);
            dest.writeString(this.f8438p);
            dest.writeByte(this.f8439q ? (byte) 1 : (byte) 0);
            dest.writeString(this.f8440r.name());
            dest.writeByte(this.f8441s ? (byte) 1 : (byte) 0);
            dest.writeByte(this.f8442t ? (byte) 1 : (byte) 0);
            dest.writeByte(this.f8443u ? (byte) 1 : (byte) 0);
            dest.writeString(this.f8444v);
            dest.writeString(this.f8445w);
            dest.writeString(this.f8446x);
            dest.writeString(this.f8447y);
            CodeChallengeMethod codeChallengeMethod = this.f8448z;
            dest.writeString(codeChallengeMethod != null ? codeChallengeMethod.name() : null);
        }

        public final void z(String str) {
            this.f8444v = str;
        }

        public Request(LoginBehavior loginBehavior, Set set, DefaultAudience defaultAudience, String authType, String applicationId, String authId, LoginTargetApp loginTargetApp, String str, String str2, String str3, CodeChallengeMethod codeChallengeMethod, String str4, String str5) {
            kotlin.jvm.internal.j.f(loginBehavior, "loginBehavior");
            kotlin.jvm.internal.j.f(defaultAudience, "defaultAudience");
            kotlin.jvm.internal.j.f(authType, "authType");
            kotlin.jvm.internal.j.f(applicationId, "applicationId");
            kotlin.jvm.internal.j.f(authId, "authId");
            this.f8427a = loginBehavior;
            this.f8428c = set == null ? new HashSet() : set;
            this.f8429e = defaultAudience;
            this.f8436n = authType;
            this.f8430h = applicationId;
            this.f8431i = str4;
            this.f8432j = str5;
            this.f8433k = authId;
            this.f8440r = loginTargetApp == null ? LoginTargetApp.FACEBOOK : loginTargetApp;
            if (str == null || str.length() == 0) {
                String string = UUID.randomUUID().toString();
                kotlin.jvm.internal.j.e(string, "randomUUID().toString()");
                this.f8445w = string;
            } else {
                this.f8445w = str;
            }
            this.f8446x = str2;
            this.f8447y = str3;
            this.f8448z = codeChallengeMethod;
        }

        private Request(Parcel parcel) {
            DefaultAudience defaultAudienceValueOf;
            LoginTargetApp loginTargetAppValueOf;
            this.f8427a = LoginBehavior.valueOf(z0.n(parcel.readString(), "loginBehavior"));
            ArrayList arrayList = new ArrayList();
            parcel.readStringList(arrayList);
            this.f8428c = new HashSet(arrayList);
            String string = parcel.readString();
            if (string != null) {
                defaultAudienceValueOf = DefaultAudience.valueOf(string);
            } else {
                defaultAudienceValueOf = DefaultAudience.NONE;
            }
            this.f8429e = defaultAudienceValueOf;
            this.f8430h = z0.n(parcel.readString(), "applicationId");
            this.f8431i = parcel.readString();
            this.f8432j = parcel.readString();
            this.f8433k = z0.n(parcel.readString(), "authId");
            this.f8434l = parcel.readByte() != 0;
            this.f8435m = parcel.readString();
            this.f8436n = z0.n(parcel.readString(), "authType");
            this.f8437o = parcel.readString();
            this.f8438p = parcel.readString();
            this.f8439q = parcel.readByte() != 0;
            String string2 = parcel.readString();
            if (string2 != null) {
                loginTargetAppValueOf = LoginTargetApp.valueOf(string2);
            } else {
                loginTargetAppValueOf = LoginTargetApp.FACEBOOK;
            }
            this.f8440r = loginTargetAppValueOf;
            this.f8441s = parcel.readByte() != 0;
            this.f8442t = parcel.readByte() != 0;
            this.f8443u = parcel.readByte() != 0;
            this.f8444v = parcel.readString();
            this.f8445w = z0.n(parcel.readString(), "nonce");
            this.f8446x = parcel.readString();
            this.f8447y = parcel.readString();
            String string3 = parcel.readString();
            this.f8448z = string3 != null ? CodeChallengeMethod.valueOf(string3) : null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Result implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Code f8450a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AccessToken f8451c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AuthenticationToken f8452e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f8453h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f8454i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Request f8455j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Map f8456k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Map f8457l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final b f8449m = new b(null);
        public static final Parcelable.Creator<Result> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Result createFromParcel(Parcel source) {
                kotlin.jvm.internal.j.f(source, "source");
                return new Result(source, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Result[] newArray(int i10) {
                return new Result[i10];
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
                kotlin.jvm.internal.j.f(token, "token");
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
            kotlin.jvm.internal.j.f(dest, "dest");
            dest.writeString(this.f8450a.name());
            dest.writeParcelable(this.f8451c, i10);
            dest.writeParcelable(this.f8452e, i10);
            dest.writeString(this.f8453h);
            dest.writeString(this.f8454i);
            dest.writeParcelable(this.f8455j, i10);
            y0.J0(dest, this.f8456k);
            y0.J0(dest, this.f8457l);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(Request request, Code code, AccessToken accessToken, String str, String str2) {
            this(request, code, accessToken, null, str, str2);
            kotlin.jvm.internal.j.f(code, "code");
        }

        public Result(Request request, Code code, AccessToken accessToken, AuthenticationToken authenticationToken, String str, String str2) {
            kotlin.jvm.internal.j.f(code, "code");
            this.f8455j = request;
            this.f8451c = accessToken;
            this.f8452e = authenticationToken;
            this.f8453h = str;
            this.f8450a = code;
            this.f8454i = str2;
        }

        private Result(Parcel parcel) {
            String string = parcel.readString();
            this.f8450a = Code.valueOf(string == null ? Constants.IPC_BUNDLE_KEY_SEND_ERROR : string);
            this.f8451c = (AccessToken) parcel.readParcelable(AccessToken.class.getClassLoader());
            this.f8452e = (AuthenticationToken) parcel.readParcelable(AuthenticationToken.class.getClassLoader());
            this.f8453h = parcel.readString();
            this.f8454i = parcel.readString();
            this.f8455j = (Request) parcel.readParcelable(Request.class.getClassLoader());
            this.f8456k = y0.u0(parcel);
            this.f8457l = y0.u0(parcel);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LoginClient createFromParcel(Parcel source) {
            kotlin.jvm.internal.j.f(source, "source");
            return new LoginClient(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LoginClient[] newArray(int i10) {
            return new LoginClient[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("init", System.currentTimeMillis());
            } catch (JSONException e10) {
                y0.m0(LoginClient.f8414r, "Failed to create e2e JSON", e10);
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.j.e(string, "e2e.toString()");
            return string;
        }

        public final int b() {
            return CallbackManagerImpl.RequestCodeOffset.Login.b();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface d {
        void a(Result result);
    }

    public LoginClient(Fragment fragment) {
        kotlin.jvm.internal.j.f(fragment, "fragment");
        this.f8416c = -1;
        z(fragment);
    }

    private final void b(String str, String str2, boolean z10) {
        Map map = this.f8422l;
        if (map == null) {
            map = new HashMap();
        }
        if (this.f8422l == null) {
            this.f8422l = map;
        }
        if (map.containsKey(str) && z10) {
            str2 = ((String) map.get(str)) + ',' + str2;
        }
        map.put(str, str2);
    }

    private final void i() {
        g(Result.b.d(Result.f8449m, this.f8421k, "Login attempt failed.", null, null, 8, null));
    }

    private final q o() {
        String strN;
        q qVar = this.f8424n;
        if (qVar != null) {
            String strB = qVar.b();
            Request request = this.f8421k;
            if (kotlin.jvm.internal.j.a(strB, request != null ? request.b() : null)) {
                return qVar;
            }
        }
        Context contextJ = j();
        if (contextJ == null) {
            contextJ = com.facebook.z.m();
        }
        Request request2 = this.f8421k;
        if (request2 == null || (strN = request2.b()) == null) {
            strN = com.facebook.z.n();
        }
        q qVar2 = new q(contextJ, strN);
        this.f8424n = qVar2;
        return qVar2;
    }

    private final void q(String str, Result result, Map map) {
        r(str, result.f8450a.b(), result.f8453h, result.f8454i, map);
    }

    private final void r(String str, String str2, String str3, String str4, Map map) {
        Request request = this.f8421k;
        if (request == null) {
            o().k("fb_mobile_login_method_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", str);
        } else {
            o().d(request.c(), str, str2, str3, str4, map, request.u() ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete");
        }
    }

    private final void u(Result result) {
        d dVar = this.f8418h;
        if (dVar != null) {
            dVar.a(result);
        }
    }

    public final void A(d dVar) {
        this.f8418h = dVar;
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
        Request request = this.f8421k;
        if (request == null) {
            return false;
        }
        int iO = loginMethodHandlerK.o(request);
        this.f8425o = 0;
        if (iO > 0) {
            o().f(request.c(), loginMethodHandlerK.f(), request.u() ? "foa_mobile_login_method_start" : "fb_mobile_login_method_start");
            this.f8426p = iO;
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
        LoginMethodHandler[] loginMethodHandlerArr = loginClient.f8415a;
        while (loginMethodHandlerArr != null) {
            int i10 = loginClient.f8416c;
            if (i10 >= loginMethodHandlerArr.length - 1) {
                break;
            }
            loginClient.f8416c = i10 + 1;
            if (C()) {
                return;
            }
        }
        if (loginClient.f8421k != null) {
            i();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031 A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:6:0x0013, B:8:0x0021, B:12:0x0040, B:11:0x0031), top: B:18:0x0013 }] */
    public final void E(Result pendingResult) {
        Result resultB;
        kotlin.jvm.internal.j.f(pendingResult, "pendingResult");
        if (pendingResult.f8451c == null) {
            throw new FacebookException("Can't validate without a token");
        }
        AccessToken accessTokenE = AccessToken.f7143p.e();
        AccessToken accessToken = pendingResult.f8451c;
        if (accessTokenE != null) {
            try {
                if (kotlin.jvm.internal.j.a(accessTokenE.m(), accessToken.m())) {
                    resultB = Result.f8449m.b(this.f8421k, pendingResult.f8451c, pendingResult.f8452e);
                } else {
                    resultB = Result.b.d(Result.f8449m, this.f8421k, "User logged in as different Facebook user.", null, null, 8, null);
                }
            } catch (Exception e10) {
                g(Result.b.d(Result.f8449m, this.f8421k, "Caught exception", e10.getMessage(), null, 8, null));
                return;
            }
        } else {
            resultB = Result.b.d(Result.f8449m, this.f8421k, "User logged in as different Facebook user.", null, null, 8, null);
        }
        g(resultB);
    }

    public final void c(Request request) {
        if (request == null) {
            return;
        }
        if (this.f8421k != null) {
            throw new FacebookException("Attempted to authorize while a request is pending.");
        }
        if (!AccessToken.f7143p.g() || e()) {
            this.f8421k = request;
            this.f8415a = m(request);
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
        if (this.f8420j) {
            return true;
        }
        if (f("android.permission.INTERNET") == 0) {
            this.f8420j = true;
            return true;
        }
        androidx.fragment.app.p pVarJ = j();
        g(Result.b.d(Result.f8449m, this.f8421k, pVarJ != null ? pVarJ.getString(f4.e.f13324c) : null, pVarJ != null ? pVarJ.getString(f4.e.f13323b) : null, null, 8, null));
        return false;
    }

    public final int f(String permission) {
        kotlin.jvm.internal.j.f(permission, "permission");
        androidx.fragment.app.p pVarJ = j();
        if (pVarJ != null) {
            return pVarJ.checkCallingOrSelfPermission(permission);
        }
        return -1;
    }

    public final void g(Result outcome) {
        kotlin.jvm.internal.j.f(outcome, "outcome");
        LoginMethodHandler loginMethodHandlerK = k();
        if (loginMethodHandlerK != null) {
            q(loginMethodHandlerK.f(), outcome, loginMethodHandlerK.e());
        }
        Map map = this.f8422l;
        if (map != null) {
            outcome.f8456k = map;
        }
        Map map2 = this.f8423m;
        if (map2 != null) {
            outcome.f8457l = map2;
        }
        this.f8415a = null;
        this.f8416c = -1;
        this.f8421k = null;
        this.f8422l = null;
        this.f8425o = 0;
        this.f8426p = 0;
        u(outcome);
    }

    public final void h(Result outcome) {
        kotlin.jvm.internal.j.f(outcome, "outcome");
        if (outcome.f8451c == null || !AccessToken.f7143p.g()) {
            g(outcome);
        } else {
            E(outcome);
        }
    }

    public final androidx.fragment.app.p j() {
        Fragment fragment = this.f8417e;
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    public final LoginMethodHandler k() {
        LoginMethodHandler[] loginMethodHandlerArr;
        int i10 = this.f8416c;
        if (i10 < 0 || (loginMethodHandlerArr = this.f8415a) == null) {
            return null;
        }
        return loginMethodHandlerArr[i10];
    }

    public final Fragment l() {
        return this.f8417e;
    }

    public LoginMethodHandler[] m(Request request) {
        kotlin.jvm.internal.j.f(request, "request");
        ArrayList arrayList = new ArrayList();
        LoginBehavior loginBehaviorM = request.m();
        if (!request.v()) {
            if (loginBehaviorM.d()) {
                arrayList.add(new GetTokenLoginMethodHandler(this));
            }
            if (!com.facebook.z.f8893u && loginBehaviorM.h()) {
                arrayList.add(new KatanaProxyLoginMethodHandler(this));
            }
        } else if (!com.facebook.z.f8893u && loginBehaviorM.g()) {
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
        return this.f8421k != null && this.f8416c >= 0;
    }

    public final Request p() {
        return this.f8421k;
    }

    public final void s() {
        a aVar = this.f8419i;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void t() {
        a aVar = this.f8419i;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final boolean v(int i10, int i11, Intent intent) {
        this.f8425o++;
        if (this.f8421k != null) {
            if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.f7221n, false)) {
                D();
                return false;
            }
            LoginMethodHandler loginMethodHandlerK = k();
            if (loginMethodHandlerK != null && (!loginMethodHandlerK.n() || intent != null || this.f8425o >= this.f8426p)) {
                return loginMethodHandlerK.j(i10, i11, intent);
            }
        }
        return false;
    }

    public final void w(a aVar) {
        this.f8419i = aVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.j.f(dest, "dest");
        dest.writeParcelableArray(this.f8415a, i10);
        dest.writeInt(this.f8416c);
        dest.writeParcelable(this.f8421k, i10);
        y0.J0(dest, this.f8422l);
        y0.J0(dest, this.f8423m);
    }

    public final void z(Fragment fragment) {
        if (this.f8417e != null) {
            throw new FacebookException("Can't set fragment once it is already set.");
        }
        this.f8417e = fragment;
    }

    public LoginClient(Parcel source) {
        kotlin.jvm.internal.j.f(source, "source");
        this.f8416c = -1;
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
        this.f8415a = (LoginMethodHandler[]) arrayList.toArray(new LoginMethodHandler[0]);
        this.f8416c = source.readInt();
        this.f8421k = (Request) source.readParcelable(Request.class.getClassLoader());
        Map mapU0 = y0.u0(source);
        this.f8422l = mapU0 != null ? kotlin.collections.w.t(mapU0) : null;
        Map mapU1 = y0.u0(source);
        this.f8423m = mapU1 != null ? kotlin.collections.w.t(mapU1) : null;
    }
}
