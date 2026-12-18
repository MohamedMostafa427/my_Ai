package com.google.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f12746b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile n f12747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final n f12748d = new n(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f12749a = Collections.EMPTY_MAP;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f12750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12751b;

        a(Object obj, int i10) {
            this.f12750a = obj;
            this.f12751b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f12750a == aVar.f12750a && this.f12751b == aVar.f12751b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f12750a) * 65535) + this.f12751b;
        }
    }

    n(boolean z10) {
    }

    public static n b() {
        n nVarA;
        if (!f12746b) {
            return f12748d;
        }
        n nVar = f12747c;
        if (nVar != null) {
            return nVar;
        }
        synchronized (n.class) {
            try {
                nVarA = f12747c;
                if (nVarA == null) {
                    nVarA = m.a();
                    f12747c = nVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVarA;
    }

    public GeneratedMessageLite.d a(k0 k0Var, int i10) {
        return (GeneratedMessageLite.d) this.f12749a.get(new a(k0Var, i10));
    }
}
