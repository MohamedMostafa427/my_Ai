package com.google.crypto.tink;

import b7.x;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import w6.s;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.proto.a.b f11528a;

    private f(com.google.crypto.tink.proto.a.b bVar) {
        this.f11528a = bVar;
    }

    private synchronized com.google.crypto.tink.proto.a.c c(KeyData keyData, OutputPrefixType outputPrefixType) {
        int iG;
        iG = g();
        if (outputPrefixType == OutputPrefixType.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        return (com.google.crypto.tink.proto.a.c) com.google.crypto.tink.proto.a.c.a0().q(keyData).r(iG).t(KeyStatusType.ENABLED).s(outputPrefixType).h();
    }

    private synchronized boolean e(int i10) {
        Iterator it = this.f11528a.t().iterator();
        while (it.hasNext()) {
            if (((com.google.crypto.tink.proto.a.c) it.next()).W() == i10) {
                return true;
            }
        }
        return false;
    }

    private synchronized com.google.crypto.tink.proto.a.c f(x xVar) {
        return c(h.k(xVar), xVar.V());
    }

    private synchronized int g() {
        int iC;
        iC = s.c();
        while (e(iC)) {
            iC = s.c();
        }
        return iC;
    }

    public static f i() {
        return new f(com.google.crypto.tink.proto.a.Z());
    }

    public static f j(e eVar) {
        return new f((com.google.crypto.tink.proto.a.b) eVar.h().P());
    }

    public synchronized f a(KeyTemplate keyTemplate) {
        b(keyTemplate.b(), false);
        return this;
    }

    public synchronized int b(x xVar, boolean z10) {
        com.google.crypto.tink.proto.a.c cVarF;
        try {
            cVarF = f(xVar);
            this.f11528a.q(cVarF);
            if (z10) {
                this.f11528a.u(cVarF.W());
            }
        } catch (Throwable th) {
            throw th;
        }
        return cVarF.W();
    }

    public synchronized e d() {
        return e.e((com.google.crypto.tink.proto.a) this.f11528a.h());
    }

    public synchronized f h(int i10) {
        for (int i11 = 0; i11 < this.f11528a.s(); i11++) {
            com.google.crypto.tink.proto.a.c cVarR = this.f11528a.r(i11);
            if (cVarR.W() == i10) {
                if (!cVarR.Y().equals(KeyStatusType.ENABLED)) {
                    throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + i10);
                }
                this.f11528a.u(i10);
            }
        }
        throw new GeneralSecurityException("key not found: " + i10);
        return this;
    }
}
