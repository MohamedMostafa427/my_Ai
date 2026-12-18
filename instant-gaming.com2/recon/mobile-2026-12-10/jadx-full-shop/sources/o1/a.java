package o1;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0209a f15934b = new C0209a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f15935a = new LinkedHashMap();

    /* JADX INFO: renamed from: o1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0209a {
        public /* synthetic */ C0209a(f fVar) {
            this();
        }

        private C0209a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f15936c = new b();

        private b() {
        }

        @Override // o1.a
        public Object a(c key) {
            j.f(key, "key");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface c {
    }

    public abstract Object a(c cVar);

    public final Map b() {
        return this.f15935a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && j.a(this.f15935a, ((a) obj).f15935a);
    }

    public int hashCode() {
        return this.f15935a.hashCode();
    }

    public String toString() {
        return "CreationExtras(extras=" + this.f15935a + ')';
    }
}
