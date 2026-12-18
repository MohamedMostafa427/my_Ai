package com.facebook.login;

import android.app.Activity;
import android.app.Fragment;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookActivity;
import com.facebook.FacebookAuthorizationException;
import com.facebook.FacebookException;
import com.facebook.Profile;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.w0;
import com.facebook.internal.x0;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f8573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Set f8574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f8575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile t f8576m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SharedPreferences f8579c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f8581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f8582f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8585i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LoginBehavior f8577a = LoginBehavior.NATIVE_WITH_FALLBACK;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DefaultAudience f8578b = DefaultAudience.FRIENDS;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f8580d = "rerequest";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LoginTargetApp f8583g = LoginTargetApp.FACEBOOK;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a implements f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f8586a;

        public a(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            this.f8586a = activity;
        }

        @Override // com.facebook.login.f0
        public Activity a() {
            return this.f8586a;
        }

        @Override // com.facebook.login.f0
        public void startActivityForResult(Intent intent, int i10) {
            kotlin.jvm.internal.k.f(intent, "intent");
            a().startActivityForResult(intent, i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set d() {
            return kotlin.collections.c0.i("ads_management", "create_event", "rsvp_event");
        }

        public final u b(LoginClient.Request request, AccessToken newToken, AuthenticationToken authenticationToken) {
            kotlin.jvm.internal.k.f(request, "request");
            kotlin.jvm.internal.k.f(newToken, "newToken");
            Set setQ = request.q();
            Set setN0 = kotlin.collections.k.n0(kotlin.collections.k.J(newToken.j()));
            if (request.w()) {
                setN0.retainAll(setQ);
            }
            Set setN1 = kotlin.collections.k.n0(kotlin.collections.k.J(setQ));
            setN1.removeAll(setN0);
            return new u(newToken, authenticationToken, setN0, setN1);
        }

        public t c() {
            if (t.f8576m == null) {
                synchronized (this) {
                    t.f8576m = new t();
                    z7.m mVar = z7.m.f18828a;
                }
            }
            t tVar = t.f8576m;
            if (tVar != null) {
                return tVar;
            }
            kotlin.jvm.internal.k.u("instance");
            return null;
        }

        public final boolean e(String str) {
            return str != null && (kotlin.text.f.L(str, "publish", false, 2, null) || kotlin.text.f.L(str, "manage", false, 2, null) || t.f8574k.contains(str));
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class c extends i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.facebook.m f8587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8588b;

        public c(com.facebook.m mVar, String str) {
            this.f8587a = mVar;
            this.f8588b = str;
        }

        @Override // i.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, Collection permissions) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(permissions, "permissions");
            LoginClient.Request requestJ = t.this.j(new m(permissions, null, 2, null));
            String str = this.f8588b;
            if (str != null) {
                requestJ.A(str);
            }
            t.this.v(context, requestJ);
            Intent intentL = t.this.l(requestJ);
            if (t.this.A(intentL)) {
                return intentL;
            }
            FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
            t.this.n(context, LoginClient.Result.Code.ERROR, null, facebookException, false, requestJ);
            throw facebookException;
        }

        @Override // i.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.facebook.m.a c(int i10, Intent intent) {
            t.x(t.this, i10, intent, null, 4, null);
            int iB = CallbackManagerImpl.RequestCodeOffset.Login.b();
            com.facebook.m mVar = this.f8587a;
            if (mVar != null) {
                mVar.a(iB, i10, intent);
            }
            return new com.facebook.m.a(iB, i10, intent);
        }

        public final void f(com.facebook.m mVar) {
            this.f8587a = mVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class d implements f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.facebook.internal.b0 f8590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Activity f8591b;

        public d(com.facebook.internal.b0 fragment) {
            kotlin.jvm.internal.k.f(fragment, "fragment");
            this.f8590a = fragment;
            this.f8591b = fragment.a();
        }

        @Override // com.facebook.login.f0
        public Activity a() {
            return this.f8591b;
        }

        @Override // com.facebook.login.f0
        public void startActivityForResult(Intent intent, int i10) {
            kotlin.jvm.internal.k.f(intent, "intent");
            this.f8590a.d(intent, i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f8592a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static q f8593b;

        private e() {
        }

        /* JADX WARN: Code duplicated, block: B:12:0x000f A[Catch: all -> 0x0008, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:12:0x000f, B:14:0x0013, B:15:0x001e), top: B:20:0x0003 }] */
        /* JADX WARN: Code duplicated, block: B:14:0x0013 A[Catch: all -> 0x0008, TryCatch #0 {, blocks: (B:4:0x0003, B:12:0x000f, B:14:0x0013, B:15:0x001e), top: B:20:0x0003 }] */
        /* JADX WARN: Code duplicated, block: B:9:0x000c A[DONT_GENERATE] */
        /* JADX WARN: Instruction removed from duplicated block: B:9:0x000c, please report this as an issue */
        public final synchronized q a(Context context) {
            if (context != null) {
                if (context == null) {
                    return null;
                }
                if (f8593b == null) {
                    f8593b = new q(context, com.facebook.z.n());
                }
                return f8593b;
            }
            context = com.facebook.z.m();
            if (context == null) {
                return null;
            }
            if (f8593b == null) {
                f8593b = new q(context, com.facebook.z.n());
            }
            return f8593b;
            throw th;
        }
    }

    static {
        b bVar = new b(null);
        f8573j = bVar;
        f8574k = bVar.d();
        String string = t.class.toString();
        kotlin.jvm.internal.k.e(string, "LoginManager::class.java.toString()");
        f8575l = string;
    }

    public t() {
        x0.o();
        SharedPreferences sharedPreferences = com.facebook.z.m().getSharedPreferences("com.facebook.loginManager", 0);
        kotlin.jvm.internal.k.e(sharedPreferences, "getApplicationContext().…ER, Context.MODE_PRIVATE)");
        this.f8579c = sharedPreferences;
        if (!com.facebook.z.f8877s || com.facebook.internal.e.a() == null) {
            return;
        }
        s.b.a(com.facebook.z.m(), "com.android.chrome", new com.facebook.login.b());
        s.b.b(com.facebook.z.m(), com.facebook.z.m().getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean A(Intent intent) {
        return com.facebook.z.m().getPackageManager().resolveActivity(intent, 0) != null;
    }

    private final void D(boolean z10) {
        SharedPreferences.Editor editorEdit = this.f8579c.edit();
        editorEdit.putBoolean("express_login_allowed", z10);
        editorEdit.apply();
    }

    private final void K(f0 f0Var, LoginClient.Request request) {
        v(f0Var.a(), request);
        w0.l0(f8575l, "auth_logger_id: " + request.c());
        CallbackManagerImpl.f7900b.c(CallbackManagerImpl.RequestCodeOffset.Login.b(), new CallbackManagerImpl.a() { // from class: com.facebook.login.s
            @Override // com.facebook.internal.CallbackManagerImpl.a
            public final boolean a(int i10, Intent intent) {
                return t.L(this.f8572a, i10, intent);
            }
        });
        if (M(f0Var, request)) {
            return;
        }
        FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        n(f0Var.a(), LoginClient.Result.Code.ERROR, null, facebookException, false, request);
        throw facebookException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L(t this$0, int i10, Intent intent) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        return x(this$0, i10, intent, null, 4, null);
    }

    private final boolean M(f0 f0Var, LoginClient.Request request) {
        Intent intentL = l(request);
        if (!A(intentL)) {
            return false;
        }
        try {
            f0Var.startActivityForResult(intentL, LoginClient.f8399q.b());
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    private final void O(Collection collection) {
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (f8573j.e(str)) {
                throw new FacebookException("Cannot pass a publish or manage permission (" + str + ") to a request for read authorization");
            }
        }
    }

    private final void k(AccessToken accessToken, AuthenticationToken authenticationToken, LoginClient.Request request, FacebookException facebookException, boolean z10, com.facebook.o oVar) {
        if (accessToken != null) {
            AccessToken.f7130p.i(accessToken);
            Profile.f7289l.a();
        }
        if (authenticationToken != null) {
            AuthenticationToken.f7160j.a(authenticationToken);
        }
        if (oVar != null) {
            u uVarB = (accessToken == null || request == null) ? null : f8573j.b(request, accessToken, authenticationToken);
            if (z10 || (uVarB != null && uVarB.b().isEmpty())) {
                oVar.onCancel();
                return;
            }
            if (facebookException != null) {
                oVar.a(facebookException);
            } else {
                if (accessToken == null || uVarB == null) {
                    return;
                }
                D(true);
                oVar.onSuccess(uVarB);
            }
        }
    }

    public static t m() {
        return f8573j.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(Context context, LoginClient.Result.Code code, Map map, Exception exc, boolean z10, LoginClient.Request request) {
        q qVarA = e.f8592a.a(context);
        if (qVarA == null) {
            return;
        }
        if (request == null) {
            q.l(qVarA, "fb_mobile_login_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", null, 4, null);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("try_login_activity", z10 ? "1" : "0");
        map2.put("from_sso", "false");
        qVarA.g(request.c(), map2, code, map, exc, request.u() ? "foa_mobile_login_complete" : "fb_mobile_login_complete");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(Context context, LoginClient.Request request) {
        q qVarA = e.f8592a.a(context);
        if (qVarA == null || request == null) {
            return;
        }
        qVarA.j(request, request.u() ? "foa_mobile_login_start" : "fb_mobile_login_start");
    }

    public static /* synthetic */ boolean x(t tVar, int i10, Intent intent, com.facebook.o oVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onActivityResult");
        }
        if ((i11 & 4) != 0) {
            oVar = null;
        }
        return tVar.w(i10, intent, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(t this$0, com.facebook.o oVar, int i10, Intent intent) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        return this$0.w(i10, intent, oVar);
    }

    public final t B(String authType) {
        kotlin.jvm.internal.k.f(authType, "authType");
        this.f8580d = authType;
        return this;
    }

    public final t C(DefaultAudience defaultAudience) {
        kotlin.jvm.internal.k.f(defaultAudience, "defaultAudience");
        this.f8578b = defaultAudience;
        return this;
    }

    public final t E(boolean z10) {
        this.f8584h = z10;
        return this;
    }

    public final t F(LoginBehavior loginBehavior) {
        kotlin.jvm.internal.k.f(loginBehavior, "loginBehavior");
        this.f8577a = loginBehavior;
        return this;
    }

    public final t G(LoginTargetApp targetApp) {
        kotlin.jvm.internal.k.f(targetApp, "targetApp");
        this.f8583g = targetApp;
        return this;
    }

    public final t H(String str) {
        this.f8581e = str;
        return this;
    }

    public final t I(boolean z10) {
        this.f8582f = z10;
        return this;
    }

    public final t J(boolean z10) {
        this.f8585i = z10;
        return this;
    }

    public final void N(com.facebook.m mVar) {
        if (!(mVar instanceof CallbackManagerImpl)) {
            throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
        }
        ((CallbackManagerImpl) mVar).d(CallbackManagerImpl.RequestCodeOffset.Login.b());
    }

    public final c i(com.facebook.m mVar, String str) {
        return new c(mVar, str);
    }

    protected LoginClient.Request j(m loginConfig) {
        String strA;
        kotlin.jvm.internal.k.f(loginConfig, "loginConfig");
        CodeChallengeMethod codeChallengeMethod = CodeChallengeMethod.S256;
        try {
            strA = x.b(loginConfig.a(), codeChallengeMethod);
        } catch (FacebookException unused) {
            codeChallengeMethod = CodeChallengeMethod.PLAIN;
            strA = loginConfig.a();
        }
        CodeChallengeMethod codeChallengeMethod2 = codeChallengeMethod;
        String str = strA;
        LoginBehavior loginBehavior = this.f8577a;
        Set setO0 = kotlin.collections.k.o0(loginConfig.c());
        DefaultAudience defaultAudience = this.f8578b;
        String str2 = this.f8580d;
        String strN = com.facebook.z.n();
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.k.e(string, "randomUUID().toString()");
        LoginClient.Request request = new LoginClient.Request(loginBehavior, setO0, defaultAudience, str2, strN, string, this.f8583g, loginConfig.b(), loginConfig.a(), str, codeChallengeMethod2, com.facebook.z.F(), com.facebook.z.C());
        request.E(AccessToken.f7130p.g());
        request.C(this.f8581e);
        request.F(this.f8582f);
        request.B(this.f8584h);
        request.G(this.f8585i);
        j.a aVar = j.f8553a;
        String strA2 = aVar.a();
        if (strA2 != null) {
            request.z(strA2);
            aVar.b(null);
        }
        return request;
    }

    protected Intent l(LoginClient.Request request) {
        kotlin.jvm.internal.k.f(request, "request");
        Intent intent = new Intent();
        intent.setClass(com.facebook.z.m(), FacebookActivity.class);
        intent.setAction(request.m().toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable("request", request);
        intent.putExtra("com.facebook.LoginFragment:Request", bundle);
        return intent;
    }

    public final void o(Activity activity, m loginConfig) {
        kotlin.jvm.internal.k.f(activity, "activity");
        kotlin.jvm.internal.k.f(loginConfig, "loginConfig");
        K(new a(activity), j(loginConfig));
    }

    public final void p(Activity activity, Collection collection, String str) {
        kotlin.jvm.internal.k.f(activity, "activity");
        LoginClient.Request requestJ = j(new m(collection, null, 2, null));
        if (str != null) {
            requestJ.A(str);
        }
        K(new a(activity), requestJ);
    }

    public final void q(Fragment fragment, Collection collection, String str) {
        kotlin.jvm.internal.k.f(fragment, "fragment");
        s(new com.facebook.internal.b0(fragment), collection, str);
    }

    public final void r(androidx.fragment.app.Fragment fragment, Collection collection, String str) {
        kotlin.jvm.internal.k.f(fragment, "fragment");
        s(new com.facebook.internal.b0(fragment), collection, str);
    }

    public final void s(com.facebook.internal.b0 fragment, Collection collection, String str) {
        kotlin.jvm.internal.k.f(fragment, "fragment");
        LoginClient.Request requestJ = j(new m(collection, null, 2, null));
        if (str != null) {
            requestJ.A(str);
        }
        K(new d(fragment), requestJ);
    }

    public final void t(Activity activity, Collection collection) {
        kotlin.jvm.internal.k.f(activity, "activity");
        O(collection);
        o(activity, new m(collection, null, 2, null));
    }

    public void u() {
        AccessToken.f7130p.i(null);
        AuthenticationToken.f7160j.a(null);
        Profile.f7289l.c(null);
        D(false);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    public boolean w(int i10, Intent intent, com.facebook.o oVar) {
        LoginClient.Result.Code code;
        boolean z10;
        AccessToken accessToken;
        AuthenticationToken authenticationToken;
        Map map;
        LoginClient.Request request;
        AuthenticationToken authenticationToken2;
        LoginClient.Result.Code code2 = LoginClient.Result.Code.ERROR;
        FacebookException facebookException = null;
        boolean z11 = false;
        if (intent != null) {
            intent.setExtrasClassLoader(LoginClient.Result.class.getClassLoader());
            LoginClient.Result result = (LoginClient.Result) intent.getParcelableExtra("com.facebook.LoginFragment:Result");
            if (result != null) {
                LoginClient.Request request2 = result.f8441j;
                LoginClient.Result.Code code3 = result.f8436a;
                if (i10 != -1) {
                    z11 = i10 == 0;
                    accessToken = null;
                    authenticationToken2 = null;
                } else if (code3 == LoginClient.Result.Code.SUCCESS) {
                    accessToken = result.f8437c;
                    authenticationToken2 = result.f8438e;
                } else {
                    authenticationToken2 = null;
                    facebookException = new FacebookAuthorizationException(result.f8439h);
                    accessToken = null;
                }
                map = result.f8442k;
                request = request2;
                z10 = z11;
                authenticationToken = authenticationToken2;
                code = code3;
            } else {
                code = code2;
                accessToken = null;
                authenticationToken = null;
                map = null;
                request = null;
                z10 = false;
            }
        } else if (i10 == 0) {
            code = LoginClient.Result.Code.CANCEL;
            z10 = true;
            accessToken = null;
            authenticationToken = null;
            map = null;
            request = null;
        } else {
            code = code2;
            accessToken = null;
            authenticationToken = null;
            map = null;
            request = null;
            z10 = false;
        }
        if (facebookException == null && accessToken == null && !z10) {
            facebookException = new FacebookException("Unexpected call to LoginManager.onActivityResult");
        }
        FacebookException facebookException2 = facebookException;
        n(null, code, map, facebookException2, true, request);
        k(accessToken, authenticationToken, request, facebookException2, z10, oVar);
        return true;
    }

    public final void y(com.facebook.m mVar, final com.facebook.o oVar) {
        if (!(mVar instanceof CallbackManagerImpl)) {
            throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
        }
        ((CallbackManagerImpl) mVar).c(CallbackManagerImpl.RequestCodeOffset.Login.b(), new CallbackManagerImpl.a() { // from class: com.facebook.login.r
            @Override // com.facebook.internal.CallbackManagerImpl.a
            public final boolean a(int i10, Intent intent) {
                return t.z(this.f8570a, oVar, i10, intent);
            }
        });
    }
}
