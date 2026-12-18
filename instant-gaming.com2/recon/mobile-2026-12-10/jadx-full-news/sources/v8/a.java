package v8;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import kotlin.time.DurationUnit;
import r8.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0257a f17750c = new C0257a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f17751e = h(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f17752h = c.i(4611686018427387903L);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f17753i = c.i(-4611686018427387903L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17754a;

    /* JADX INFO: renamed from: v8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0257a {
        public /* synthetic */ C0257a(f fVar) {
            this();
        }

        private C0257a() {
        }
    }

    private /* synthetic */ a(long j10) {
        this.f17754a = j10;
    }

    public static final boolean A(long j10) {
        return j10 == f17752h || j10 == f17753i;
    }

    public static final boolean B(long j10) {
        return j10 < 0;
    }

    public static final boolean C(long j10) {
        return j10 > 0;
    }

    public static final long D(long j10, long j11) {
        if (A(j10)) {
            if (x(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (A(j11)) {
            return j11;
        }
        if ((((int) j10) & 1) != (((int) j11) & 1)) {
            return y(j10) ? a(j10, v(j10), v(j11)) : a(j10, v(j11), v(j10));
        }
        long jV = v(j10) + v(j11);
        return z(j10) ? c.l(jV) : c.j(jV);
    }

    public static final long E(long j10, DurationUnit unit) {
        k.f(unit, "unit");
        if (j10 == f17752h) {
            return Long.MAX_VALUE;
        }
        if (j10 == f17753i) {
            return Long.MIN_VALUE;
        }
        return d.a(v(j10), u(j10), unit);
    }

    public static String F(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f17752h) {
            return "Infinity";
        }
        if (j10 == f17753i) {
            return "-Infinity";
        }
        boolean zB = B(j10);
        StringBuilder sb = new StringBuilder();
        if (zB) {
            sb.append('-');
        }
        long j11 = j(j10);
        long jL = l(j11);
        int iK = k(j11);
        int iR = r(j11);
        int iT = t(j11);
        int iS = s(j11);
        int i10 = 0;
        boolean z10 = jL != 0;
        boolean z11 = iK != 0;
        boolean z12 = iR != 0;
        boolean z13 = (iT == 0 && iS == 0) ? false : true;
        if (z10) {
            sb.append(jL);
            sb.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb.append(' ');
            }
            sb.append(iK);
            sb.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb.append(' ');
            }
            sb.append(iR);
            sb.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb.append(' ');
            }
            if (iT != 0 || z10 || z11 || z12) {
                b(j10, sb, iT, iS, 9, "s", false);
            } else if (iS >= 1000000) {
                b(j10, sb, iS / 1000000, iS % 1000000, 6, "ms", false);
            } else if (iS >= 1000) {
                b(j10, sb, iS / 1000, iS % 1000, 3, "us", false);
            } else {
                sb.append(iS);
                sb.append("ns");
            }
            i10 = i13;
        }
        if (zB && i10 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long G(long j10) {
        return c.h(-v(j10), ((int) j10) & 1);
    }

    private static final long a(long j10, long j11, long j12) {
        long jN = c.n(j12);
        long j13 = j11 + jN;
        if (-4611686018426L > j13 || j13 >= 4611686018427L) {
            return c.i(g.h(j13, -4611686018427387903L, 4611686018427387903L));
        }
        return c.k(c.m(j13) + (j12 - c.m(jN)));
    }

    private static final void b(long j10, StringBuilder sb, int i10, int i11, int i12, String str, boolean z10) {
        sb.append(i10);
        if (i11 != 0) {
            sb.append('.');
            String strM0 = kotlin.text.f.m0(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strM0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strM0.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb.append((CharSequence) strM0, 0, ((i13 + 3) / 3) * 3);
                k.e(sb, "append(...)");
            } else {
                sb.append((CharSequence) strM0, 0, i15);
                k.e(sb, "append(...)");
            }
        }
        sb.append(str);
    }

    public static final /* synthetic */ a c(long j10) {
        return new a(j10);
    }

    public static int g(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return k.h(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return B(j10) ? -i10 : i10;
    }

    public static long h(long j10) {
        if (!b.a()) {
            return j10;
        }
        if (z(j10)) {
            long jV = v(j10);
            if (-4611686018426999999L <= jV && jV < 4611686018427000000L) {
                return j10;
            }
            throw new AssertionError(v(j10) + " ns is out of nanoseconds range");
        }
        long jV2 = v(j10);
        if (-4611686018427387903L > jV2 || jV2 >= 4611686018427387904L) {
            throw new AssertionError(v(j10) + " ms is out of milliseconds range");
        }
        long jV3 = v(j10);
        if (-4611686018426L > jV3 || jV3 >= 4611686018427L) {
            return j10;
        }
        throw new AssertionError(v(j10) + " ms is denormalized");
    }

    public static boolean i(long j10, Object obj) {
        return (obj instanceof a) && j10 == ((a) obj).H();
    }

    public static final long j(long j10) {
        return B(j10) ? G(j10) : j10;
    }

    public static final int k(long j10) {
        if (A(j10)) {
            return 0;
        }
        return (int) (m(j10) % ((long) 24));
    }

    public static final long l(long j10) {
        return E(j10, DurationUnit.DAYS);
    }

    public static final long m(long j10) {
        return E(j10, DurationUnit.HOURS);
    }

    public static final long n(long j10) {
        return (y(j10) && x(j10)) ? v(j10) : E(j10, DurationUnit.MILLISECONDS);
    }

    public static final long o(long j10) {
        return E(j10, DurationUnit.MINUTES);
    }

    public static final long q(long j10) {
        return E(j10, DurationUnit.SECONDS);
    }

    public static final int r(long j10) {
        if (A(j10)) {
            return 0;
        }
        return (int) (o(j10) % ((long) 60));
    }

    public static final int s(long j10) {
        if (A(j10)) {
            return 0;
        }
        return (int) (y(j10) ? c.m(v(j10) % ((long) 1000)) : v(j10) % ((long) 1000000000));
    }

    public static final int t(long j10) {
        if (A(j10)) {
            return 0;
        }
        return (int) (q(j10) % ((long) 60));
    }

    private static final DurationUnit u(long j10) {
        return z(j10) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    private static final long v(long j10) {
        return j10 >> 1;
    }

    public static int w(long j10) {
        return Long.hashCode(j10);
    }

    public static final boolean x(long j10) {
        return !A(j10);
    }

    private static final boolean y(long j10) {
        return (((int) j10) & 1) == 1;
    }

    private static final boolean z(long j10) {
        return (((int) j10) & 1) == 0;
    }

    public final /* synthetic */ long H() {
        return this.f17754a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return d(((a) obj).H());
    }

    public int d(long j10) {
        return g(this.f17754a, j10);
    }

    public boolean equals(Object obj) {
        return i(this.f17754a, obj);
    }

    public int hashCode() {
        return w(this.f17754a);
    }

    public String toString() {
        return F(this.f17754a);
    }
}
