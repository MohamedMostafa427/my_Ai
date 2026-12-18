package v8;

import kotlin.jvm.internal.k;
import kotlin.time.DurationUnit;
import r8.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long h(long j10, int i10) {
        return a.h((j10 << 1) + ((long) i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(long j10) {
        return a.h((j10 << 1) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j10) {
        return (-4611686018426L > j10 || j10 >= 4611686018427L) ? i(g.h(j10, -4611686018427387903L, 4611686018427387903L)) : k(m(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(long j10) {
        return a.h(j10 << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(long j10) {
        return (-4611686018426999999L > j10 || j10 >= 4611686018427000000L) ? i(n(j10)) : k(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long m(long j10) {
        return j10 * ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(long j10) {
        return j10 / ((long) 1000000);
    }

    public static final long o(int i10, DurationUnit unit) {
        k.f(unit, "unit");
        return unit.compareTo(DurationUnit.SECONDS) <= 0 ? k(d.b(i10, unit, DurationUnit.NANOSECONDS)) : p(i10, unit);
    }

    public static final long p(long j10, DurationUnit unit) {
        k.f(unit, "unit");
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        long jB = d.b(4611686018426999999L, durationUnit, unit);
        return ((-jB) > j10 || j10 > jB) ? i(g.h(d.a(j10, unit, DurationUnit.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : k(d.b(j10, unit, durationUnit));
    }
}
