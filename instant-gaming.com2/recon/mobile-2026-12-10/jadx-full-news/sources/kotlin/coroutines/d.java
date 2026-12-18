package kotlin.coroutines;

import kotlin.jvm.internal.k;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface d {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public static d b(d dVar, d context) {
            k.f(context, "context");
            return context == EmptyCoroutineContext.f14977a ? dVar : (d) context.j0(dVar, new p() { // from class: e8.e
                @Override // m8.p
                public final Object invoke(Object obj, Object obj2) {
                    return kotlin.coroutines.d.a.c((kotlin.coroutines.d) obj, (kotlin.coroutines.d.b) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static d c(d acc, b element) {
            k.f(acc, "acc");
            k.f(element, "element");
            d dVarY = acc.y(element.getKey());
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f14977a;
            if (dVarY == emptyCoroutineContext) {
                return element;
            }
            kotlin.coroutines.c.b bVar = kotlin.coroutines.c.f14981b;
            kotlin.coroutines.c cVar = (kotlin.coroutines.c) dVarY.a(bVar);
            if (cVar == null) {
                return new CombinedContext(dVarY, element);
            }
            d dVarY2 = dVarY.y(bVar);
            return dVarY2 == emptyCoroutineContext ? new CombinedContext(element, cVar) : new CombinedContext(new CombinedContext(dVarY2, element), cVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b extends d {

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {
            public static Object a(b bVar, Object obj, p operation) {
                k.f(operation, "operation");
                return operation.invoke(obj, bVar);
            }

            public static b b(b bVar, c key) {
                k.f(key, "key");
                if (!k.a(bVar.getKey(), key)) {
                    return null;
                }
                k.d(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static d c(b bVar, c key) {
                k.f(key, "key");
                return k.a(bVar.getKey(), key) ? EmptyCoroutineContext.f14977a : bVar;
            }

            public static d d(b bVar, d context) {
                k.f(context, "context");
                return a.b(bVar, context);
            }
        }

        @Override // kotlin.coroutines.d
        b a(c cVar);

        c getKey();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface c {
    }

    b a(c cVar);

    d f(d dVar);

    Object j0(Object obj, p pVar);

    d y(c cVar);
}
