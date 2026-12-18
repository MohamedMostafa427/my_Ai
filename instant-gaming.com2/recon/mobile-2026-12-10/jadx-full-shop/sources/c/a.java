package c;

import android.content.Context;
import com.instantgaming.android.R;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static okhttp3.s a(String str) {
        okhttp3.s sVarL;
        if (str != null && !str.trim().isEmpty() && (sVarL = okhttp3.s.l(str)) != null && sVarL.i() && sVarL.n() == 443 && sVarL.u().isEmpty() && sVarL.m().isEmpty()) {
            try {
                URI uri = new URI(str);
                if (uri.getPort() == -1 && uri.getRawUserInfo() == null && uri.getRawFragment() == null) {
                    return sVarL;
                }
            } catch (URISyntaxException unused) {
            }
        }
        return null;
    }

    public static boolean b(String str) {
        return a(str) != null;
    }

    public static void c(Context context, String str, String str2) {
        okhttp3.s sVarA = a(str);
        if (sVarA == null) {
            return;
        }
        a0 a0Var = new a0();
        HashMap map = new HashMap();
        okhttp3.s sVarL = okhttp3.s.l(context.getString(R.string.host_service_api));
        if (sVarL != null && sVarL.h().equals(sVarA.h())) {
            sVarL.n();
            sVarA.n();
        }
        HashMap map2 = new HashMap();
        map2.put("action", str2);
        a0Var.a(sVarA.toString(), map, map2, new C0095a());
    }

    /* JADX INFO: renamed from: c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class C0095a implements a0.b {
        C0095a() {
        }

        @Override // c.a0.b
        public void a(String str) {
        }

        @Override // c.a0.b
        public void b(Exception exc) {
        }
    }
}
