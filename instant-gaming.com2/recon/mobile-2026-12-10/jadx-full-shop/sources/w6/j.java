package w6;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d7.a f17969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f17970b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f17971c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d7.a aVar, Class cls, b bVar) {
            super(aVar, cls, null);
            this.f17971c = bVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
    }

    /* synthetic */ j(d7.a aVar, Class cls, a aVar2) {
        this(aVar, cls);
    }

    public static j a(b bVar, d7.a aVar, Class cls) {
        return new a(aVar, cls, bVar);
    }

    public final d7.a b() {
        return this.f17969a;
    }

    public final Class c() {
        return this.f17970b;
    }

    private j(d7.a aVar, Class cls) {
        this.f17969a = aVar;
        this.f17970b = cls;
    }
}
