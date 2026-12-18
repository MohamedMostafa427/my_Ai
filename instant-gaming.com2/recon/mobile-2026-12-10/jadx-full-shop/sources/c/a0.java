package c;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.w f6216a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements okhttp3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f6217a;

        a(b bVar) {
            this.f6217a = bVar;
        }

        @Override // okhttp3.f
        public void onFailure(okhttp3.e eVar, IOException iOException) {
            this.f6217a.b(iOException);
        }

        @Override // okhttp3.f
        public void onResponse(okhttp3.e eVar, okhttp3.z zVar) {
            if (zVar.y()) {
                this.f6217a.a(zVar.a() != null ? zVar.a().k() : "");
                return;
            }
            this.f6217a.b(new Exception("HTTP error code: " + zVar.f()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        void a(String str);

        void b(Exception exc);
    }

    public a0() {
        okhttp3.w.a aVar = new okhttp3.w.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f6216a = aVar.I(60L, timeUnit).b(60L, timeUnit).a();
    }

    public void a(String str, Map map, Map map2, b bVar) {
        okhttp3.s.a aVarJ = okhttp3.s.l(str).j();
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                aVarJ.b((String) entry.getKey(), (String) entry.getValue());
            }
        }
        okhttp3.x.a aVarG = new okhttp3.x.a().j(aVarJ.c().toString()).g(okhttp3.y.e(null, new byte[0]));
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry2 : map.entrySet()) {
                aVarG.d((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        FirebasePerfOkHttpClient.enqueue(this.f6216a.w(aVarG.b()), new a(bVar));
    }
}
