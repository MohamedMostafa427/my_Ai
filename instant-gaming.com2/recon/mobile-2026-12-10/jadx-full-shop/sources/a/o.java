package a;

import android.content.Context;
import com.instantgaming.android.R;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77a;

    public o(Context context) {
        this.f77a = context;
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
        return new ArrayList().contains(str) && !c(str, str2);
    }

    private boolean c(String str, String str2) {
        String str3 = (String) new HashMap().get(str);
        if (str3 == null) {
            return false;
        }
        return str2.contains(str3);
    }

    private boolean i(String str) {
        String strA = a(str);
        return strA != null && str.startsWith("https") && d(strA, str) && (str.contains("?order=download") || str.contains("?export_data=1") || str.contains("?i=true") || str.contains(".pdf"));
    }

    public boolean d(String str, String str2) {
        if (y9.a.a(str2)) {
            return false;
        }
        try {
            URI uri = new URI(str2);
            if (!"https".equalsIgnoreCase(uri.getScheme())) {
                return false;
            }
            String host = uri.getHost();
            if (!y9.a.a(str) && str.equals(host)) {
                return host.equals(this.f77a.getString(R.string.host_website)) || b(host, str2);
            }
        } catch (URISyntaxException unused) {
        }
        return false;
    }

    public boolean e(String str) {
        return d(a(str), str);
    }

    public boolean f(String str) {
        return str.contains("appleid.apple.com") && str.contains("authorize");
    }

    public boolean g(String str) {
        return str.contains("data:image") && str.contains("base64");
    }

    public boolean h(String str) {
        String strA = a(str);
        if (strA == null) {
            return false;
        }
        if ((strA.equals("discord.com") && str.contains("discord.com/api/oauth2/") && str.contains("authorize")) || str.contains("discord.com/login")) {
            return true;
        }
        return str.contains("discord.com/oauth2/") && str.contains("authorize");
    }

    public boolean j(String str) {
        String strA = a(str);
        if (strA == null) {
            return false;
        }
        return strA.equals("oauth.facebook.com");
    }

    public boolean k(String str) {
        return i(str);
    }

    public boolean l(String str) {
        return j(str) || h(str);
    }

    public boolean m(String str) {
        String strA = a(str);
        if (strA == null) {
            return false;
        }
        return strA.equals("x.com");
    }
}
