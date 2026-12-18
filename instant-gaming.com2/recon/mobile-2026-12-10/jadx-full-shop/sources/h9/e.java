package h9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f13600e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long[] f13601f = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f9.d f13602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.p f13603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f13604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long[] f13605d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public e(f9.d descriptor, m8.p readIfAbsent) {
        kotlin.jvm.internal.j.f(descriptor, "descriptor");
        kotlin.jvm.internal.j.f(readIfAbsent, "readIfAbsent");
        this.f13602a = descriptor;
        this.f13603b = readIfAbsent;
        int iF = descriptor.f();
        if (iF <= 64) {
            this.f13604c = iF != 64 ? (-1) << iF : 0L;
            this.f13605d = f13601f;
        } else {
            this.f13604c = 0L;
            this.f13605d = e(iF);
        }
    }

    private final void b(int i10) {
        int i11 = (i10 >>> 6) - 1;
        long[] jArr = this.f13605d;
        jArr[i11] = jArr[i11] | (1 << (i10 & 63));
    }

    private final int c() {
        int length = this.f13605d.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            int i12 = i11 * 64;
            long j10 = this.f13605d[i10];
            while (j10 != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
                j10 |= 1 << iNumberOfTrailingZeros;
                int i13 = iNumberOfTrailingZeros + i12;
                if (((Boolean) this.f13603b.invoke(this.f13602a, Integer.valueOf(i13))).booleanValue()) {
                    this.f13605d[i10] = j10;
                    return i13;
                }
            }
            this.f13605d[i10] = j10;
            i10 = i11;
        }
        return -1;
    }

    private final long[] e(int i10) {
        long[] jArr = new long[(i10 - 1) >>> 6];
        if ((i10 & 63) != 0) {
            jArr[kotlin.collections.e.F(jArr)] = (-1) << i10;
        }
        return jArr;
    }

    public final void a(int i10) {
        if (i10 < 64) {
            this.f13604c |= 1 << i10;
        } else {
            b(i10);
        }
    }

    public final int d() {
        int iNumberOfTrailingZeros;
        int iF = this.f13602a.f();
        do {
            long j10 = this.f13604c;
            if (j10 == -1) {
                if (iF > 64) {
                    return c();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
            this.f13604c |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) this.f13603b.invoke(this.f13602a, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}
