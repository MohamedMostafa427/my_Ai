package i2;

import android.content.pm.PackageInfo;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static PackageInfo a() {
        return WebView.getCurrentWebViewPackage();
    }
}
