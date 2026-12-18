package w6;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f17960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f17961b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f17962c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f17962c = bVar;
        }

        @Override // w6.l
        public Object a(p6.f fVar) {
            return this.f17962c.a(fVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        return this.f17960a;
    }

    public Class d() {
        return this.f17961b;
    }

    private l(Class cls, Class cls2) {
        this.f17960a = cls;
        this.f17961b = cls2;
    }
}
