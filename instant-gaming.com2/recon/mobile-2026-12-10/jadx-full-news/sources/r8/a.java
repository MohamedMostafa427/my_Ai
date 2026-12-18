package r8;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Iterable, n8.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0236a f17126h = new C0236a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f17127a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final char f17128c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17129e;

    /* JADX INFO: renamed from: r8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0236a {
        public /* synthetic */ C0236a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0236a() {
        }
    }

    public a(char c10, char c11, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i10 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f17127a = c10;
        this.f17128c = (char) g8.c.b(c10, c11, i10);
        this.f17129e = i10;
    }

    public final char c() {
        return this.f17127a;
    }

    public final char f() {
        return this.f17128c;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a8.f iterator() {
        return new b(this.f17127a, this.f17128c, this.f17129e);
    }
}
