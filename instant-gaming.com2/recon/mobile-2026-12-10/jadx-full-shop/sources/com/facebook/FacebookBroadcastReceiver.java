package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.internal.q0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class FacebookBroadcastReceiver extends BroadcastReceiver {
    protected void a(String appCallId, String action, Bundle extras) {
        kotlin.jvm.internal.j.f(appCallId, "appCallId");
        kotlin.jvm.internal.j.f(action, "action");
        kotlin.jvm.internal.j.f(extras, "extras");
    }

    protected void b(String appCallId, String action, Bundle extras) {
        kotlin.jvm.internal.j.f(appCallId, "appCallId");
        kotlin.jvm.internal.j.f(action, "action");
        kotlin.jvm.internal.j.f(extras, "extras");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(intent, "intent");
        String stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
        String stringExtra2 = intent.getStringExtra("com.facebook.platform.protocol.PROTOCOL_ACTION");
        Bundle extras = intent.getExtras();
        if (stringExtra == null || stringExtra2 == null || extras == null) {
            return;
        }
        if (q0.D(intent)) {
            a(stringExtra, stringExtra2, extras);
        } else {
            b(stringExtra, stringExtra2, extras);
        }
    }
}
