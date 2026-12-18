package com.google.crypto.tink;

import b7.x;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.h0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import p6.o;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f11533a = Logger.getLogger(h.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference f11534b = new AtomicReference(new c());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentMap f11535c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentMap f11536d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentMap f11537e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConcurrentMap f11538f = new ConcurrentHashMap();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w6.d f11539a;

        a(w6.d dVar) {
            this.f11539a = dVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface b {
    }

    private static b a(w6.d dVar) {
        return new a(dVar);
    }

    private static synchronized void b(String str, Map map, boolean z10) {
        if (z10) {
            try {
                ConcurrentMap concurrentMap = f11536d;
                if (concurrentMap.containsKey(str) && !((Boolean) concurrentMap.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            if (((c) f11534b.get()).j(str)) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!f11538f.containsKey(entry.getKey())) {
                        throw new GeneralSecurityException("Attempted to register a new key template " + ((String) entry.getKey()) + " from an existing key manager of type " + str);
                    }
                }
            } else {
                for (Map.Entry entry2 : map.entrySet()) {
                    if (f11538f.containsKey(entry2.getKey())) {
                        throw new GeneralSecurityException("Attempted overwrite of a registered key template " + ((String) entry2.getKey()));
                    }
                }
            }
        }
    }

    static Object c(p6.f fVar, Class cls) {
        return w6.h.c().b(fVar, cls);
    }

    public static Class d(Class cls) {
        try {
            return w6.h.c().a(cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    public static Object e(KeyData keyData, Class cls) {
        return f(keyData.W(), keyData.X(), cls);
    }

    public static Object f(String str, ByteString byteString, Class cls) {
        return ((c) f11534b.get()).c(str, cls).d(byteString);
    }

    public static Object g(String str, byte[] bArr, Class cls) {
        return f(str, ByteString.h(bArr), cls);
    }

    public static p6.g h(String str) {
        return ((c) f11534b.get()).f(str);
    }

    static synchronized Map i() {
        return Collections.unmodifiableMap(f11538f);
    }

    public static synchronized h0 j(x xVar) {
        p6.g gVarH;
        gVarH = h(xVar.W());
        if (!((Boolean) f11536d.get(xVar.W())).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + xVar.W());
        }
        return gVarH.a(xVar.X());
    }

    public static synchronized KeyData k(x xVar) {
        p6.g gVarH;
        gVarH = h(xVar.W());
        if (!((Boolean) f11536d.get(xVar.W())).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + xVar.W());
        }
        return gVarH.b(xVar.X());
    }

    public static synchronized void l(w6.d dVar, boolean z10) {
        try {
            if (dVar == null) {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
            AtomicReference atomicReference = f11534b;
            c cVar = new c((c) atomicReference.get());
            cVar.g(dVar);
            String strD = dVar.d();
            b(strD, z10 ? dVar.f().c() : Collections.EMPTY_MAP, z10);
            if (!((c) atomicReference.get()).j(strD)) {
                f11535c.put(strD, a(dVar));
                if (z10) {
                    m(strD, dVar.f().c());
                }
            }
            f11536d.put(strD, Boolean.valueOf(z10));
            atomicReference.set(cVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void m(String str, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            f11538f.put((String) entry.getKey(), KeyTemplate.a(str, ((h0) ((w6.d.a.C0265a) entry.getValue()).f17940a).f(), ((w6.d.a.C0265a) entry.getValue()).f17941b));
        }
    }

    public static synchronized void n(o oVar) {
        w6.h.c().e(oVar);
    }

    public static Object o(g gVar, Class cls) {
        return w6.h.c().f(gVar, cls);
    }
}
