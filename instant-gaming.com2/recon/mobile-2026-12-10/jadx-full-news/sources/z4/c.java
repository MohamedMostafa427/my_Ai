package z4;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f18803b = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f18804a;

    private c(Object obj) {
        this.f18804a = obj;
    }

    public static b a(Object obj) {
        return new c(d.c(obj, "instance cannot be null"));
    }

    @Override // y7.a
    public Object get() {
        return this.f18804a;
    }
}
