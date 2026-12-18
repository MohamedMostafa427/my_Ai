package androidx.room;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class c implements z1.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4604c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ z1.d f4605a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public c(z1.d delegate) {
        kotlin.jvm.internal.k.f(delegate, "delegate");
        this.f4605a = delegate;
    }

    @Override // z1.d
    public boolean A0() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // z1.d
    public boolean I(int i10) {
        return this.f4605a.I(i10);
    }

    @Override // z1.d
    public void L(int i10, String value) {
        kotlin.jvm.internal.k.f(value, "value");
        this.f4605a.L(i10, value);
    }

    @Override // z1.d
    public String b0(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // z1.d, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // z1.d
    public void g(int i10, double d10) {
        this.f4605a.g(i10, d10);
    }

    @Override // z1.d
    public byte[] getBlob(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // z1.d
    public int getColumnCount() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // z1.d
    public String getColumnName(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // z1.d
    public long getLong(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // z1.d
    public boolean isNull(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // z1.d
    public void j(int i10, long j10) {
        this.f4605a.j(i10, j10);
    }

    @Override // z1.d
    public void l(int i10, byte[] value) {
        kotlin.jvm.internal.k.f(value, "value");
        this.f4605a.l(i10, value);
    }

    @Override // z1.d
    public void m(int i10) {
        this.f4605a.m(i10);
    }

    @Override // z1.d
    public void reset() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }
}
