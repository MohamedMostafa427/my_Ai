package i2;

import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebkitToCompatConverterBoundaryInterface f13711a;

    public n(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f13711a = webkitToCompatConverterBoundaryInterface;
    }

    public h a(WebSettings webSettings) {
        return new h((WebSettingsBoundaryInterface) ba.a.a(WebSettingsBoundaryInterface.class, this.f13711a.convertSettings(webSettings)));
    }
}
