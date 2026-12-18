package c;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(Context context, String str, String str2) {
        if (str.isEmpty()) {
            return;
        }
        v vVar = new v();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("action", str2);
        vVar.a(str, map, map2, new C0095a());
    }

    /* JADX INFO: renamed from: c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0095a implements v.b {
        C0095a() {
        }

        @Override // c.v.b
        public void a(String str) {
        }

        @Override // c.v.b
        public void b(Exception exc) {
        }
    }
}
