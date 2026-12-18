package w6;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d7.a f17930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f17931b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC0264b f17932c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d7.a aVar, Class cls, InterfaceC0264b interfaceC0264b) {
            super(aVar, cls, null);
            this.f17932c = interfaceC0264b;
        }

        @Override // w6.b
        public p6.f d(q qVar, p6.p pVar) {
            return this.f17932c.a(qVar, pVar);
        }
    }

    /* JADX INFO: renamed from: w6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface InterfaceC0264b {
        p6.f a(q qVar, p6.p pVar);
    }

    /* synthetic */ b(d7.a aVar, Class cls, a aVar2) {
        this(aVar, cls);
    }

    public static b a(InterfaceC0264b interfaceC0264b, d7.a aVar, Class cls) {
        return new a(aVar, cls, interfaceC0264b);
    }

    public final d7.a b() {
        return this.f17930a;
    }

    public final Class c() {
        return this.f17931b;
    }

    public abstract p6.f d(q qVar, p6.p pVar);

    private b(d7.a aVar, Class cls) {
        this.f17930a = aVar;
        this.f17931b = cls;
    }
}
