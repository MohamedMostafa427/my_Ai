package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile k f3247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final k f3248c = new k(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f3249a = Collections.EMPTY_MAP;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f3250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3251b;

        a(Object obj, int i10) {
            this.f3250a = obj;
            this.f3251b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3250a == aVar.f3250a && this.f3251b == aVar.f3251b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f3250a) * 65535) + this.f3251b;
        }
    }

    k(boolean z10) {
    }

    public static k b() {
        k kVarA;
        if (l0.f3253d) {
            return f3248c;
        }
        k kVar = f3247b;
        if (kVar != null) {
            return kVar;
        }
        synchronized (k.class) {
            try {
                kVarA = f3247b;
                if (kVarA == null) {
                    kVarA = j.a();
                    f3247b = kVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVarA;
    }

    public GeneratedMessageLite.c a(c0 c0Var, int i10) {
        android.support.v4.media.a.a(this.f3249a.get(new a(c0Var, i10)));
        return null;
    }
}
