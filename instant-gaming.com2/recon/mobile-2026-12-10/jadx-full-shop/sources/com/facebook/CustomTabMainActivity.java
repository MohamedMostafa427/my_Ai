package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.internal.q0;
import com.facebook.internal.y0;
import com.facebook.login.LoginTargetApp;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class CustomTabMainActivity extends Activity {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7214e = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7215h = CustomTabMainActivity.class.getSimpleName() + ".extra_action";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7216i = CustomTabMainActivity.class.getSimpleName() + ".extra_params";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f7217j = CustomTabMainActivity.class.getSimpleName() + ".extra_chromePackage";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f7218k = CustomTabMainActivity.class.getSimpleName() + ".extra_url";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f7219l = CustomTabMainActivity.class.getSimpleName() + ".extra_targetApp";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f7220m = CustomTabMainActivity.class.getSimpleName() + ".action_refresh";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f7221n = CustomTabMainActivity.class.getSimpleName() + ".no_activity_exception";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7222a = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BroadcastReceiver f7223c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle b(String str) {
            Uri uri = Uri.parse(str);
            Bundle bundleQ0 = y0.q0(uri.getQuery());
            bundleQ0.putAll(y0.q0(uri.getFragment()));
            return bundleQ0;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7224a;

        static {
            int[] iArr = new int[LoginTargetApp.values().length];
            try {
                iArr[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f7224a = iArr;
        }
    }

    private final void a(int i10, Intent intent) {
        BroadcastReceiver broadcastReceiver = this.f7223c;
        if (broadcastReceiver != null) {
            q1.a.b(this).e(broadcastReceiver);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra(f7218k);
            Bundle bundleB = stringExtra != null ? f7214e.b(stringExtra) : new Bundle();
            Intent intent2 = getIntent();
            kotlin.jvm.internal.j.e(intent2, "intent");
            Intent intentP = q0.p(intent2, bundleB, null);
            if (intentP != null) {
                intent = intentP;
            }
            setResult(i10, intent);
        } else {
            Intent intent3 = getIntent();
            kotlin.jvm.internal.j.e(intent3, "intent");
            setResult(i10, q0.p(intent3, null, null));
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        String str = CustomTabActivity.f7210e;
        if (kotlin.jvm.internal.j.a(str, getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (bundle != null || (stringExtra = getIntent().getStringExtra(f7215h)) == null) {
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra(f7216i);
        boolean zA = (b.f7224a[LoginTargetApp.f8472a.a(getIntent().getStringExtra(f7219l)).ordinal()] == 1 ? new com.facebook.internal.h0(stringExtra, bundleExtra) : new com.facebook.internal.d(stringExtra, bundleExtra)).a(this, getIntent().getStringExtra(f7217j));
        this.f7222a = false;
        if (!zA) {
            setResult(0, getIntent().putExtra(f7221n, true));
            finish();
        } else {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.facebook.CustomTabMainActivity$onCreate$redirectReceiver$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    kotlin.jvm.internal.j.f(context, "context");
                    kotlin.jvm.internal.j.f(intent, "intent");
                    Intent intent2 = new Intent(this.f7225a, (Class<?>) CustomTabMainActivity.class);
                    intent2.setAction(CustomTabMainActivity.f7220m);
                    String str2 = CustomTabMainActivity.f7218k;
                    intent2.putExtra(str2, intent.getStringExtra(str2));
                    intent2.addFlags(603979776);
                    this.f7225a.startActivity(intent2);
                }
            };
            this.f7223c = broadcastReceiver;
            q1.a.b(this).c(broadcastReceiver, new IntentFilter(str));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        kotlin.jvm.internal.j.f(intent, "intent");
        super.onNewIntent(intent);
        if (kotlin.jvm.internal.j.a(f7220m, intent.getAction())) {
            q1.a.b(this).d(new Intent(CustomTabActivity.f7211h));
            a(-1, intent);
        } else if (kotlin.jvm.internal.j.a(CustomTabActivity.f7210e, intent.getAction())) {
            a(-1, intent);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f7222a) {
            a(0, null);
        }
        this.f7222a = true;
    }
}
