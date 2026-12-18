package o1;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0208a f15918b = new C0208a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f15919a = new LinkedHashMap();

    /* JADX INFO: renamed from: o1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0208a {
        public /* synthetic */ C0208a(f fVar) {
            this();
        }

        private C0208a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f15920c = new b();

        private b() {
        }

        @Override // o1.a
        public Object a(c key) {
            k.f(key, "key");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface c {
    }

    public abstract Object a(c cVar);

    public final Map b() {
        return this.f15919a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && k.a(this.f15919a, ((a) obj).f15919a);
    }

    public int hashCode() {
        return this.f15919a.hashCode();
    }

    public String toString() {
        return "CreationExtras(extras=" + this.f15919a + ')';
    }
}
