package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f11807b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile n f11808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final n f11809d = new n(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f11810a = Collections.EMPTY_MAP;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f11811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11812b;

        a(Object obj, int i10) {
            this.f11811a = obj;
            this.f11812b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11811a == aVar.f11811a && this.f11812b == aVar.f11812b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f11811a) * 65535) + this.f11812b;
        }
    }

    n(boolean z10) {
    }

    public static n b() {
        n nVarA;
        n nVar = f11808c;
        if (nVar != null) {
            return nVar;
        }
        synchronized (n.class) {
            try {
                nVarA = f11808c;
                if (nVarA == null) {
                    nVarA = f11807b ? m.a() : f11809d;
                    f11808c = nVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVarA;
    }

    public GeneratedMessageLite.c a(h0 h0Var, int i10) {
        android.support.v4.media.a.a(this.f11810a.get(new a(h0Var, i10)));
        return null;
    }
}
