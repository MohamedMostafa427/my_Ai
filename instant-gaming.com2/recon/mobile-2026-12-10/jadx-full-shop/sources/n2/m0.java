package n2;

import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.OverwritingInputMerger;
import androidx.work.WorkInfo;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {
    private static final String A;
    public static final q.a B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a f15722z = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WorkInfo.State f15724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f15725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f15726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.f f15727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.work.f f15728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f15729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f15730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f15731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.work.d f15732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15733k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public BackoffPolicy f15734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f15735m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f15736n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f15737o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f15738p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f15739q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public OutOfQuotaPolicy f15740r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f15741s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f15742t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f15743u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f15744v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f15745w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f15746x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Boolean f15747y;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final long a(boolean z10, int i10, BackoffPolicy backoffPolicy, long j10, long j11, int i11, boolean z11, long j12, long j13, long j14, long j15) {
            kotlin.jvm.internal.j.f(backoffPolicy, "backoffPolicy");
            if (j15 != Long.MAX_VALUE && z11) {
                return i11 == 0 ? j15 : r8.g.c(j15, 900000 + j11);
            }
            if (z10) {
                return r8.g.e(backoffPolicy == BackoffPolicy.LINEAR ? j10 * ((long) i10) : (long) Math.scalb(j10, i10 - 1), 18000000L) + j11;
            }
            if (z11) {
                long j16 = i11 == 0 ? j11 + j12 : j11 + j14;
                return (j13 == j14 || i11 != 0) ? j16 : j16 + (j14 - j13);
            }
            if (j11 == -1) {
                return Long.MAX_VALUE;
            }
            return j11 + j12;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f15748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WorkInfo.State f15749b;

        public b(String id, WorkInfo.State state) {
            kotlin.jvm.internal.j.f(id, "id");
            kotlin.jvm.internal.j.f(state, "state");
            this.f15748a = id;
            this.f15749b = state;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.j.a(this.f15748a, bVar.f15748a) && this.f15749b == bVar.f15749b;
        }

        public int hashCode() {
            return (this.f15748a.hashCode() * 31) + this.f15749b.hashCode();
        }

        public String toString() {
            return "IdAndState(id=" + this.f15748a + ", state=" + this.f15749b + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f15750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WorkInfo.State f15751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.work.f f15752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f15753d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f15754e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f15755f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final androidx.work.d f15756g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f15757h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private BackoffPolicy f15758i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f15759j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f15760k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f15761l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f15762m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final long f15763n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final int f15764o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final List f15765p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List f15766q;

        public c(String id, WorkInfo.State state, androidx.work.f output, long j10, long j11, long j12, androidx.work.d constraints, int i10, BackoffPolicy backoffPolicy, long j13, long j14, int i11, int i12, long j15, int i13, List tags, List progress) {
            kotlin.jvm.internal.j.f(id, "id");
            kotlin.jvm.internal.j.f(state, "state");
            kotlin.jvm.internal.j.f(output, "output");
            kotlin.jvm.internal.j.f(constraints, "constraints");
            kotlin.jvm.internal.j.f(backoffPolicy, "backoffPolicy");
            kotlin.jvm.internal.j.f(tags, "tags");
            kotlin.jvm.internal.j.f(progress, "progress");
            this.f15750a = id;
            this.f15751b = state;
            this.f15752c = output;
            this.f15753d = j10;
            this.f15754e = j11;
            this.f15755f = j12;
            this.f15756g = constraints;
            this.f15757h = i10;
            this.f15758i = backoffPolicy;
            this.f15759j = j13;
            this.f15760k = j14;
            this.f15761l = i11;
            this.f15762m = i12;
            this.f15763n = j15;
            this.f15764o = i13;
            this.f15765p = tags;
            this.f15766q = progress;
        }

        private final long a() {
            if (this.f15751b == WorkInfo.State.ENQUEUED) {
                return m0.f15722z.a(c(), this.f15757h, this.f15758i, this.f15759j, this.f15760k, this.f15761l, d(), this.f15753d, this.f15755f, this.f15754e, this.f15763n);
            }
            return Long.MAX_VALUE;
        }

        private final WorkInfo.b b() {
            long j10 = this.f15754e;
            if (j10 != 0) {
                return new WorkInfo.b(j10, this.f15755f);
            }
            return null;
        }

        public final boolean c() {
            return this.f15751b == WorkInfo.State.ENQUEUED && this.f15757h > 0;
        }

        public final boolean d() {
            return this.f15754e != 0;
        }

        public final WorkInfo e() {
            androidx.work.f fVar = !this.f15766q.isEmpty() ? (androidx.work.f) this.f15766q.get(0) : androidx.work.f.f5526c;
            UUID uuidFromString = UUID.fromString(this.f15750a);
            kotlin.jvm.internal.j.e(uuidFromString, "fromString(...)");
            return new WorkInfo(uuidFromString, this.f15751b, new HashSet(this.f15765p), this.f15752c, fVar, this.f15757h, this.f15762m, this.f15756g, this.f15753d, b(), a(), this.f15764o);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.j.a(this.f15750a, cVar.f15750a) && this.f15751b == cVar.f15751b && kotlin.jvm.internal.j.a(this.f15752c, cVar.f15752c) && this.f15753d == cVar.f15753d && this.f15754e == cVar.f15754e && this.f15755f == cVar.f15755f && kotlin.jvm.internal.j.a(this.f15756g, cVar.f15756g) && this.f15757h == cVar.f15757h && this.f15758i == cVar.f15758i && this.f15759j == cVar.f15759j && this.f15760k == cVar.f15760k && this.f15761l == cVar.f15761l && this.f15762m == cVar.f15762m && this.f15763n == cVar.f15763n && this.f15764o == cVar.f15764o && kotlin.jvm.internal.j.a(this.f15765p, cVar.f15765p) && kotlin.jvm.internal.j.a(this.f15766q, cVar.f15766q);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((this.f15750a.hashCode() * 31) + this.f15751b.hashCode()) * 31) + this.f15752c.hashCode()) * 31) + Long.hashCode(this.f15753d)) * 31) + Long.hashCode(this.f15754e)) * 31) + Long.hashCode(this.f15755f)) * 31) + this.f15756g.hashCode()) * 31) + Integer.hashCode(this.f15757h)) * 31) + this.f15758i.hashCode()) * 31) + Long.hashCode(this.f15759j)) * 31) + Long.hashCode(this.f15760k)) * 31) + Integer.hashCode(this.f15761l)) * 31) + Integer.hashCode(this.f15762m)) * 31) + Long.hashCode(this.f15763n)) * 31) + Integer.hashCode(this.f15764o)) * 31) + this.f15765p.hashCode()) * 31) + this.f15766q.hashCode();
        }

        public String toString() {
            return "WorkInfoPojo(id=" + this.f15750a + ", state=" + this.f15751b + ", output=" + this.f15752c + ", initialDelay=" + this.f15753d + ", intervalDuration=" + this.f15754e + ", flexDuration=" + this.f15755f + ", constraints=" + this.f15756g + ", runAttemptCount=" + this.f15757h + ", backoffPolicy=" + this.f15758i + ", backoffDelayDuration=" + this.f15759j + ", lastEnqueueTime=" + this.f15760k + ", periodCount=" + this.f15761l + ", generation=" + this.f15762m + ", nextScheduleTimeOverride=" + this.f15763n + ", stopReason=" + this.f15764o + ", tags=" + this.f15765p + ", progress=" + this.f15766q + ')';
        }
    }

    static {
        String strI = androidx.work.t.i("WorkSpec");
        kotlin.jvm.internal.j.e(strI, "tagWithPrefix(...)");
        A = strI;
        B = new q.a() { // from class: n2.l0
            @Override // q.a
            public final Object apply(Object obj) {
                return m0.b((List) obj);
            }
        };
    }

    public m0(String id, WorkInfo.State state, String workerClassName, String inputMergerClassName, androidx.work.f input, androidx.work.f output, long j10, long j11, long j12, androidx.work.d constraints, int i10, BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str, Boolean bool) {
        kotlin.jvm.internal.j.f(id, "id");
        kotlin.jvm.internal.j.f(state, "state");
        kotlin.jvm.internal.j.f(workerClassName, "workerClassName");
        kotlin.jvm.internal.j.f(inputMergerClassName, "inputMergerClassName");
        kotlin.jvm.internal.j.f(input, "input");
        kotlin.jvm.internal.j.f(output, "output");
        kotlin.jvm.internal.j.f(constraints, "constraints");
        kotlin.jvm.internal.j.f(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.j.f(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f15723a = id;
        this.f15724b = state;
        this.f15725c = workerClassName;
        this.f15726d = inputMergerClassName;
        this.f15727e = input;
        this.f15728f = output;
        this.f15729g = j10;
        this.f15730h = j11;
        this.f15731i = j12;
        this.f15732j = constraints;
        this.f15733k = i10;
        this.f15734l = backoffPolicy;
        this.f15735m = j13;
        this.f15736n = j14;
        this.f15737o = j15;
        this.f15738p = j16;
        this.f15739q = z10;
        this.f15740r = outOfQuotaPolicy;
        this.f15741s = i11;
        this.f15742t = i12;
        this.f15743u = j17;
        this.f15744v = i13;
        this.f15745w = i14;
        this.f15746x = str;
        this.f15747y = bool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.k.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((c) it.next()).e());
        }
        return arrayList;
    }

    public static /* synthetic */ m0 e(m0 m0Var, String str, WorkInfo.State state, String str2, String str3, androidx.work.f fVar, androidx.work.f fVar2, long j10, long j11, long j12, androidx.work.d dVar, int i10, BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str4, Boolean bool, int i15, Object obj) {
        Boolean bool2;
        String str5;
        String str6 = (i15 & 1) != 0 ? m0Var.f15723a : str;
        WorkInfo.State state2 = (i15 & 2) != 0 ? m0Var.f15724b : state;
        String str7 = (i15 & 4) != 0 ? m0Var.f15725c : str2;
        String str8 = (i15 & 8) != 0 ? m0Var.f15726d : str3;
        androidx.work.f fVar3 = (i15 & 16) != 0 ? m0Var.f15727e : fVar;
        androidx.work.f fVar4 = (i15 & 32) != 0 ? m0Var.f15728f : fVar2;
        long j18 = (i15 & 64) != 0 ? m0Var.f15729g : j10;
        long j19 = (i15 & 128) != 0 ? m0Var.f15730h : j11;
        long j20 = (i15 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? m0Var.f15731i : j12;
        androidx.work.d dVar2 = (i15 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? m0Var.f15732j : dVar;
        int i16 = (i15 & 1024) != 0 ? m0Var.f15733k : i10;
        String str9 = str6;
        BackoffPolicy backoffPolicy2 = (i15 & 2048) != 0 ? m0Var.f15734l : backoffPolicy;
        WorkInfo.State state3 = state2;
        long j21 = (i15 & BlockstoreClient.MAX_SIZE) != 0 ? m0Var.f15735m : j13;
        long j22 = (i15 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? m0Var.f15736n : j14;
        long j23 = (i15 & 16384) != 0 ? m0Var.f15737o : j15;
        long j24 = (i15 & 32768) != 0 ? m0Var.f15738p : j16;
        boolean z11 = (i15 & 65536) != 0 ? m0Var.f15739q : z10;
        long j25 = j24;
        OutOfQuotaPolicy outOfQuotaPolicy2 = (i15 & 131072) != 0 ? m0Var.f15740r : outOfQuotaPolicy;
        int i17 = (i15 & 262144) != 0 ? m0Var.f15741s : i11;
        OutOfQuotaPolicy outOfQuotaPolicy3 = outOfQuotaPolicy2;
        int i18 = (i15 & 524288) != 0 ? m0Var.f15742t : i12;
        int i19 = i17;
        long j26 = (i15 & 1048576) != 0 ? m0Var.f15743u : j17;
        int i20 = (i15 & 2097152) != 0 ? m0Var.f15744v : i13;
        int i21 = (i15 & 4194304) != 0 ? m0Var.f15745w : i14;
        int i22 = i20;
        String str10 = (i15 & 8388608) != 0 ? m0Var.f15746x : str4;
        if ((i15 & 16777216) != 0) {
            str5 = str10;
            bool2 = m0Var.f15747y;
        } else {
            bool2 = bool;
            str5 = str10;
        }
        return m0Var.d(str9, state3, str7, str8, fVar3, fVar4, j18, j19, j20, dVar2, i16, backoffPolicy2, j21, j22, j23, j25, z11, outOfQuotaPolicy3, i19, i18, j26, i22, i21, str5, bool2);
    }

    public final long c() {
        return f15722z.a(n(), this.f15733k, this.f15734l, this.f15735m, this.f15736n, this.f15741s, o(), this.f15729g, this.f15731i, this.f15730h, this.f15743u);
    }

    public final m0 d(String id, WorkInfo.State state, String workerClassName, String inputMergerClassName, androidx.work.f input, androidx.work.f output, long j10, long j11, long j12, androidx.work.d constraints, int i10, BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str, Boolean bool) {
        kotlin.jvm.internal.j.f(id, "id");
        kotlin.jvm.internal.j.f(state, "state");
        kotlin.jvm.internal.j.f(workerClassName, "workerClassName");
        kotlin.jvm.internal.j.f(inputMergerClassName, "inputMergerClassName");
        kotlin.jvm.internal.j.f(input, "input");
        kotlin.jvm.internal.j.f(output, "output");
        kotlin.jvm.internal.j.f(constraints, "constraints");
        kotlin.jvm.internal.j.f(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.j.f(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new m0(id, state, workerClassName, inputMergerClassName, input, output, j10, j11, j12, constraints, i10, backoffPolicy, j13, j14, j15, j16, z10, outOfQuotaPolicy, i11, i12, j17, i13, i14, str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return kotlin.jvm.internal.j.a(this.f15723a, m0Var.f15723a) && this.f15724b == m0Var.f15724b && kotlin.jvm.internal.j.a(this.f15725c, m0Var.f15725c) && kotlin.jvm.internal.j.a(this.f15726d, m0Var.f15726d) && kotlin.jvm.internal.j.a(this.f15727e, m0Var.f15727e) && kotlin.jvm.internal.j.a(this.f15728f, m0Var.f15728f) && this.f15729g == m0Var.f15729g && this.f15730h == m0Var.f15730h && this.f15731i == m0Var.f15731i && kotlin.jvm.internal.j.a(this.f15732j, m0Var.f15732j) && this.f15733k == m0Var.f15733k && this.f15734l == m0Var.f15734l && this.f15735m == m0Var.f15735m && this.f15736n == m0Var.f15736n && this.f15737o == m0Var.f15737o && this.f15738p == m0Var.f15738p && this.f15739q == m0Var.f15739q && this.f15740r == m0Var.f15740r && this.f15741s == m0Var.f15741s && this.f15742t == m0Var.f15742t && this.f15743u == m0Var.f15743u && this.f15744v == m0Var.f15744v && this.f15745w == m0Var.f15745w && kotlin.jvm.internal.j.a(this.f15746x, m0Var.f15746x) && kotlin.jvm.internal.j.a(this.f15747y, m0Var.f15747y);
    }

    public final Boolean f() {
        return this.f15747y;
    }

    public final int g() {
        return this.f15742t;
    }

    public final long h() {
        return this.f15743u;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((this.f15723a.hashCode() * 31) + this.f15724b.hashCode()) * 31) + this.f15725c.hashCode()) * 31) + this.f15726d.hashCode()) * 31) + this.f15727e.hashCode()) * 31) + this.f15728f.hashCode()) * 31) + Long.hashCode(this.f15729g)) * 31) + Long.hashCode(this.f15730h)) * 31) + Long.hashCode(this.f15731i)) * 31) + this.f15732j.hashCode()) * 31) + Integer.hashCode(this.f15733k)) * 31) + this.f15734l.hashCode()) * 31) + Long.hashCode(this.f15735m)) * 31) + Long.hashCode(this.f15736n)) * 31) + Long.hashCode(this.f15737o)) * 31) + Long.hashCode(this.f15738p)) * 31) + Boolean.hashCode(this.f15739q)) * 31) + this.f15740r.hashCode()) * 31) + Integer.hashCode(this.f15741s)) * 31) + Integer.hashCode(this.f15742t)) * 31) + Long.hashCode(this.f15743u)) * 31) + Integer.hashCode(this.f15744v)) * 31) + Integer.hashCode(this.f15745w)) * 31;
        String str = this.f15746x;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f15747y;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final int i() {
        return this.f15744v;
    }

    public final int j() {
        return this.f15741s;
    }

    public final int k() {
        return this.f15745w;
    }

    public final String l() {
        return this.f15746x;
    }

    public final boolean m() {
        return !kotlin.jvm.internal.j.a(androidx.work.d.f5504k, this.f15732j);
    }

    public final boolean n() {
        return this.f15724b == WorkInfo.State.ENQUEUED && this.f15733k > 0;
    }

    public final boolean o() {
        return this.f15730h != 0;
    }

    public final void p(long j10) {
        this.f15743u = j10;
    }

    public final void q(int i10) {
        this.f15744v = i10;
    }

    public final void r(String str) {
        this.f15746x = str;
    }

    public String toString() {
        return "{WorkSpec: " + this.f15723a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ m0(String str, WorkInfo.State state, String str2, String str3, androidx.work.f fVar, androidx.work.f fVar2, long j10, long j11, long j12, androidx.work.d dVar, int i10, BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str4, Boolean bool, int i15, kotlin.jvm.internal.f fVar3) {
        String str5;
        WorkInfo.State state2 = (i15 & 2) != 0 ? WorkInfo.State.ENQUEUED : state;
        if ((i15 & 8) != 0) {
            String name = OverwritingInputMerger.class.getName();
            kotlin.jvm.internal.j.e(name, "getName(...)");
            str5 = name;
        } else {
            str5 = str3;
        }
        this(str, state2, str2, str5, (i15 & 16) != 0 ? androidx.work.f.f5526c : fVar, (i15 & 32) != 0 ? androidx.work.f.f5526c : fVar2, (i15 & 64) != 0 ? 0L : j10, (i15 & 128) != 0 ? 0L : j11, (i15 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? 0L : j12, (i15 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? androidx.work.d.f5504k : dVar, (i15 & 1024) != 0 ? 0 : i10, (i15 & 2048) != 0 ? BackoffPolicy.EXPONENTIAL : backoffPolicy, (i15 & BlockstoreClient.MAX_SIZE) != 0 ? 30000L : j13, (i15 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? -1L : j14, (i15 & 16384) == 0 ? j15 : 0L, (32768 & i15) != 0 ? -1L : j16, (65536 & i15) != 0 ? false : z10, (131072 & i15) != 0 ? OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST : outOfQuotaPolicy, (262144 & i15) != 0 ? 0 : i11, (524288 & i15) != 0 ? 0 : i12, (1048576 & i15) != 0 ? Long.MAX_VALUE : j17, (2097152 & i15) != 0 ? 0 : i13, (4194304 & i15) != 0 ? -256 : i14, (8388608 & i15) != 0 ? null : str4, (i15 & 16777216) != 0 ? Boolean.FALSE : bool);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m0(String id, String workerClassName_) {
        this(id, null, workerClassName_, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554426, null);
        kotlin.jvm.internal.j.f(id, "id");
        kotlin.jvm.internal.j.f(workerClassName_, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m0(String newId, m0 other) {
        this(newId, other.f15724b, other.f15725c, other.f15726d, new androidx.work.f(other.f15727e), new androidx.work.f(other.f15728f), other.f15729g, other.f15730h, other.f15731i, new androidx.work.d(other.f15732j), other.f15733k, other.f15734l, other.f15735m, other.f15736n, other.f15737o, other.f15738p, other.f15739q, other.f15740r, other.f15741s, 0, other.f15743u, other.f15744v, other.f15745w, other.f15746x, other.f15747y, 524288, null);
        kotlin.jvm.internal.j.f(newId, "newId");
        kotlin.jvm.internal.j.f(other, "other");
    }
}
