package androidx.work.impl.utils;

import android.net.NetworkRequest;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5779b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f5780c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5781a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return c0.f5780c;
        }

        private a() {
        }
    }

    static {
        String strI = androidx.work.t.i("NetworkRequestCompat");
        kotlin.jvm.internal.j.e(strI, "tagWithPrefix(...)");
        f5780c = strI;
    }

    public c0(Object obj) {
        this.f5781a = obj;
    }

    public final NetworkRequest b() {
        return (NetworkRequest) this.f5781a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && kotlin.jvm.internal.j.a(this.f5781a, ((c0) obj).f5781a);
    }

    public int hashCode() {
        Object obj = this.f5781a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f5781a + ')';
    }

    public /* synthetic */ c0(Object obj, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? null : obj);
    }
}
