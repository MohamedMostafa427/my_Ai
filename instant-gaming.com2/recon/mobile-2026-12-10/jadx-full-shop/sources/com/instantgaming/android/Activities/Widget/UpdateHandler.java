package com.instantgaming.android.Activities.Widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.j;
import kotlin.text.f;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class UpdateHandler extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            try {
                if (intent.getAction() == null || context == null) {
                    return;
                }
                if (!f.A(intent.getAction(), "android.intent.action.MY_PACKAGE_REPLACED", true)) {
                    if (!j.a("android.intent.action.PACKAGE_REPLACED", intent.getAction())) {
                        return;
                    }
                    Uri data = intent.getData();
                    j.c(data);
                    if (!j.a(data.getSchemeSpecificPart(), context.getPackageName())) {
                        return;
                    }
                }
                WidgetNotification.scheduleWidgetUpdate(context);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }
}
