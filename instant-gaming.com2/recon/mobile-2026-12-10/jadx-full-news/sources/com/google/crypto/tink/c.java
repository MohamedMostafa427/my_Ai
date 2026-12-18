package com.google.crypto.tink;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f11498b = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f11499a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w6.d f11500a;

        a(w6.d dVar) {
            this.f11500a = dVar;
        }

        @Override // com.google.crypto.tink.c.b
        public p6.g a(Class cls) throws GeneralSecurityException {
            try {
                return new com.google.crypto.tink.b(this.f11500a, cls);
            } catch (IllegalArgumentException e10) {
                throw new GeneralSecurityException("Primitive type not supported", e10);
            }
        }

        @Override // com.google.crypto.tink.c.b
        public p6.g b() {
            w6.d dVar = this.f11500a;
            return new com.google.crypto.tink.b(dVar, dVar.b());
        }

        @Override // com.google.crypto.tink.c.b
        public Class c() {
            return this.f11500a.getClass();
        }

        @Override // com.google.crypto.tink.c.b
        public Set d() {
            return this.f11500a.i();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface b {
        p6.g a(Class cls);

        p6.g b();

        Class c();

        Set d();
    }

    c(c cVar) {
        this.f11499a = new ConcurrentHashMap(cVar.f11499a);
    }

    private static Object a(Object obj) {
        obj.getClass();
        return obj;
    }

    private static b b(w6.d dVar) {
        return new a(dVar);
    }

    private synchronized b d(String str) {
        if (!this.f11499a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (b) this.f11499a.get(str);
    }

    private p6.g e(String str, Class cls) throws GeneralSecurityException {
        b bVarD = d(str);
        if (cls == null) {
            return bVarD.b();
        }
        if (bVarD.d().contains(cls)) {
            return bVarD.a(cls);
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + bVarD.c() + ", supported primitives: " + i(bVarD.d()));
    }

    private synchronized void h(b bVar, boolean z10) {
        try {
            String strC = bVar.b().c();
            b bVar2 = (b) this.f11499a.get(strC);
            if (bVar2 != null && !bVar2.c().equals(bVar.c())) {
                f11498b.warning("Attempted overwrite of a registered key manager for key type " + strC);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strC, bVar2.c().getName(), bVar.c().getName()));
            }
            if (z10) {
                this.f11499a.put(strC, bVar);
            } else {
                this.f11499a.putIfAbsent(strC, bVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static String i(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            if (!z10) {
                sb.append(", ");
            }
            sb.append(cls.getCanonicalName());
            z10 = false;
        }
        return sb.toString();
    }

    p6.g c(String str, Class cls) {
        return e(str, (Class) a(cls));
    }

    p6.g f(String str) {
        return d(str).b();
    }

    synchronized void g(w6.d dVar) {
        if (!dVar.a().a()) {
            throw new GeneralSecurityException("failed to register key manager " + dVar.getClass() + " as it is not FIPS compatible.");
        }
        h(b(dVar), false);
    }

    boolean j(String str) {
        return this.f11499a.containsKey(str);
    }

    c() {
        this.f11499a = new ConcurrentHashMap();
    }
}
