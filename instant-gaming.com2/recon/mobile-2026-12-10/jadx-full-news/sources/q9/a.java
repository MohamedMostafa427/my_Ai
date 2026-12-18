package q9;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import okhttp3.r;
import w9.e;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0231a f17015c = new C0231a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f17016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f17017b;

    /* JADX INFO: renamed from: q9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0231a {
        public /* synthetic */ C0231a(f fVar) {
            this();
        }

        private C0231a() {
        }
    }

    public a(e source) {
        k.f(source, "source");
        this.f17016a = source;
        this.f17017b = 262144L;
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
        String strM = this.f17016a.M(this.f17017b);
        this.f17017b -= (long) strM.length();
        return strM;
    }
}
