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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f11515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f11516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f11517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z6.a f11518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11519e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f11520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ConcurrentMap f11521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f11522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private z6.a f11523d;

        private b c(Object obj, Object obj2, com.google.crypto.tink.proto.a.c cVar, boolean z10) throws GeneralSecurityException {
            if (this.f11521b == null) {
                throw new IllegalStateException("addPrimitive cannot be called after build");
            }
            if (obj == null && obj2 == null) {
                throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
            }
            if (cVar.Y() != KeyStatusType.ENABLED) {
                throw new GeneralSecurityException("only ENABLED key is allowed");
            }
            c cVarB = g.b(obj, obj2, cVar, this.f11521b);
            if (!z10) {
                return this;
            }
            if (this.f11522c != null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.f11522c = cVarB;
            return this;
        }

        public b a(Object obj, Object obj2, com.google.crypto.tink.proto.a.c cVar) {
            return c(obj, obj2, cVar, false);
        }

        public b b(Object obj, Object obj2, com.google.crypto.tink.proto.a.c cVar) {
            return c(obj, obj2, cVar, true);
        }

        public g d() {
            ConcurrentMap concurrentMap = this.f11521b;
            if (concurrentMap == null) {
                throw new IllegalStateException("build cannot be called twice");
            }
            g gVar = new g(concurrentMap, this.f11522c, this.f11523d, this.f11520a);
            this.f11521b = null;
            return gVar;
        }

        public b e(z6.a aVar) {
            if (this.f11521b == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            this.f11523d = aVar;
            return this;
        }

        private b(Class cls) {
            this.f11521b = new ConcurrentHashMap();
            this.f11520a = cls;
            this.f11523d = z6.a.f18807b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f11524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f11525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f11526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final KeyStatusType f11527d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final OutputPrefixType f11528e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f11529f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f11530g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final p6.f f11531h;

        c(Object obj, Object obj2, byte[] bArr, KeyStatusType keyStatusType, OutputPrefixType outputPrefixType, int i10, String str, p6.f fVar) {
            this.f11524a = obj;
            this.f11525b = obj2;
            this.f11526c = Arrays.copyOf(bArr, bArr.length);
            this.f11527d = keyStatusType;
            this.f11528e = outputPrefixType;
            this.f11529f = i10;
            this.f11530g = str;
            this.f11531h = fVar;
        }

        public Object a() {
            return this.f11524a;
        }

        public final byte[] b() {
            byte[] bArr = this.f11526c;
            if (bArr == null) {
                return null;
            }
            return Arrays.copyOf(bArr, bArr.length);
        }

        public p6.f c() {
            return this.f11531h;
        }

        public int d() {
            return this.f11529f;
        }

        public String e() {
            return this.f11530g;
        }

        public OutputPrefixType f() {
            return this.f11528e;
        }

        public Object g() {
            return this.f11525b;
        }

        public KeyStatusType h() {
            return this.f11527d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f11532a;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            byte[] bArr = this.f11532a;
            int length = bArr.length;
            byte[] bArr2 = dVar.f11532a;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            int i10 = 0;
            while (true) {
                byte[] bArr3 = this.f11532a;
                if (i10 >= bArr3.length) {
                    return 0;
                }
                byte b10 = bArr3[i10];
                byte b11 = dVar.f11532a[i10];
                if (b10 != b11) {
                    return b10 - b11;
                }
                i10++;
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return Arrays.equals(this.f11532a, ((d) obj).f11532a);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f11532a);
        }

        public String toString() {
            return k.b(this.f11532a);
        }

        private d(byte[] bArr) {
            this.f11532a = Arrays.copyOf(bArr, bArr.length);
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
        return this.f11515a.values();
    }

    public z6.a d() {
        return this.f11518d;
    }

    public c e() {
        return this.f11516b;
    }

    public List f(byte[] bArr) {
        List list = (List) this.f11515a.get(new d(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public Class g() {
        return this.f11517c;
    }

    public List h() {
        return f(p6.c.f16605a);
    }

    public boolean i() {
        return !this.f11518d.b().isEmpty();
    }

    private g(ConcurrentMap concurrentMap, c cVar, z6.a aVar, Class cls) {
        this.f11515a = concurrentMap;
        this.f11516b = cVar;
        this.f11517c = cls;
        this.f11518d = aVar;
        this.f11519e = false;
    }
}
