package w6;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f17976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f17977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f17978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f17979d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f17984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d7.a f17985b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f17984a.equals(this.f17984a) && cVar.f17985b.equals(this.f17985b);
        }

        public int hashCode() {
            return Objects.hash(this.f17984a, this.f17985b);
        }

        public String toString() {
            return this.f17984a.getSimpleName() + ", object identifier: " + this.f17985b;
        }

        private c(Class cls, d7.a aVar) {
            this.f17984a = cls;
            this.f17985b = aVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f17986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f17987b;

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return dVar.f17986a.equals(this.f17986a) && dVar.f17987b.equals(this.f17987b);
        }

        public int hashCode() {
            return Objects.hash(this.f17986a, this.f17987b);
        }

        public String toString() {
            return this.f17986a.getSimpleName() + " with serialization type: " + this.f17987b.getSimpleName();
        }

        private d(Class cls, Class cls2) {
            this.f17986a = cls;
            this.f17987b = cls2;
        }
    }

    public boolean e(q qVar) {
        return this.f17977b.containsKey(new c(qVar.getClass(), qVar.a()));
    }

    public p6.f f(q qVar, p6.p pVar) throws GeneralSecurityException {
        c cVar = new c(qVar.getClass(), qVar.a());
        if (this.f17977b.containsKey(cVar)) {
            return ((w6.b) this.f17977b.get(cVar)).d(qVar, pVar);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + cVar + " available");
    }

    private r(b bVar) {
        this.f17976a = new HashMap(bVar.f17980a);
        this.f17977b = new HashMap(bVar.f17981b);
        this.f17978c = new HashMap(bVar.f17982c);
        this.f17979d = new HashMap(bVar.f17983d);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f17980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f17981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f17982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f17983d;

        public b() {
            this.f17980a = new HashMap();
            this.f17981b = new HashMap();
            this.f17982c = new HashMap();
            this.f17983d = new HashMap();
        }

        r e() {
            return new r(this);
        }

        public b f(w6.b bVar) throws GeneralSecurityException {
            c cVar = new c(bVar.c(), bVar.b());
            if (!this.f17981b.containsKey(cVar)) {
                this.f17981b.put(cVar, bVar);
                return this;
            }
            w6.b bVar2 = (w6.b) this.f17981b.get(cVar);
            if (bVar2.equals(bVar) && bVar.equals(bVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        public b g(w6.c cVar) throws GeneralSecurityException {
            d dVar = new d(cVar.b(), cVar.c());
            if (!this.f17980a.containsKey(dVar)) {
                this.f17980a.put(dVar, cVar);
                return this;
            }
            w6.c cVar2 = (w6.c) this.f17980a.get(dVar);
            if (cVar2.equals(cVar) && cVar.equals(cVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public b h(j jVar) throws GeneralSecurityException {
            c cVar = new c(jVar.c(), jVar.b());
            if (!this.f17983d.containsKey(cVar)) {
                this.f17983d.put(cVar, jVar);
                return this;
            }
            j jVar2 = (j) this.f17983d.get(cVar);
            if (jVar2.equals(jVar) && jVar.equals(jVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        public b i(k kVar) throws GeneralSecurityException {
            d dVar = new d(kVar.b(), kVar.c());
            if (!this.f17982c.containsKey(dVar)) {
                this.f17982c.put(dVar, kVar);
                return this;
            }
            k kVar2 = (k) this.f17982c.get(dVar);
            if (kVar2.equals(kVar) && kVar.equals(kVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public b(r rVar) {
            this.f17980a = new HashMap(rVar.f17976a);
            this.f17981b = new HashMap(rVar.f17977b);
            this.f17982c = new HashMap(rVar.f17978c);
            this.f17983d = new HashMap(rVar.f17979d);
        }
    }
}
