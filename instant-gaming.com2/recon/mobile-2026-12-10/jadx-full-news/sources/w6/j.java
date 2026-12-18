package w6;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d7.a f17954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f17955b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f17956c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d7.a aVar, Class cls, b bVar) {
            super(aVar, cls, null);
            this.f17956c = bVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
    }

    /* synthetic */ j(d7.a aVar, Class cls, a aVar2) {
        this(aVar, cls);
    }

    public static j a(b bVar, d7.a aVar, Class cls) {
        return new a(aVar, cls, bVar);
    }

    public final d7.a b() {
        return this.f17954a;
    }

    public final Class c() {
        return this.f17955b;
    }

    private j(d7.a aVar, Class cls) {
        this.f17954a = aVar;
        this.f17955b = cls;
    }
}
