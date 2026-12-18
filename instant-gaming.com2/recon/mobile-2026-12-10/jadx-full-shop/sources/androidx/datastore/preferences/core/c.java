package androidx.datastore.preferences.core;

import java.util.Map;
import kotlin.collections.w;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3062a;

        public a(String name) {
            j.f(name, "name");
            this.f3062a = name;
        }

        public final String a() {
            return this.f3062a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return j.a(this.f3062a, ((a) obj).f3062a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3062a.hashCode();
        }

        public String toString() {
            return this.f3062a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
