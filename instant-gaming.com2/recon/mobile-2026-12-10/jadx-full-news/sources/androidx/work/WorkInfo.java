package androidx.work;

import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class WorkInfo {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f5418m = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f5419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final State f5420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f5421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f5422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f5423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f5425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f5426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f5427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f5428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f5429k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f5430l;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum State {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;


        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final /* synthetic */ f8.a f5438l = kotlin.enums.a.a(a());

        public final boolean b() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f5439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f5440b;

        public b(long j10, long j11) {
            this.f5439a = j10;
            this.f5440b = j11;
        }

        public final long a() {
            return this.f5440b;
        }

        public final long b() {
            return this.f5439a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && kotlin.jvm.internal.k.a(b.class, obj.getClass())) {
                b bVar = (b) obj;
                if (bVar.f5439a == this.f5439a && bVar.f5440b == this.f5440b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (Long.hashCode(this.f5439a) * 31) + Long.hashCode(this.f5440b);
        }

        public String toString() {
            return "PeriodicityInfo{repeatIntervalMillis=" + this.f5439a + ", flexIntervalMillis=" + this.f5440b + '}';
        }
    }

    public WorkInfo(UUID id, State state, Set tags, f outputData, f progress, int i10, int i11, d constraints, long j10, b bVar, long j11, int i12) {
        kotlin.jvm.internal.k.f(id, "id");
        kotlin.jvm.internal.k.f(state, "state");
        kotlin.jvm.internal.k.f(tags, "tags");
        kotlin.jvm.internal.k.f(outputData, "outputData");
        kotlin.jvm.internal.k.f(progress, "progress");
        kotlin.jvm.internal.k.f(constraints, "constraints");
        this.f5419a = id;
        this.f5420b = state;
        this.f5421c = tags;
        this.f5422d = outputData;
        this.f5423e = progress;
        this.f5424f = i10;
        this.f5425g = i11;
        this.f5426h = constraints;
        this.f5427i = j10;
        this.f5428j = bVar;
        this.f5429k = j11;
        this.f5430l = i12;
    }

    public final d a() {
        return this.f5426h;
    }

    public final int b() {
        return this.f5425g;
    }

    public final UUID c() {
        return this.f5419a;
    }

    public final long d() {
        return this.f5427i;
    }

    public final long e() {
        return this.f5429k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.k.a(WorkInfo.class, obj.getClass())) {
            return false;
        }
        WorkInfo workInfo = (WorkInfo) obj;
        if (this.f5424f == workInfo.f5424f && this.f5425g == workInfo.f5425g && kotlin.jvm.internal.k.a(this.f5419a, workInfo.f5419a) && this.f5420b == workInfo.f5420b && kotlin.jvm.internal.k.a(this.f5422d, workInfo.f5422d) && kotlin.jvm.internal.k.a(this.f5426h, workInfo.f5426h) && this.f5427i == workInfo.f5427i && kotlin.jvm.internal.k.a(this.f5428j, workInfo.f5428j) && this.f5429k == workInfo.f5429k && this.f5430l == workInfo.f5430l && kotlin.jvm.internal.k.a(this.f5421c, workInfo.f5421c)) {
            return kotlin.jvm.internal.k.a(this.f5423e, workInfo.f5423e);
        }
        return false;
    }

    public final f f() {
        return this.f5422d;
    }

    public final b g() {
        return this.f5428j;
    }

    public final f h() {
        return this.f5423e;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.f5419a.hashCode() * 31) + this.f5420b.hashCode()) * 31) + this.f5422d.hashCode()) * 31) + this.f5421c.hashCode()) * 31) + this.f5423e.hashCode()) * 31) + this.f5424f) * 31) + this.f5425g) * 31) + this.f5426h.hashCode()) * 31) + Long.hashCode(this.f5427i)) * 31;
        b bVar = this.f5428j;
        return ((((iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31) + Long.hashCode(this.f5429k)) * 31) + Integer.hashCode(this.f5430l);
    }

    public final int i() {
        return this.f5424f;
    }

    public final State j() {
        return this.f5420b;
    }

    public final int k() {
        return this.f5430l;
    }

    public final Set l() {
        return this.f5421c;
    }

    public String toString() {
        return "WorkInfo{id='" + this.f5419a + "', state=" + this.f5420b + ", outputData=" + this.f5422d + ", tags=" + this.f5421c + ", progress=" + this.f5423e + ", runAttemptCount=" + this.f5424f + ", generation=" + this.f5425g + ", constraints=" + this.f5426h + ", initialDelayMillis=" + this.f5427i + ", periodicityInfo=" + this.f5428j + ", nextScheduleTimeMillis=" + this.f5429k + "}, stopReason=" + this.f5430l;
    }
}
