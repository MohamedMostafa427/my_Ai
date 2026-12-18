package z6;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f18823b = a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f18824a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HashMap f18825a = new HashMap();

        public a a() {
            if (this.f18825a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            a aVar = new a(Collections.unmodifiableMap(this.f18825a));
            this.f18825a = null;
            return aVar;
        }
    }

    public static b a() {
        return new b();
    }

    public Map b() {
        return this.f18824a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f18824a.equals(((a) obj).f18824a);
        }
        return false;
    }

    public int hashCode() {
        return this.f18824a.hashCode();
    }

    public String toString() {
        return this.f18824a.toString();
    }

    private a(Map map) {
        this.f18824a = map;
    }
}
