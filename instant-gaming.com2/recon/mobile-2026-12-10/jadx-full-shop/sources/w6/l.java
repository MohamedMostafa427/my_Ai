package w6;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f17975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f17976b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f17977c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f17977c = bVar;
        }

        @Override // w6.l
        public Object a(p6.f fVar) {
            return this.f17977c.a(fVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        Object a(p6.f fVar);
    }

    /* synthetic */ l(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static l b(b bVar, Class cls, Class cls2) {
        return new a(cls, cls2, bVar);
    }

    public abstract Object a(p6.f fVar);

    public Class c() {
        return this.f17975a;
    }

    public Class d() {
        return this.f17976b;
    }

    private l(Class cls, Class cls2) {
        this.f17975a = cls;
        this.f17976b = cls2;
    }
}
