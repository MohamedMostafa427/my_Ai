package w6;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f17979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f17980b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f17983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f17984b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f17983a.equals(this.f17983a) && cVar.f17984b.equals(this.f17984b);
        }

        public int hashCode() {
            return Objects.hash(this.f17983a, this.f17984b);
        }

        public String toString() {
            return this.f17983a.getSimpleName() + " with primitive type: " + this.f17984b.getSimpleName();
        }

        private c(Class cls, Class cls2) {
            this.f17983a = cls;
            this.f17984b = cls2;
        }
    }

    public Class c(Class cls) throws GeneralSecurityException {
        if (this.f17980b.containsKey(cls)) {
            return ((p6.o) this.f17980b.get(cls)).a();
        }
        throw new GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    public Object d(p6.f fVar, Class cls) throws GeneralSecurityException {
        c cVar = new c(fVar.getClass(), cls);
        if (this.f17979a.containsKey(cVar)) {
            return ((l) this.f17979a.get(cVar)).a(fVar);
        }
        throw new GeneralSecurityException("No PrimitiveConstructor for " + cVar + " available");
    }

    public Object e(com.google.crypto.tink.g gVar, Class cls) throws GeneralSecurityException {
        if (!this.f17980b.containsKey(cls)) {
            throw new GeneralSecurityException("No wrapper found for " + cls);
        }
        p6.o oVar = (p6.o) this.f17980b.get(cls);
        if (gVar.g().equals(oVar.a()) && oVar.a().equals(gVar.g())) {
            return oVar.c(gVar);
        }
        throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
    }

    private n(b bVar) {
        this.f17979a = new HashMap(bVar.f17981a);
        this.f17980b = new HashMap(bVar.f17982b);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f17981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f17982b;

        public b() {
            this.f17981a = new HashMap();
            this.f17982b = new HashMap();
        }

        n c() {
            return new n(this);
        }

        public b d(l lVar) throws GeneralSecurityException {
            if (lVar == null) {
                throw new NullPointerException("primitive constructor must be non-null");
            }
            c cVar = new c(lVar.c(), lVar.d());
            if (!this.f17981a.containsKey(cVar)) {
                this.f17981a.put(cVar, lVar);
                return this;
            }
            l lVar2 = (l) this.f17981a.get(cVar);
            if (lVar2.equals(lVar) && lVar.equals(lVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + cVar);
        }

        public b e(p6.o oVar) throws GeneralSecurityException {
            if (oVar == null) {
                throw new NullPointerException("wrapper must be non-null");
            }
            Class clsB = oVar.b();
            if (!this.f17982b.containsKey(clsB)) {
                this.f17982b.put(clsB, oVar);
                return this;
            }
            p6.o oVar2 = (p6.o) this.f17982b.get(clsB);
            if (oVar2.equals(oVar) && oVar.equals(oVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + clsB);
        }

        public b(n nVar) {
            this.f17981a = new HashMap(nVar.f17979a);
            this.f17982b = new HashMap(nVar.f17980b);
        }
    }
}
