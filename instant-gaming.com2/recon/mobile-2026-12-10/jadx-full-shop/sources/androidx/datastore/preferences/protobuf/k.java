package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile k f3242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final k f3243c = new k(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f3244a = Collections.EMPTY_MAP;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f3245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3246b;

        a(Object obj, int i10) {
            this.f3245a = obj;
            this.f3246b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3245a == aVar.f3245a && this.f3246b == aVar.f3246b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f3245a) * 65535) + this.f3246b;
        }
    }

    k(boolean z10) {
    }

    public static k b() {
        k kVarA;
        if (l0.f3248d) {
            return f3243c;
        }
        k kVar = f3242b;
        if (kVar != null) {
            return kVar;
        }
        synchronized (k.class) {
            try {
                kVarA = f3242b;
                if (kVarA == null) {
                    kVarA = j.a();
                    f3242b = kVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVarA;
    }

    public GeneratedMessageLite.c a(c0 c0Var, int i10) {
        android.support.v4.media.a.a(this.f3244a.get(new a(c0Var, i10)));
        return null;
    }
}
