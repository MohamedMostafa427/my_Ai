package c;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.w f6286a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements okhttp3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f6287a;

        a(b bVar) {
            this.f6287a = bVar;
        }

        @Override // okhttp3.f
        public void onFailure(okhttp3.e eVar, IOException iOException) {
            this.f6287a.b(iOException);
        }

        @Override // okhttp3.f
        public void onResponse(okhttp3.e eVar, okhttp3.z zVar) {
            if (zVar.y()) {
                this.f6287a.a(zVar.a() != null ? zVar.a().k() : "");
                return;
            }
            this.f6287a.b(new Exception("HTTP error code: " + zVar.f()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        void a(String str);

        void b(Exception exc);
    }

    public v() {
        okhttp3.w.a aVar = new okhttp3.w.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f6286a = aVar.G(60L, timeUnit).b(60L, timeUnit).a();
    }

    public void a(String str, Map map, Map map2, b bVar) {
        okhttp3.s.a aVarJ = okhttp3.s.l(str).j();
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                aVarJ.a((String) entry.getKey(), (String) entry.getValue());
            }
        }
        okhttp3.x.a aVarF = new okhttp3.x.a().h(aVarJ.b().toString()).f(okhttp3.y.d(null, new byte[0]));
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry2 : map.entrySet()) {
                aVarF.c((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        this.f6286a.w(aVarF.b()).b(new a(bVar));
    }
}
