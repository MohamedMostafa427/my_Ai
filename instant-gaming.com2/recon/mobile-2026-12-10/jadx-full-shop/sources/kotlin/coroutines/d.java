package kotlin.coroutines;

import kotlin.jvm.internal.j;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public interface d {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public static d b(d dVar, d context) {
            j.f(context, "context");
            return context == EmptyCoroutineContext.f14994a ? dVar : (d) context.j0(dVar, new p() { // from class: e8.e
                @Override // m8.p
                public final Object invoke(Object obj, Object obj2) {
                    return kotlin.coroutines.d.a.c((kotlin.coroutines.d) obj, (kotlin.coroutines.d.b) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static d c(d acc, b element) {
            j.f(acc, "acc");
            j.f(element, "element");
            d dVarY = acc.y(element.getKey());
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f14994a;
            if (dVarY == emptyCoroutineContext) {
                return element;
            }
            kotlin.coroutines.c.b bVar = kotlin.coroutines.c.f14998b;
            kotlin.coroutines.c cVar = (kotlin.coroutines.c) dVarY.a(bVar);
            if (cVar == null) {
                return new CombinedContext(dVarY, element);
            }
            d dVarY2 = dVarY.y(bVar);
            return dVarY2 == emptyCoroutineContext ? new CombinedContext(element, cVar) : new CombinedContext(new CombinedContext(dVarY2, element), cVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b extends d {

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public static Object a(b bVar, Object obj, p operation) {
                j.f(operation, "operation");
                return operation.invoke(obj, bVar);
            }

            public static b b(b bVar, c key) {
                j.f(key, "key");
                if (!j.a(bVar.getKey(), key)) {
                    return null;
                }
                j.d(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static d c(b bVar, c key) {
                j.f(key, "key");
                return j.a(bVar.getKey(), key) ? EmptyCoroutineContext.f14994a : bVar;
            }

            public static d d(b bVar, d context) {
                j.f(context, "context");
                return a.b(bVar, context);
            }
        }

        @Override // kotlin.coroutines.d
        b a(c cVar);

        c getKey();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface c {
    }

    b a(c cVar);

    d f(d dVar);

    Object j0(Object obj, p pVar);

    d y(c cVar);
}
