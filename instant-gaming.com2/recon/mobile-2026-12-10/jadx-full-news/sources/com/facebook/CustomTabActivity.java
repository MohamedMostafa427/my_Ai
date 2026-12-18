package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class CustomTabActivity extends Activity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7196c = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f7197e = CustomTabActivity.class.getSimpleName() + ".action_customTabRedirect";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7198h = CustomTabActivity.class.getSimpleName() + ".action_destroy";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BroadcastReceiver f7199a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == 0) {
            Intent intent2 = new Intent(f7197e);
            intent2.putExtra(CustomTabMainActivity.f7205k, getIntent().getDataString());
            q1.a.b(this).d(intent2);
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.facebook.CustomTabActivity$onActivityResult$closeReceiver$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent3) {
                    kotlin.jvm.internal.k.f(context, "context");
                    kotlin.jvm.internal.k.f(intent3, "intent");
                    this.f7200a.finish();
                }
            };
            q1.a.b(this).c(broadcastReceiver, new IntentFilter(f7198h));
            this.f7199a = broadcastReceiver;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent(this, (Class<?>) CustomTabMainActivity.class);
        intent.setAction(f7197e);
        intent.putExtra(CustomTabMainActivity.f7205k, getIntent().getDataString());
        intent.addFlags(603979776);
        startActivityForResult(intent, 2);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        BroadcastReceiver broadcastReceiver = this.f7199a;
        if (broadcastReceiver != null) {
            q1.a.b(this).e(broadcastReceiver);
        }
        super.onDestroy();
    }
}
