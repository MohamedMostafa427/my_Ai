package w6;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f17964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f17965b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f17968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f17969b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f17968a.equals(this.f17968a) && cVar.f17969b.equals(this.f17969b);
        }

        public int hashCode() {
            return Objects.hash(this.f17968a, this.f17969b);
        }

        public String toString() {
            return this.f17968a.getSimpleName() + " with primitive type: " + this.f17969b.getSimpleName();
        }

        private c(Class cls, Class cls2) {
            this.f17968a = cls;
            this.f17969b = cls2;
        }
    }

    public Class c(Class cls) throws GeneralSecurityException {
        if (this.f17965b.containsKey(cls)) {
            return ((p6.o) this.f17965b.get(cls)).a();
        }
        throw new GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    public Object d(p6.f fVar, Class cls) throws GeneralSecurityException {
        c cVar = new c(fVar.getClass(), cls);
        if (this.f17964a.containsKey(cVar)) {
            return ((l) this.f17964a.get(cVar)).a(fVar);
        }
        throw new GeneralSecurityException("No PrimitiveConstructor for " + cVar + " available");
    }

    public Object e(com.google.crypto.tink.g gVar, Class cls) throws GeneralSecurityException {
        if (!this.f17965b.containsKey(cls)) {
            throw new GeneralSecurityException("No wrapper found for " + cls);
        }
        p6.o oVar = (p6.o) this.f17965b.get(cls);
        if (gVar.g().equals(oVar.a()) && oVar.a().equals(gVar.g())) {
            return oVar.c(gVar);
        }
        throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
    }

    private n(b bVar) {
        this.f17964a = new HashMap(bVar.f17966a);
        this.f17965b = new HashMap(bVar.f17967b);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f17966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f17967b;

        public b() {
            this.f17966a = new HashMap();
            this.f17967b = new HashMap();
        }

        n c() {
            return new n(this);
        }

        public b d(l lVar) throws GeneralSecurityException {
            if (lVar == null) {
                throw new NullPointerException("primitive constructor must be non-null");
            }
            c cVar = new c(lVar.c(), lVar.d());
            if (!this.f17966a.containsKey(cVar)) {
                this.f17966a.put(cVar, lVar);
                return this;
            }
            l lVar2 = (l) this.f17966a.get(cVar);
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
            if (!this.f17967b.containsKey(clsB)) {
                this.f17967b.put(clsB, oVar);
                return this;
            }
            p6.o oVar2 = (p6.o) this.f17967b.get(clsB);
            if (oVar2.equals(oVar) && oVar.equals(oVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + clsB);
        }

        public b(n nVar) {
            this.f17966a = new HashMap(nVar.f17964a);
            this.f17967b = new HashMap(nVar.f17965b);
        }
    }
}
