package t8;

import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k extends i {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f17558a;

        public a(Iterator it) {
            this.f17558a = it;
        }

        @Override // t8.f
        public Iterator iterator() {
            return this.f17558a;
        }
    }

    public static f b(Iterator it) {
        kotlin.jvm.internal.j.f(it, "<this>");
        return c(new a(it));
    }

    public static final f c(f fVar) {
        kotlin.jvm.internal.j.f(fVar, "<this>");
        return fVar instanceof t8.a ? fVar : new t8.a(fVar);
    }

    public static f d(final m8.a nextFunction) {
        kotlin.jvm.internal.j.f(nextFunction, "nextFunction");
        return c(new e(nextFunction, new m8.l() { // from class: t8.j
            @Override // m8.l
            public final Object invoke(Object obj) {
                return k.e(nextFunction, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(m8.a aVar, Object it) {
        kotlin.jvm.internal.j.f(it, "it");
        return aVar.invoke();
    }
}
