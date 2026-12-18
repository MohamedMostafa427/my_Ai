package com.instantgaming.android.Activities;

import Model.Enum.MessageEventType;
import a.n;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import c.y;
import com.instantgaming.android.Activities.OfflineActivity;
import com.instantgaming.android.R;
import services.ConnectivityStatusReceiver;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class OfflineActivity extends BaseActivity implements b.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ConnectivityStatusReceiver f12918i;

    public static /* synthetic */ void V(OfflineActivity offlineActivity, View view) {
        offlineActivity.getClass();
        if (n.a(offlineActivity)) {
            offlineActivity.finish();
            offlineActivity.overridePendingTransition(R.anim.slide_out_bottom, R.anim.slide_in_bottom);
            ca.c.c().o(new y(MessageEventType.offlineViewDissmissed));
        }
    }

    private void W() {
        getWindow().requestFeature(1);
        getWindow().addFlags(1024);
    }

    private void X() {
        ConnectivityStatusReceiver connectivityStatusReceiver = this.f12918i;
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
            ca.c.c().o(new y(MessageEventType.offlineViewDissmissed));
        }
    }

    @Override // com.instantgaming.android.Activities.BaseActivity, androidx.fragment.app.p, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        W();
        setContentView(R.layout.activity_offline);
        this.f12918i = new ConnectivityStatusReceiver(this);
        ((Button) findViewById(R.id.retry_button_offline)).setOnClickListener(new View.OnClickListener() { // from class: w7.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OfflineActivity.V(this.f18007a, view);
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
        registerReceiver(this.f12918i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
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
