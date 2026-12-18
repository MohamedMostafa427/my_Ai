package com.google.crypto.tink;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f11512b = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f11513a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w6.d f11514a;

        a(w6.d dVar) {
            this.f11514a = dVar;
        }

        @Override // com.google.crypto.tink.c.b
        public p6.g a(Class cls) throws GeneralSecurityException {
            try {
                return new com.google.crypto.tink.b(this.f11514a, cls);
            } catch (IllegalArgumentException e10) {
                throw new GeneralSecurityException("Primitive type not supported", e10);
            }
        }

        @Override // com.google.crypto.tink.c.b
        public p6.g b() {
            w6.d dVar = this.f11514a;
            return new com.google.crypto.tink.b(dVar, dVar.b());
        }

        @Override // com.google.crypto.tink.c.b
        public Class c() {
            return this.f11514a.getClass();
        }

        @Override // com.google.crypto.tink.c.b
        public Set d() {
            return this.f11514a.i();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface b {
        p6.g a(Class cls);

        p6.g b();

        Class c();

        Set d();
    }

    c(c cVar) {
        this.f11513a = new ConcurrentHashMap(cVar.f11513a);
    }

    private static Object a(Object obj) {
        obj.getClass();
        return obj;
    }

    private static b b(w6.d dVar) {
        return new a(dVar);
    }

    private synchronized b d(String str) {
        if (!this.f11513a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (b) this.f11513a.get(str);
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
            b bVar2 = (b) this.f11513a.get(strC);
            if (bVar2 != null && !bVar2.c().equals(bVar.c())) {
                f11512b.warning("Attempted overwrite of a registered key manager for key type " + strC);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strC, bVar2.c().getName(), bVar.c().getName()));
            }
            if (z10) {
                this.f11513a.put(strC, bVar);
            } else {
                this.f11513a.putIfAbsent(strC, bVar);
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
        return this.f11513a.containsKey(str);
    }

    c() {
        this.f11513a = new ConcurrentHashMap();
    }
}
