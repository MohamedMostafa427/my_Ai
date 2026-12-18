package androidx.datastore.preferences.core;

import java.util.Map;
import kotlin.collections.w;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3067a;

        public a(String name) {
            k.f(name, "name");
            this.f3067a = name;
        }

        public final String a() {
            return this.f3067a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return k.a(this.f3067a, ((a) obj).f3067a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3067a.hashCode();
        }

        public String toString() {
            return this.f3067a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
    }

    public abstract Map a();

    public abstract boolean b(a aVar);

    public abstract Object c(a aVar);

    public final MutablePreferences d() {
        return new MutablePreferences(w.t(a()), false);
    }

    public final c e() {
        return new MutablePreferences(w.t(a()), true);
    }
}
