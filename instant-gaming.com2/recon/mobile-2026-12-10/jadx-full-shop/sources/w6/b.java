package w6;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d7.a f17945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f17946b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC0265b f17947c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d7.a aVar, Class cls, InterfaceC0265b interfaceC0265b) {
            super(aVar, cls, null);
            this.f17947c = interfaceC0265b;
        }

        @Override // w6.b
        public p6.f d(q qVar, p6.p pVar) {
            return this.f17947c.a(qVar, pVar);
        }
    }

    /* JADX INFO: renamed from: w6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface InterfaceC0265b {
        p6.f a(q qVar, p6.p pVar);
    }

    /* synthetic */ b(d7.a aVar, Class cls, a aVar2) {
        this(aVar, cls);
    }

    public static b a(InterfaceC0265b interfaceC0265b, d7.a aVar, Class cls) {
        return new a(aVar, cls, interfaceC0265b);
    }

    public final d7.a b() {
        return this.f17945a;
    }

    public final Class c() {
        return this.f17946b;
    }

    public abstract p6.f d(q qVar, p6.p pVar);

    private b(d7.a aVar, Class cls) {
        this.f17945a = aVar;
        this.f17946b = cls;
    }
}
