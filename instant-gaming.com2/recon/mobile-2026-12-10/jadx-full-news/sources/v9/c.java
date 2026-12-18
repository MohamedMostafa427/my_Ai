package v9;

import java.util.List;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import s9.j;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17760a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        public final c a(X509TrustManager trustManager) {
            k.f(trustManager, "trustManager");
            return j.f17352a.g().c(trustManager);
        }

        private a() {
        }
    }

    public abstract List a(List list, String str);
}
