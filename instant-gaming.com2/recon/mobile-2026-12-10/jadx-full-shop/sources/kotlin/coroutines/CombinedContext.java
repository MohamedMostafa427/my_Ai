package kotlin.coroutines;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.coroutines.CombinedContext;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class CombinedContext implements d, Serializable {
    private final d.b element;
    private final d left;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class Serialized implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14993a = new a(null);
        private static final long serialVersionUID = 0;
        private final d[] elements;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(f fVar) {
                this();
            }

            private a() {
            }
        }

        public Serialized(d[] elements) {
            j.f(elements, "elements");
            this.elements = elements;
        }

        private final Object readResolve() {
            d[] dVarArr = this.elements;
            d dVarF = EmptyCoroutineContext.f14994a;
            for (d dVar : dVarArr) {
                dVarF = dVarF.f(dVar);
            }
            return dVarF;
        }
    }

    public CombinedContext(d left, d.b element) {
        j.f(left, "left");
        j.f(element, "element");
        this.left = left;
        this.element = element;
    }

    private final boolean h(d.b bVar) {
        return j.a(a(bVar.getKey()), bVar);
    }

    private final boolean i(CombinedContext combinedContext) {
        while (h(combinedContext.element)) {
            d dVar = combinedContext.left;
            if (!(dVar instanceof CombinedContext)) {
                j.d(dVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return h((d.b) dVar);
            }
            combinedContext = (CombinedContext) dVar;
        }
        return false;
    }

    private final int j() {
        int i10 = 2;
        CombinedContext combinedContext = this;
        while (true) {
            d dVar = combinedContext.left;
            combinedContext = dVar instanceof CombinedContext ? (CombinedContext) dVar : null;
            if (combinedContext == null) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String k(String acc, d.b element) {
        j.f(acc, "acc");
        j.f(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m l(d[] dVarArr, Ref$IntRef ref$IntRef, m mVar, d.b element) {
        j.f(mVar, "<unused var>");
        j.f(element, "element");
        int i10 = ref$IntRef.element;
        ref$IntRef.element = i10 + 1;
        dVarArr[i10] = element;
        return m.f18844a;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        int iJ = j();
        final d[] dVarArr = new d[iJ];
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        j0(m.f18844a, new p() { // from class: e8.a
            @Override // m8.p
            public final Object invoke(Object obj, Object obj2) {
                return CombinedContext.l(dVarArr, ref$IntRef, (m) obj, (kotlin.coroutines.d.b) obj2);
            }
        });
        if (ref$IntRef.element == iJ) {
            return new Serialized(dVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // kotlin.coroutines.d
    public d.b a(d.c key) {
        j.f(key, "key");
        CombinedContext combinedContext = this;
        while (true) {
            d.b bVarA = combinedContext.element.a(key);
            if (bVarA != null) {
                return bVarA;
            }
            d dVar = combinedContext.left;
            if (!(dVar instanceof CombinedContext)) {
                return dVar.a(key);
            }
            combinedContext = (CombinedContext) dVar;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombinedContext)) {
            return false;
        }
        CombinedContext combinedContext = (CombinedContext) obj;
        return combinedContext.j() == j() && combinedContext.i(this);
    }

    @Override // kotlin.coroutines.d
    public d f(d dVar) {
        return d.a.b(this, dVar);
    }

    public int hashCode() {
        return this.left.hashCode() + this.element.hashCode();
    }

    @Override // kotlin.coroutines.d
    public Object j0(Object obj, p operation) {
        j.f(operation, "operation");
        return operation.invoke(this.left.j0(obj, operation), this.element);
    }

    public String toString() {
        return '[' + ((String) j0("", new p() { // from class: e8.b
            @Override // m8.p
            public final Object invoke(Object obj, Object obj2) {
                return CombinedContext.k((String) obj, (kotlin.coroutines.d.b) obj2);
            }
        })) + ']';
    }

    @Override // kotlin.coroutines.d
    public d y(d.c key) {
        j.f(key, "key");
        if (this.element.a(key) != null) {
            return this.left;
        }
        d dVarY = this.left.y(key);
        if (dVarY == this.left) {
            return this;
        }
        return dVarY == EmptyCoroutineContext.f14994a ? this.element : new CombinedContext(dVarY, this.element);
    }
}
