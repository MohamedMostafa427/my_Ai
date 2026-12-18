package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class CustomTabActivity extends Activity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7209c = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f7210e = CustomTabActivity.class.getSimpleName() + ".action_customTabRedirect";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7211h = CustomTabActivity.class.getSimpleName() + ".action_destroy";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BroadcastReceiver f7212a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
            Intent intent2 = new Intent(f7210e);
            intent2.putExtra(CustomTabMainActivity.f7218k, getIntent().getDataString());
            q1.a.b(this).d(intent2);
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.facebook.CustomTabActivity$onActivityResult$closeReceiver$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent3) {
                    kotlin.jvm.internal.j.f(context, "context");
                    kotlin.jvm.internal.j.f(intent3, "intent");
                    this.f7213a.finish();
                }
            };
            q1.a.b(this).c(broadcastReceiver, new IntentFilter(f7211h));
            this.f7212a = broadcastReceiver;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent(this, (Class<?>) CustomTabMainActivity.class);
        intent.setAction(f7210e);
        intent.putExtra(CustomTabMainActivity.f7218k, getIntent().getDataString());
        intent.addFlags(603979776);
        startActivityForResult(intent, 2);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        BroadcastReceiver broadcastReceiver = this.f7212a;
        if (broadcastReceiver != null) {
            q1.a.b(this).e(broadcastReceiver);
        }
        super.onDestroy();
    }
}
