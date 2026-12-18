package services;

import a.d;
import android.content.Context;
import android.content.pm.PackageInfo;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class Constants {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {
        public static String a(Context context) {
            PackageInfo packageInfoA = new d(context).a();
            return packageInfoA != null ? "Instant-Gaming-UAG-News-Android-{v}-API".replace("{v}", packageInfoA.versionName) : "";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static String f17356a = "STARTFOREGROUND_ACTION";
    }
}
