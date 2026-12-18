package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f11793b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile n f11794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final n f11795d = new n(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f11796a = Collections.EMPTY_MAP;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f11797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11798b;

        a(Object obj, int i10) {
            this.f11797a = obj;
            this.f11798b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11797a == aVar.f11797a && this.f11798b == aVar.f11798b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f11797a) * 65535) + this.f11798b;
        }
    }

    n(boolean z10) {
    }

    public static n b() {
        n nVarA;
        n nVar = f11794c;
        if (nVar != null) {
            return nVar;
        }
        synchronized (n.class) {
            try {
                nVarA = f11794c;
                if (nVarA == null) {
                    nVarA = f11793b ? m.a() : f11795d;
                    f11794c = nVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVarA;
    }

    public GeneratedMessageLite.c a(h0 h0Var, int i10) {
        android.support.v4.media.a.a(this.f11796a.get(new a(h0Var, i10)));
        return null;
    }
}
