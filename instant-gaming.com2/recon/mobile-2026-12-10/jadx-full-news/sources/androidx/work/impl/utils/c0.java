package androidx.work.impl.utils;

import android.net.NetworkRequest;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5784b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f5785c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5786a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return c0.f5785c;
        }

        private a() {
        }
    }

    static {
        String strI = androidx.work.t.i("NetworkRequestCompat");
        kotlin.jvm.internal.k.e(strI, "tagWithPrefix(...)");
        f5785c = strI;
    }

    public c0(Object obj) {
        this.f5786a = obj;
    }

    public final NetworkRequest b() {
        return (NetworkRequest) this.f5786a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && kotlin.jvm.internal.k.a(this.f5786a, ((c0) obj).f5786a);
    }

    public int hashCode() {
        Object obj = this.f5786a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f5786a + ')';
    }

    public /* synthetic */ c0(Object obj, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? null : obj);
    }
}
