package com.instantgaming.android.Activities.Widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.j;
import kotlin.text.f;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class BootHandler extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        j.f(intent, "intent");
        try {
            if (intent.getAction() == null || context == null || !f.A(intent.getAction(), "android.intent.action.BOOT_COMPLETED", true)) {
                return;
            }
            WidgetNotification.scheduleWidgetUpdate(context);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
