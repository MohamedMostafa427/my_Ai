package r8;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Iterable, n8.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0237a f17142h = new C0237a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f17143a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final char f17144c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17145e;

    /* JADX INFO: renamed from: r8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0237a {
        public /* synthetic */ C0237a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0237a() {
        }
    }

    public a(char c10, char c11, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i10 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f17143a = c10;
        this.f17144c = (char) g8.c.b(c10, c11, i10);
        this.f17145e = i10;
    }

    public final char c() {
        return this.f17143a;
    }

    public final char f() {
        return this.f17144c;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a8.f iterator() {
        return new b(this.f17143a, this.f17144c, this.f17145e);
    }
}
