package androidx.work;

import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkInfo {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f5413m = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f5414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final State f5415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f5416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f5417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f5418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f5420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f5421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f5422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f5423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f5424k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f5425l;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum State {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;


        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final /* synthetic */ f8.a f5433l = kotlin.enums.a.a(a());

        public final boolean b() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f5434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f5435b;

        public b(long j10, long j11) {
            this.f5434a = j10;
            this.f5435b = j11;
        }

        public final long a() {
            return this.f5435b;
        }

        public final long b() {
            return this.f5434a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && kotlin.jvm.internal.j.a(b.class, obj.getClass())) {
                b bVar = (b) obj;
                if (bVar.f5434a == this.f5434a && bVar.f5435b == this.f5435b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (Long.hashCode(this.f5434a) * 31) + Long.hashCode(this.f5435b);
        }

        public String toString() {
            return "PeriodicityInfo{repeatIntervalMillis=" + this.f5434a + ", flexIntervalMillis=" + this.f5435b + '}';
        }
    }

    public WorkInfo(UUID id, State state, Set tags, f outputData, f progress, int i10, int i11, d constraints, long j10, b bVar, long j11, int i12) {
        kotlin.jvm.internal.j.f(id, "id");
        kotlin.jvm.internal.j.f(state, "state");
        kotlin.jvm.internal.j.f(tags, "tags");
        kotlin.jvm.internal.j.f(outputData, "outputData");
        kotlin.jvm.internal.j.f(progress, "progress");
        kotlin.jvm.internal.j.f(constraints, "constraints");
        this.f5414a = id;
        this.f5415b = state;
        this.f5416c = tags;
        this.f5417d = outputData;
        this.f5418e = progress;
        this.f5419f = i10;
        this.f5420g = i11;
        this.f5421h = constraints;
        this.f5422i = j10;
        this.f5423j = bVar;
        this.f5424k = j11;
        this.f5425l = i12;
    }

    public final d a() {
        return this.f5421h;
    }

    public final int b() {
        return this.f5420g;
    }

    public final UUID c() {
        return this.f5414a;
    }

    public final long d() {
        return this.f5422i;
    }

    public final long e() {
        return this.f5424k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.j.a(WorkInfo.class, obj.getClass())) {
            return false;
        }
        WorkInfo workInfo = (WorkInfo) obj;
        if (this.f5419f == workInfo.f5419f && this.f5420g == workInfo.f5420g && kotlin.jvm.internal.j.a(this.f5414a, workInfo.f5414a) && this.f5415b == workInfo.f5415b && kotlin.jvm.internal.j.a(this.f5417d, workInfo.f5417d) && kotlin.jvm.internal.j.a(this.f5421h, workInfo.f5421h) && this.f5422i == workInfo.f5422i && kotlin.jvm.internal.j.a(this.f5423j, workInfo.f5423j) && this.f5424k == workInfo.f5424k && this.f5425l == workInfo.f5425l && kotlin.jvm.internal.j.a(this.f5416c, workInfo.f5416c)) {
            return kotlin.jvm.internal.j.a(this.f5418e, workInfo.f5418e);
        }
        return false;
    }

    public final f f() {
        return this.f5417d;
    }

    public final b g() {
        return this.f5423j;
    }

    public final f h() {
        return this.f5418e;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.f5414a.hashCode() * 31) + this.f5415b.hashCode()) * 31) + this.f5417d.hashCode()) * 31) + this.f5416c.hashCode()) * 31) + this.f5418e.hashCode()) * 31) + this.f5419f) * 31) + this.f5420g) * 31) + this.f5421h.hashCode()) * 31) + Long.hashCode(this.f5422i)) * 31;
        b bVar = this.f5423j;
        return ((((iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31) + Long.hashCode(this.f5424k)) * 31) + Integer.hashCode(this.f5425l);
    }

    public final int i() {
        return this.f5419f;
    }

    public final State j() {
        return this.f5415b;
    }

    public final int k() {
        return this.f5425l;
    }

    public final Set l() {
        return this.f5416c;
    }

    public String toString() {
        return "WorkInfo{id='" + this.f5414a + "', state=" + this.f5415b + ", outputData=" + this.f5417d + ", tags=" + this.f5416c + ", progress=" + this.f5418e + ", runAttemptCount=" + this.f5419f + ", generation=" + this.f5420g + ", constraints=" + this.f5421h + ", initialDelayMillis=" + this.f5422i + ", periodicityInfo=" + this.f5423j + ", nextScheduleTimeMillis=" + this.f5424k + "}, stopReason=" + this.f5425l;
    }
}
