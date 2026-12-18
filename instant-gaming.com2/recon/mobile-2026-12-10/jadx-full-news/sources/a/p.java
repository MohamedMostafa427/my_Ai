package a;

import android.content.Context;
import com.instantgaming.android.news.R;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f81a;

    public p(Context context) {
        this.f81a = context;
    }

    private String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new URI(str).getHost();
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    private boolean b(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("news.instant-gaming.com");
        arrayList.add("auth.instant-gaming.com");
        arrayList.add("auth.staging.instant-gaming.com");
        return arrayList.contains(str) && !c(str, str2);
    }

    private boolean c(String str, String str2) {
        HashMap map = new HashMap();
        map.put("auth.instant-gaming.com", "/lost-password/");
        String str3 = (String) map.get(str);
        if (str3 == null) {
            return false;
        }
        return str2.contains(str3);
    }

    private boolean h(String str) {
        String strA = a(str);
        return strA != null && str.startsWith("https") && d(strA, str) && (str.contains("?order=download") || str.contains("?export_data=1") || str.contains("?i=true") || str.contains(".pdf"));
    }

    public boolean d(String str, String str2) {
        if (y9.a.a(str2)) {
            return false;
        }
        try {
            if (!"https".equalsIgnoreCase(new URI(str2).getScheme())) {
                return false;
            }
            String string = this.f81a.getString(R.string.host_website);
            if ((!y9.a.a(str) && str.equals(string)) || b(str, str2)) {
                return true;
            }
        } catch (URISyntaxException unused) {
        }
        return false;
    }

    public boolean e(String str) {
        return str.contains("appleid.apple.com") && str.contains("authorize");
    }

    public boolean f(String str) {
        return str.contains("data:image") && str.contains("base64");
    }

    public boolean g(String str) {
        String strA = a(str);
        if (strA == null) {
            return false;
        }
        if ((strA.equals("discord.com") && str.contains("discord.com/api/oauth2/") && str.contains("authorize")) || str.contains("discord.com/login")) {
            return true;
        }
        return str.contains("discord.com/oauth2/") && str.contains("authorize");
    }

    public boolean i(String str) {
        String strA = a(str);
        if (strA == null) {
            return false;
        }
        return strA.equals("oauth.facebook.com");
    }

    public boolean j(String str) {
        return h(str);
    }

    public boolean k(String str) {
        return i(str) || g(str);
    }

    public boolean l(String str) {
        String strA = a(str);
        if (strA == null) {
            return false;
        }
        return strA.equals("x.com");
    }
}
