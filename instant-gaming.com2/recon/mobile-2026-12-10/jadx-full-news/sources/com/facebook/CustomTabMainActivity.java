package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.internal.w0;
import com.facebook.login.LoginTargetApp;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class CustomTabMainActivity extends Activity {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7201e = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7202h = CustomTabMainActivity.class.getSimpleName() + ".extra_action";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7203i = CustomTabMainActivity.class.getSimpleName() + ".extra_params";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f7204j = CustomTabMainActivity.class.getSimpleName() + ".extra_chromePackage";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f7205k = CustomTabMainActivity.class.getSimpleName() + ".extra_url";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f7206l = CustomTabMainActivity.class.getSimpleName() + ".extra_targetApp";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f7207m = CustomTabMainActivity.class.getSimpleName() + ".action_refresh";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f7208n = CustomTabMainActivity.class.getSimpleName() + ".no_activity_exception";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7209a = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BroadcastReceiver f7210c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle b(String str) {
            Uri uri = Uri.parse(str);
            Bundle bundleQ0 = w0.q0(uri.getQuery());
            bundleQ0.putAll(w0.q0(uri.getFragment()));
            return bundleQ0;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7211a;

        static {
            int[] iArr = new int[LoginTargetApp.values().length];
            try {
                iArr[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f7211a = iArr;
        }
    }

    private final void a(int i10, Intent intent) {
        BroadcastReceiver broadcastReceiver = this.f7210c;
        if (broadcastReceiver != null) {
            q1.a.b(this).e(broadcastReceiver);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra(f7205k);
            Bundle bundleB = stringExtra != null ? f7201e.b(stringExtra) : new Bundle();
            Intent intent2 = getIntent();
            kotlin.jvm.internal.k.e(intent2, "intent");
            Intent intentP = com.facebook.internal.p0.p(intent2, bundleB, null);
            if (intentP != null) {
                intent = intentP;
            }
            setResult(i10, intent);
        } else {
            Intent intent3 = getIntent();
            kotlin.jvm.internal.k.e(intent3, "intent");
            setResult(i10, com.facebook.internal.p0.p(intent3, null, null));
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        String str = CustomTabActivity.f7197e;
        if (kotlin.jvm.internal.k.a(str, getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (bundle != null || (stringExtra = getIntent().getStringExtra(f7202h)) == null) {
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra(f7203i);
        boolean zA = (b.f7211a[LoginTargetApp.f8458a.a(getIntent().getStringExtra(f7206l)).ordinal()] == 1 ? new com.facebook.internal.h0(stringExtra, bundleExtra) : new com.facebook.internal.d(stringExtra, bundleExtra)).a(this, getIntent().getStringExtra(f7204j));
        this.f7209a = false;
        if (!zA) {
            setResult(0, getIntent().putExtra(f7208n, true));
            finish();
        } else {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.facebook.CustomTabMainActivity$onCreate$redirectReceiver$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    kotlin.jvm.internal.k.f(context, "context");
                    kotlin.jvm.internal.k.f(intent, "intent");
                    Intent intent2 = new Intent(this.f7212a, (Class<?>) CustomTabMainActivity.class);
                    intent2.setAction(CustomTabMainActivity.f7207m);
                    String str2 = CustomTabMainActivity.f7205k;
                    intent2.putExtra(str2, intent.getStringExtra(str2));
                    intent2.addFlags(603979776);
                    this.f7212a.startActivity(intent2);
                }
            };
            this.f7210c = broadcastReceiver;
            q1.a.b(this).c(broadcastReceiver, new IntentFilter(str));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        kotlin.jvm.internal.k.f(intent, "intent");
        super.onNewIntent(intent);
        if (kotlin.jvm.internal.k.a(f7207m, intent.getAction())) {
            q1.a.b(this).d(new Intent(CustomTabActivity.f7198h));
            a(-1, intent);
        } else if (kotlin.jvm.internal.k.a(CustomTabActivity.f7197e, intent.getAction())) {
            a(-1, intent);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f7209a) {
            a(0, null);
        }
        this.f7209a = true;
    }
}
