package h2;

import android.os.Build;
import android.webkit.WebSettings;
import i2.h;
import i2.i;
import i2.j;
import i2.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static h a(WebSettings webSettings) {
        try {
            return k.c().a(webSettings);
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT == 30 && "android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                return new i();
            }
            throw e10;
        }
    }

    public static void b(WebSettings webSettings, int i10) {
        if (!j.f13672i0.d()) {
            throw j.a();
        }
        a(webSettings).a(i10);
    }
}
