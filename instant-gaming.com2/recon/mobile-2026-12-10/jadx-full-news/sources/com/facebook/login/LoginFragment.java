package com.facebook.login;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class LoginFragment extends Fragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f8448j = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8449a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LoginClient.Request f8450c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LoginClient f8451e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h.b f8452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f8453i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements LoginClient.a {
        b() {
        }

        @Override // com.facebook.login.LoginClient.a
        public void a() {
            LoginFragment.this.y();
        }

        @Override // com.facebook.login.LoginClient.a
        public void b() {
            LoginFragment.this.r();
        }
    }

    private final m8.l q(final androidx.fragment.app.p pVar) {
        return new m8.l() { // from class: com.facebook.login.LoginFragment$getLoginMethodHandlerCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void a(ActivityResult result) {
                kotlin.jvm.internal.k.f(result, "result");
                if (result.b() == -1) {
                    this.this$0.p().v(LoginClient.f8399q.b(), result.b(), result.a());
                } else {
                    pVar.finish();
                }
            }

            @Override // m8.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((ActivityResult) obj);
                return z7.m.f18828a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        View view = this.f8453i;
        if (view == null) {
            kotlin.jvm.internal.k.u("progressBar");
            view = null;
        }
        view.setVisibility(8);
        w();
    }

    private final void s(Activity activity) {
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity == null) {
            return;
        }
        this.f8449a = callingActivity.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(LoginFragment this$0, LoginClient.Result outcome) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        kotlin.jvm.internal.k.f(outcome, "outcome");
        this$0.v(outcome);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(m8.l tmp0, ActivityResult activityResult) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(activityResult);
    }

    private final void v(LoginClient.Result result) {
        this.f8450c = null;
        int i10 = result.f8436a == LoginClient.Result.Code.CANCEL ? 0 : -1;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.facebook.LoginFragment:Result", result);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        androidx.fragment.app.p activity = getActivity();
        if (!isAdded() || activity == null) {
            return;
        }
        activity.setResult(i10, intent);
        activity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        View view = this.f8453i;
        if (view == null) {
            kotlin.jvm.internal.k.u("progressBar");
            view = null;
        }
        view.setVisibility(0);
        x();
    }

    protected LoginClient m() {
        return new LoginClient(this);
    }

    public final h.b n() {
        h.b bVar = this.f8452h;
        if (bVar != null) {
            return bVar;
        }
        kotlin.jvm.internal.k.u("launcher");
        return null;
    }

    protected int o() {
        return f4.d.f13303c;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        p().v(i10, i11, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Bundle bundleExtra;
        super.onCreate(bundle);
        LoginClient loginClientM = bundle != null ? (LoginClient) bundle.getParcelable("loginClient") : null;
        if (loginClientM != null) {
            loginClientM.z(this);
        } else {
            loginClientM = m();
        }
        this.f8451e = loginClientM;
        p().A(new LoginClient.d() { // from class: com.facebook.login.n
            @Override // com.facebook.login.LoginClient.d
            public final void a(LoginClient.Result result) {
                LoginFragment.t(this.f8561a, result);
            }
        });
        androidx.fragment.app.p activity = getActivity();
        if (activity == null) {
            return;
        }
        s(activity);
        Intent intent = activity.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.f8450c = (LoginClient.Request) bundleExtra.getParcelable("request");
        }
        i.e eVar = new i.e();
        final m8.l lVarQ = q(activity);
        h.b bVarRegisterForActivityResult = registerForActivityResult(eVar, new h.a() { // from class: com.facebook.login.o
            @Override // h.a
            public final void a(Object obj) {
                LoginFragment.u(lVarQ, (ActivityResult) obj);
            }
        });
        kotlin.jvm.internal.k.e(bVarRegisterForActivityResult, "registerForActivityResul…andlerCallback(activity))");
        this.f8452h = bVarRegisterForActivityResult;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(inflater, "inflater");
        View viewInflate = inflater.inflate(o(), viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(f4.c.f13298d);
        kotlin.jvm.internal.k.e(viewFindViewById, "view.findViewById<View>(…in_fragment_progress_bar)");
        this.f8453i = viewFindViewById;
        p().w(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        p().d();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        View view = getView();
        View viewFindViewById = view != null ? view.findViewById(f4.c.f13298d) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f8449a != null) {
            p().B(this.f8450c);
            return;
        }
        androidx.fragment.app.p activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.k.f(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelable("loginClient", p());
    }

    public final LoginClient p() {
        LoginClient loginClient = this.f8451e;
        if (loginClient != null) {
            return loginClient;
        }
        kotlin.jvm.internal.k.u("loginClient");
        return null;
    }

    protected void w() {
    }

    protected void x() {
    }
}
