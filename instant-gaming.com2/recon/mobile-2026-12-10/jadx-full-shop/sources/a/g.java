package a;

import android.content.Context;
import android.webkit.CookieManager;
import com.instantgaming.android.R;
import java.util.List;
import java.util.Map;
import okhttp3.r;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static void a() {
        CookieManager.getInstance().removeAllCookies(null);
        CookieManager.getInstance().flush();
    }

    public static String b(Context context) {
        return CookieManager.getInstance().getCookie(context.getString(R.string.base_url_website));
    }

    public static String c(Context context) {
        String strB = b(context);
        if (strB == null) {
            return null;
        }
        for (String str : strB.split(";")) {
            String strTrim = str.trim();
            if (strTrim.startsWith("PHPSESSID=") && strTrim.length() > 10) {
                return strTrim.substring(10);
            }
        }
        return null;
    }

    public static void d() {
        CookieManager.getInstance().flush();
    }

    public static void e(r rVar, Context context) {
        for (Map.Entry entry : rVar.h().entrySet()) {
            if (entry.getKey() != null && ((String) entry.getKey()).equalsIgnoreCase("set-cookie")) {
                for (int i10 = 0; i10 < ((List) entry.getValue()).size(); i10++) {
                    CookieManager.getInstance().setCookie(context.getString(R.string.base_url_website), (String) ((List) entry.getValue()).get(i10));
                }
            }
        }
    }
}
