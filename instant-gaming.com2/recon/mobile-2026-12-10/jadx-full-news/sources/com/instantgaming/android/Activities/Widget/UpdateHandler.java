package com.instantgaming.android.Activities.Widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.k;
import kotlin.text.f;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
                    if (!k.a("android.intent.action.PACKAGE_REPLACED", intent.getAction())) {
                        return;
                    }
                    Uri data = intent.getData();
                    k.c(data);
                    if (!k.a(data.getSchemeSpecificPart(), context.getPackageName())) {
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
