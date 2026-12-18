package com.facebook;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.facebook.internal.w0;
import com.facebook.login.LoginFragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class FacebookActivity extends androidx.fragment.app.p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7213c = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f7214e = FacebookActivity.class.getName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Fragment f7215a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    private final void H() {
        Intent requestIntent = getIntent();
        kotlin.jvm.internal.k.e(requestIntent, "requestIntent");
        FacebookException facebookExceptionV = com.facebook.internal.p0.v(com.facebook.internal.p0.A(requestIntent));
        Intent intent = getIntent();
        kotlin.jvm.internal.k.e(intent, "intent");
        setResult(0, com.facebook.internal.p0.p(intent, null, facebookExceptionV));
        finish();
    }

    public final Fragment F() {
        return this.f7215a;
    }

    protected Fragment G() {
        Intent intent = getIntent();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.k.e(supportFragmentManager, "supportFragmentManager");
        Fragment fragmentH0 = supportFragmentManager.h0("SingleFragment");
        if (fragmentH0 != null) {
            return fragmentH0;
        }
        if (kotlin.jvm.internal.k.a("FacebookDialogFragment", intent.getAction())) {
            com.facebook.internal.l lVar = new com.facebook.internal.l();
            lVar.setRetainInstance(true);
            lVar.show(supportFragmentManager, "SingleFragment");
            return lVar;
        }
        LoginFragment loginFragment = new LoginFragment();
        loginFragment.setRetainInstance(true);
        supportFragmentManager.n().b(f4.c.f13297c, loginFragment, "SingleFragment").g();
        return loginFragment;
    }

    @Override // androidx.fragment.app.p, android.app.Activity
    public void dump(String prefix, FileDescriptor fileDescriptor, PrintWriter writer, String[] strArr) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(prefix, "prefix");
            kotlin.jvm.internal.k.f(writer, "writer");
            p4.a.f16593a.a();
            super.dump(prefix, fileDescriptor, writer, strArr);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.k.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Fragment fragment = this.f7215a;
        if (fragment != null) {
            fragment.onConfigurationChanged(newConfig);
        }
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!z.L()) {
            w0.l0(f7214e, "Facebook SDK not initialized. Make sure you call sdkInitialize inside your Application's onCreate method.");
            Context applicationContext = getApplicationContext();
            kotlin.jvm.internal.k.e(applicationContext, "applicationContext");
            z.S(applicationContext);
        }
        setContentView(f4.d.f13301a);
        if (kotlin.jvm.internal.k.a("PassThrough", intent.getAction())) {
            H();
        } else {
            this.f7215a = G();
        }
    }
}
