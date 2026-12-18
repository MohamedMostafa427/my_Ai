package com.google.crypto.tink;

import c7.k;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import w6.o;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f11529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f11530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f11531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z6.a f11532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11533e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f11534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ConcurrentMap f11535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f11536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private z6.a f11537d;

        private b c(Object obj, Object obj2, com.google.crypto.tink.proto.a.c cVar, boolean z10) throws GeneralSecurityException {
            if (this.f11535b == null) {
                throw new IllegalStateException("addPrimitive cannot be called after build");
            }
            if (obj == null && obj2 == null) {
                throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
            }
            if (cVar.Y() != KeyStatusType.ENABLED) {
                throw new GeneralSecurityException("only ENABLED key is allowed");
            }
            c cVarB = g.b(obj, obj2, cVar, this.f11535b);
            if (!z10) {
                return this;
            }
            if (this.f11536c != null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.f11536c = cVarB;
            return this;
        }

        public b a(Object obj, Object obj2, com.google.crypto.tink.proto.a.c cVar) {
            return c(obj, obj2, cVar, false);
        }

        public b b(Object obj, Object obj2, com.google.crypto.tink.proto.a.c cVar) {
            return c(obj, obj2, cVar, true);
        }

        public g d() {
            ConcurrentMap concurrentMap = this.f11535b;
            if (concurrentMap == null) {
                throw new IllegalStateException("build cannot be called twice");
            }
            g gVar = new g(concurrentMap, this.f11536c, this.f11537d, this.f11534a);
            this.f11535b = null;
            return gVar;
        }

        public b e(z6.a aVar) {
            if (this.f11535b == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            this.f11537d = aVar;
            return this;
        }

        private b(Class cls) {
            this.f11535b = new ConcurrentHashMap();
            this.f11534a = cls;
            this.f11537d = z6.a.f18823b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f11538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f11539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f11540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final KeyStatusType f11541d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final OutputPrefixType f11542e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f11543f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f11544g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final p6.f f11545h;

        c(Object obj, Object obj2, byte[] bArr, KeyStatusType keyStatusType, OutputPrefixType outputPrefixType, int i10, String str, p6.f fVar) {
            this.f11538a = obj;
            this.f11539b = obj2;
            this.f11540c = Arrays.copyOf(bArr, bArr.length);
            this.f11541d = keyStatusType;
            this.f11542e = outputPrefixType;
            this.f11543f = i10;
            this.f11544g = str;
            this.f11545h = fVar;
        }

        public Object a() {
            return this.f11538a;
        }

        public final byte[] b() {
            byte[] bArr = this.f11540c;
            if (bArr == null) {
                return null;
            }
            return Arrays.copyOf(bArr, bArr.length);
        }

        public p6.f c() {
            return this.f11545h;
        }

        public int d() {
            return this.f11543f;
        }

        public String e() {
            return this.f11544g;
        }

        public OutputPrefixType f() {
            return this.f11542e;
        }

        public Object g() {
            return this.f11539b;
        }

        public KeyStatusType h() {
            return this.f11541d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f11546a;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            byte[] bArr = this.f11546a;
            int length = bArr.length;
            byte[] bArr2 = dVar.f11546a;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            int i10 = 0;
            while (true) {
                byte[] bArr3 = this.f11546a;
                if (i10 >= bArr3.length) {
                    return 0;
                }
                byte b10 = bArr3[i10];
                byte b11 = dVar.f11546a[i10];
                if (b10 != b11) {
                    return b10 - b11;
                }
                i10++;
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return Arrays.equals(this.f11546a, ((d) obj).f11546a);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f11546a);
        }

        public String toString() {
            return k.b(this.f11546a);
        }

        private d(byte[] bArr) {
            this.f11546a = Arrays.copyOf(bArr, bArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static c b(Object obj, Object obj2, com.google.crypto.tink.proto.a.c cVar, ConcurrentMap concurrentMap) {
        Integer numValueOf = Integer.valueOf(cVar.W());
        if (cVar.X() == OutputPrefixType.RAW) {
            numValueOf = null;
        }
        c cVar2 = new c(obj, obj2, p6.c.a(cVar), cVar.Y(), cVar.X(), cVar.W(), cVar.V().W(), w6.i.a().d(o.b(cVar.V().W(), cVar.V().X(), cVar.V().V(), cVar.X(), numValueOf), p6.e.a()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar2);
        d dVar = new d(cVar2.b());
        List list = (List) concurrentMap.put(dVar, Collections.unmodifiableList(arrayList));
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            arrayList2.add(cVar2);
            concurrentMap.put(dVar, Collections.unmodifiableList(arrayList2));
        }
        return cVar2;
    }

    public static b j(Class cls) {
        return new b(cls);
    }

    public Collection c() {
        return this.f11529a.values();
    }

    public z6.a d() {
        return this.f11532d;
    }

    public c e() {
        return this.f11530b;
    }

    public List f(byte[] bArr) {
        List list = (List) this.f11529a.get(new d(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public Class g() {
        return this.f11531c;
    }

    public List h() {
        return f(p6.c.f16621a);
    }

    public boolean i() {
        return !this.f11532d.b().isEmpty();
    }

    private g(ConcurrentMap concurrentMap, c cVar, z6.a aVar, Class cls) {
        this.f11529a = concurrentMap;
        this.f11530b = cVar;
        this.f11531c = cls;
        this.f11532d = aVar;
        this.f11533e = false;
    }
}
