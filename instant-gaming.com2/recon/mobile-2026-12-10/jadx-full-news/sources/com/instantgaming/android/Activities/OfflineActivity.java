package com.instantgaming.android.Activities;

import Model.Enum.MessageEventType;
import a.n;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import c.u;
import com.instantgaming.android.Activities.OfflineActivity;
import com.instantgaming.android.news.R;
import services.ConnectivityStatusReceiver;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class OfflineActivity extends BaseActivity implements b.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ConnectivityStatusReceiver f12902i;

    public static /* synthetic */ void V(OfflineActivity offlineActivity, View view) {
        offlineActivity.getClass();
        if (n.a(offlineActivity)) {
            offlineActivity.finish();
            offlineActivity.overridePendingTransition(R.anim.slide_out_bottom, R.anim.slide_in_bottom);
            ca.c.c().o(new u(MessageEventType.offlineViewDissmissed));
        }
    }

    private void W() {
        getWindow().requestFeature(1);
        getWindow().addFlags(1024);
    }

    private void X() {
        ConnectivityStatusReceiver connectivityStatusReceiver = this.f12902i;
        if (connectivityStatusReceiver != null) {
            try {
                unregisterReceiver(connectivityStatusReceiver);
            } catch (Exception unused) {
            }
        }
    }

    @Override // b.a
    public void b(boolean z10) {
        if (z10) {
            finish();
            overridePendingTransition(R.anim.slide_out_bottom, R.anim.slide_in_bottom);
            ca.c.c().o(new u(MessageEventType.offlineViewDissmissed));
        }
    }

    @Override // com.instantgaming.android.Activities.BaseActivity, androidx.fragment.app.p, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        W();
        setContentView(R.layout.activity_offline);
        this.f12902i = new ConnectivityStatusReceiver(this);
        ((Button) findViewById(R.id.retry_button_offline)).setOnClickListener(new View.OnClickListener() { // from class: w7.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OfflineActivity.V(this.f17991a, view);
            }
        });
    }

    @Override // com.instantgaming.android.Activities.BaseActivity, androidx.fragment.app.p, android.app.Activity
    protected void onPause() {
        super.onPause();
        X();
    }

    @Override // com.instantgaming.android.Activities.BaseActivity, androidx.fragment.app.p, android.app.Activity
    protected void onResume() {
        super.onResume();
        registerReceiver(this.f12902i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // com.instantgaming.android.Activities.BaseActivity, androidx.appcompat.app.c, androidx.fragment.app.p, android.app.Activity
    protected void onStop() {
        X();
        super.onStop();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
