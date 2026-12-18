package w6;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f17991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f17992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f17993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f17994d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f17999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d7.a f18000b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f17999a.equals(this.f17999a) && cVar.f18000b.equals(this.f18000b);
        }

        public int hashCode() {
            return Objects.hash(this.f17999a, this.f18000b);
        }

        public String toString() {
            return this.f17999a.getSimpleName() + ", object identifier: " + this.f18000b;
        }

        private c(Class cls, d7.a aVar) {
            this.f17999a = cls;
            this.f18000b = aVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f18001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f18002b;

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return dVar.f18001a.equals(this.f18001a) && dVar.f18002b.equals(this.f18002b);
        }

        public int hashCode() {
            return Objects.hash(this.f18001a, this.f18002b);
        }

        public String toString() {
            return this.f18001a.getSimpleName() + " with serialization type: " + this.f18002b.getSimpleName();
        }

        private d(Class cls, Class cls2) {
            this.f18001a = cls;
            this.f18002b = cls2;
        }
    }

    public boolean e(q qVar) {
        return this.f17992b.containsKey(new c(qVar.getClass(), qVar.a()));
    }

    public p6.f f(q qVar, p6.p pVar) throws GeneralSecurityException {
        c cVar = new c(qVar.getClass(), qVar.a());
        if (this.f17992b.containsKey(cVar)) {
            return ((w6.b) this.f17992b.get(cVar)).d(qVar, pVar);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + cVar + " available");
    }

    private r(b bVar) {
        this.f17991a = new HashMap(bVar.f17995a);
        this.f17992b = new HashMap(bVar.f17996b);
        this.f17993c = new HashMap(bVar.f17997c);
        this.f17994d = new HashMap(bVar.f17998d);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f17995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f17996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f17997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f17998d;

        public b() {
            this.f17995a = new HashMap();
            this.f17996b = new HashMap();
            this.f17997c = new HashMap();
            this.f17998d = new HashMap();
        }

        r e() {
            return new r(this);
        }

        public b f(w6.b bVar) throws GeneralSecurityException {
            c cVar = new c(bVar.c(), bVar.b());
            if (!this.f17996b.containsKey(cVar)) {
                this.f17996b.put(cVar, bVar);
                return this;
            }
            w6.b bVar2 = (w6.b) this.f17996b.get(cVar);
            if (bVar2.equals(bVar) && bVar.equals(bVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        public b g(w6.c cVar) throws GeneralSecurityException {
            d dVar = new d(cVar.b(), cVar.c());
            if (!this.f17995a.containsKey(dVar)) {
                this.f17995a.put(dVar, cVar);
                return this;
            }
            w6.c cVar2 = (w6.c) this.f17995a.get(dVar);
            if (cVar2.equals(cVar) && cVar.equals(cVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public b h(j jVar) throws GeneralSecurityException {
            c cVar = new c(jVar.c(), jVar.b());
            if (!this.f17998d.containsKey(cVar)) {
                this.f17998d.put(cVar, jVar);
                return this;
            }
            j jVar2 = (j) this.f17998d.get(cVar);
            if (jVar2.equals(jVar) && jVar.equals(jVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        public b i(k kVar) throws GeneralSecurityException {
            d dVar = new d(kVar.b(), kVar.c());
            if (!this.f17997c.containsKey(dVar)) {
                this.f17997c.put(dVar, kVar);
                return this;
            }
            k kVar2 = (k) this.f17997c.get(dVar);
            if (kVar2.equals(kVar) && kVar.equals(kVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public b(r rVar) {
            this.f17995a = new HashMap(rVar.f17991a);
            this.f17996b = new HashMap(rVar.f17992b);
            this.f17997c = new HashMap(rVar.f17993c);
            this.f17998d = new HashMap(rVar.f17994d);
        }
    }
}
