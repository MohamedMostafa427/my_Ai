package services;

import a.d;
import android.content.Context;
import android.content.pm.PackageInfo;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class Constants {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {
        public static String a(Context context) {
            PackageInfo packageInfoA = new d(context).a();
            return packageInfoA != null ? "Instant-Gaming-UAG-Android-{v}-API".replace("{v}", packageInfoA.versionName) : "";
        }
    }
}
