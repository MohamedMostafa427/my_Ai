package z6;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f18807b = a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f18808a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HashMap f18809a = new HashMap();

        public a a() {
            if (this.f18809a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            a aVar = new a(Collections.unmodifiableMap(this.f18809a));
            this.f18809a = null;
            return aVar;
        }
    }

    public static b a() {
        return new b();
    }

    public Map b() {
        return this.f18808a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f18808a.equals(((a) obj).f18808a);
        }
        return false;
    }

    public int hashCode() {
        return this.f18808a.hashCode();
    }

    public String toString() {
        return this.f18808a.toString();
    }

    private a(Map map) {
        this.f18808a = map;
    }
}
