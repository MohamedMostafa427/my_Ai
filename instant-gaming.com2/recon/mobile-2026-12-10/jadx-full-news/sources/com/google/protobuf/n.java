package com.google.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f12732b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile n f12733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final n f12734d = new n(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f12735a = Collections.EMPTY_MAP;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f12736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12737b;

        a(Object obj, int i10) {
            this.f12736a = obj;
            this.f12737b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f12736a == aVar.f12736a && this.f12737b == aVar.f12737b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f12736a) * 65535) + this.f12737b;
        }
    }

    n(boolean z10) {
    }

    public static n b() {
        n nVarA;
        if (!f12732b) {
            return f12734d;
        }
        n nVar = f12733c;
        if (nVar != null) {
            return nVar;
        }
        synchronized (n.class) {
            try {
                nVarA = f12733c;
                if (nVarA == null) {
                    nVarA = m.a();
                    f12733c = nVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVarA;
    }

    public GeneratedMessageLite.d a(k0 k0Var, int i10) {
        return (GeneratedMessageLite.d) this.f12735a.get(new a(k0Var, i10));
    }
}
