package h2;

import android.os.Build;
import android.webkit.WebSettings;
import i2.h;
import i2.i;
import i2.j;
import i2.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        if (!j.f13689i0.d()) {
            throw j.a();
        }
        a(webSettings).a(i10);
    }
}
