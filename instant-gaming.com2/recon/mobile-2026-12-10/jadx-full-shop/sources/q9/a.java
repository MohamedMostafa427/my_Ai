package q9;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import okhttp3.r;
import w9.e;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0232a f17031c = new C0232a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f17032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f17033b;

    /* JADX INFO: renamed from: q9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0232a {
        public /* synthetic */ C0232a(f fVar) {
            this();
        }

        private C0232a() {
        }
    }

    public a(e source) {
        j.f(source, "source");
        this.f17032a = source;
        this.f17033b = 262144L;
    }

    public final r a() {
        r.a aVar = new r.a();
        while (true) {
            String strB = b();
            if (strB.length() == 0) {
                return aVar.e();
            }
            aVar.b(strB);
        }
    }

    public final String b() {
        String strM = this.f17032a.M(this.f17033b);
        this.f17033b -= (long) strM.length();
        return strM;
    }
}
