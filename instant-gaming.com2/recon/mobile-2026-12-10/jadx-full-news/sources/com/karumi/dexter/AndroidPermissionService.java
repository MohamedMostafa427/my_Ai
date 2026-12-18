package com.karumi.dexter;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.b;
import d0.d;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
class AndroidPermissionService {
    AndroidPermissionService() {
    }

    int checkSelfPermission(Context context, String str) {
        return d.b(context, str);
    }

    boolean isPermissionPermanentlyDenied(Activity activity, String str) {
        return !shouldShowRequestPermissionRationale(activity, str);
    }

    void requestPermissions(Activity activity, String[] strArr, int i10) {
        if (activity == null) {
            return;
        }
        b.w(activity, strArr, i10);
    }

    boolean shouldShowRequestPermissionRationale(Activity activity, String str) {
        if (activity == null) {
            return false;
        }
        return b.z(activity, str);
    }
}
