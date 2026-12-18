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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {
    private static final String A;
    public static final q.a B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a f15706z = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WorkInfo.State f15708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f15709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f15710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.f f15711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.work.f f15712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f15713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f15714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f15715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.work.d f15716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public BackoffPolicy f15718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f15719m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f15720n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f15721o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f15722p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f15723q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public OutOfQuotaPolicy f15724r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f15725s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f15726t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f15727u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f15728v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f15729w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f15730x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Boolean f15731y;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final long a(boolean z10, int i10, BackoffPolicy backoffPolicy, long j10, long j11, int i11, boolean z11, long j12, long j13, long j14, long j15) {
            kotlin.jvm.internal.k.f(backoffPolicy, "backoffPolicy");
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f15732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WorkInfo.State f15733b;

        public b(String id, WorkInfo.State state) {
            kotlin.jvm.internal.k.f(id, "id");
            kotlin.jvm.internal.k.f(state, "state");
            this.f15732a = id;
            this.f15733b = state;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.k.a(this.f15732a, bVar.f15732a) && this.f15733b == bVar.f15733b;
        }

        public int hashCode() {
            return (this.f15732a.hashCode() * 31) + this.f15733b.hashCode();
        }

        public String toString() {
            return "IdAndState(id=" + this.f15732a + ", state=" + this.f15733b + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f15734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WorkInfo.State f15735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.work.f f15736c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f15737d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f15738e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f15739f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final androidx.work.d f15740g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f15741h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private BackoffPolicy f15742i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f15743j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f15744k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f15745l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f15746m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final long f15747n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final int f15748o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final List f15749p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List f15750q;

        public c(String id, WorkInfo.State state, androidx.work.f output, long j10, long j11, long j12, androidx.work.d constraints, int i10, BackoffPolicy backoffPolicy, long j13, long j14, int i11, int i12, long j15, int i13, List tags, List progress) {
            kotlin.jvm.internal.k.f(id, "id");
            kotlin.jvm.internal.k.f(state, "state");
            kotlin.jvm.internal.k.f(output, "output");
            kotlin.jvm.internal.k.f(constraints, "constraints");
            kotlin.jvm.internal.k.f(backoffPolicy, "backoffPolicy");
            kotlin.jvm.internal.k.f(tags, "tags");
            kotlin.jvm.internal.k.f(progress, "progress");
            this.f15734a = id;
            this.f15735b = state;
            this.f15736c = output;
            this.f15737d = j10;
            this.f15738e = j11;
            this.f15739f = j12;
            this.f15740g = constraints;
            this.f15741h = i10;
            this.f15742i = backoffPolicy;
            this.f15743j = j13;
            this.f15744k = j14;
            this.f15745l = i11;
            this.f15746m = i12;
            this.f15747n = j15;
            this.f15748o = i13;
            this.f15749p = tags;
            this.f15750q = progress;
        }

        private final long a() {
            if (this.f15735b == WorkInfo.State.ENQUEUED) {
                return m0.f15706z.a(c(), this.f15741h, this.f15742i, this.f15743j, this.f15744k, this.f15745l, d(), this.f15737d, this.f15739f, this.f15738e, this.f15747n);
            }
            return Long.MAX_VALUE;
        }

        private final WorkInfo.b b() {
            long j10 = this.f15738e;
            if (j10 != 0) {
                return new WorkInfo.b(j10, this.f15739f);
            }
            return null;
        }

        public final boolean c() {
            return this.f15735b == WorkInfo.State.ENQUEUED && this.f15741h > 0;
        }

        public final boolean d() {
            return this.f15738e != 0;
        }

        public final WorkInfo e() {
            androidx.work.f fVar = !this.f15750q.isEmpty() ? (androidx.work.f) this.f15750q.get(0) : androidx.work.f.f5531c;
            UUID uuidFromString = UUID.fromString(this.f15734a);
            kotlin.jvm.internal.k.e(uuidFromString, "fromString(...)");
            return new WorkInfo(uuidFromString, this.f15735b, new HashSet(this.f15749p), this.f15736c, fVar, this.f15741h, this.f15746m, this.f15740g, this.f15737d, b(), a(), this.f15748o);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.k.a(this.f15734a, cVar.f15734a) && this.f15735b == cVar.f15735b && kotlin.jvm.internal.k.a(this.f15736c, cVar.f15736c) && this.f15737d == cVar.f15737d && this.f15738e == cVar.f15738e && this.f15739f == cVar.f15739f && kotlin.jvm.internal.k.a(this.f15740g, cVar.f15740g) && this.f15741h == cVar.f15741h && this.f15742i == cVar.f15742i && this.f15743j == cVar.f15743j && this.f15744k == cVar.f15744k && this.f15745l == cVar.f15745l && this.f15746m == cVar.f15746m && this.f15747n == cVar.f15747n && this.f15748o == cVar.f15748o && kotlin.jvm.internal.k.a(this.f15749p, cVar.f15749p) && kotlin.jvm.internal.k.a(this.f15750q, cVar.f15750q);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((this.f15734a.hashCode() * 31) + this.f15735b.hashCode()) * 31) + this.f15736c.hashCode()) * 31) + Long.hashCode(this.f15737d)) * 31) + Long.hashCode(this.f15738e)) * 31) + Long.hashCode(this.f15739f)) * 31) + this.f15740g.hashCode()) * 31) + Integer.hashCode(this.f15741h)) * 31) + this.f15742i.hashCode()) * 31) + Long.hashCode(this.f15743j)) * 31) + Long.hashCode(this.f15744k)) * 31) + Integer.hashCode(this.f15745l)) * 31) + Integer.hashCode(this.f15746m)) * 31) + Long.hashCode(this.f15747n)) * 31) + Integer.hashCode(this.f15748o)) * 31) + this.f15749p.hashCode()) * 31) + this.f15750q.hashCode();
        }

        public String toString() {
            return "WorkInfoPojo(id=" + this.f15734a + ", state=" + this.f15735b + ", output=" + this.f15736c + ", initialDelay=" + this.f15737d + ", intervalDuration=" + this.f15738e + ", flexDuration=" + this.f15739f + ", constraints=" + this.f15740g + ", runAttemptCount=" + this.f15741h + ", backoffPolicy=" + this.f15742i + ", backoffDelayDuration=" + this.f15743j + ", lastEnqueueTime=" + this.f15744k + ", periodCount=" + this.f15745l + ", generation=" + this.f15746m + ", nextScheduleTimeOverride=" + this.f15747n + ", stopReason=" + this.f15748o + ", tags=" + this.f15749p + ", progress=" + this.f15750q + ')';
        }
    }

    static {
        String strI = androidx.work.t.i("WorkSpec");
        kotlin.jvm.internal.k.e(strI, "tagWithPrefix(...)");
        A = strI;
        B = new q.a() { // from class: n2.l0
            @Override // q.a
            public final Object apply(Object obj) {
                return m0.b((List) obj);
            }
        };
    }

    public m0(String id, WorkInfo.State state, String workerClassName, String inputMergerClassName, androidx.work.f input, androidx.work.f output, long j10, long j11, long j12, androidx.work.d constraints, int i10, BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str, Boolean bool) {
        kotlin.jvm.internal.k.f(id, "id");
        kotlin.jvm.internal.k.f(state, "state");
        kotlin.jvm.internal.k.f(workerClassName, "workerClassName");
        kotlin.jvm.internal.k.f(inputMergerClassName, "inputMergerClassName");
        kotlin.jvm.internal.k.f(input, "input");
        kotlin.jvm.internal.k.f(output, "output");
        kotlin.jvm.internal.k.f(constraints, "constraints");
        kotlin.jvm.internal.k.f(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.k.f(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f15707a = id;
        this.f15708b = state;
        this.f15709c = workerClassName;
        this.f15710d = inputMergerClassName;
        this.f15711e = input;
        this.f15712f = output;
        this.f15713g = j10;
        this.f15714h = j11;
        this.f15715i = j12;
        this.f15716j = constraints;
        this.f15717k = i10;
        this.f15718l = backoffPolicy;
        this.f15719m = j13;
        this.f15720n = j14;
        this.f15721o = j15;
        this.f15722p = j16;
        this.f15723q = z10;
        this.f15724r = outOfQuotaPolicy;
        this.f15725s = i11;
        this.f15726t = i12;
        this.f15727u = j17;
        this.f15728v = i13;
        this.f15729w = i14;
        this.f15730x = str;
        this.f15731y = bool;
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
        String str6 = (i15 & 1) != 0 ? m0Var.f15707a : str;
        WorkInfo.State state2 = (i15 & 2) != 0 ? m0Var.f15708b : state;
        String str7 = (i15 & 4) != 0 ? m0Var.f15709c : str2;
        String str8 = (i15 & 8) != 0 ? m0Var.f15710d : str3;
        androidx.work.f fVar3 = (i15 & 16) != 0 ? m0Var.f15711e : fVar;
        androidx.work.f fVar4 = (i15 & 32) != 0 ? m0Var.f15712f : fVar2;
        long j18 = (i15 & 64) != 0 ? m0Var.f15713g : j10;
        long j19 = (i15 & 128) != 0 ? m0Var.f15714h : j11;
        long j20 = (i15 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? m0Var.f15715i : j12;
        androidx.work.d dVar2 = (i15 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? m0Var.f15716j : dVar;
        int i16 = (i15 & 1024) != 0 ? m0Var.f15717k : i10;
        String str9 = str6;
        BackoffPolicy backoffPolicy2 = (i15 & 2048) != 0 ? m0Var.f15718l : backoffPolicy;
        WorkInfo.State state3 = state2;
        long j21 = (i15 & BlockstoreClient.MAX_SIZE) != 0 ? m0Var.f15719m : j13;
        long j22 = (i15 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? m0Var.f15720n : j14;
        long j23 = (i15 & 16384) != 0 ? m0Var.f15721o : j15;
        long j24 = (i15 & 32768) != 0 ? m0Var.f15722p : j16;
        boolean z11 = (i15 & 65536) != 0 ? m0Var.f15723q : z10;
        long j25 = j24;
        OutOfQuotaPolicy outOfQuotaPolicy2 = (i15 & 131072) != 0 ? m0Var.f15724r : outOfQuotaPolicy;
        int i17 = (i15 & 262144) != 0 ? m0Var.f15725s : i11;
        OutOfQuotaPolicy outOfQuotaPolicy3 = outOfQuotaPolicy2;
        int i18 = (i15 & 524288) != 0 ? m0Var.f15726t : i12;
        int i19 = i17;
        long j26 = (i15 & 1048576) != 0 ? m0Var.f15727u : j17;
        int i20 = (i15 & 2097152) != 0 ? m0Var.f15728v : i13;
        int i21 = (i15 & 4194304) != 0 ? m0Var.f15729w : i14;
        int i22 = i20;
        String str10 = (i15 & 8388608) != 0 ? m0Var.f15730x : str4;
        if ((i15 & 16777216) != 0) {
            str5 = str10;
            bool2 = m0Var.f15731y;
        } else {
            bool2 = bool;
            str5 = str10;
        }
        return m0Var.d(str9, state3, str7, str8, fVar3, fVar4, j18, j19, j20, dVar2, i16, backoffPolicy2, j21, j22, j23, j25, z11, outOfQuotaPolicy3, i19, i18, j26, i22, i21, str5, bool2);
    }

    public final long c() {
        return f15706z.a(n(), this.f15717k, this.f15718l, this.f15719m, this.f15720n, this.f15725s, o(), this.f15713g, this.f15715i, this.f15714h, this.f15727u);
    }

    public final m0 d(String id, WorkInfo.State state, String workerClassName, String inputMergerClassName, androidx.work.f input, androidx.work.f output, long j10, long j11, long j12, androidx.work.d constraints, int i10, BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str, Boolean bool) {
        kotlin.jvm.internal.k.f(id, "id");
        kotlin.jvm.internal.k.f(state, "state");
        kotlin.jvm.internal.k.f(workerClassName, "workerClassName");
        kotlin.jvm.internal.k.f(inputMergerClassName, "inputMergerClassName");
        kotlin.jvm.internal.k.f(input, "input");
        kotlin.jvm.internal.k.f(output, "output");
        kotlin.jvm.internal.k.f(constraints, "constraints");
        kotlin.jvm.internal.k.f(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.k.f(outOfQuotaPolicy, "outOfQuotaPolicy");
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
        return kotlin.jvm.internal.k.a(this.f15707a, m0Var.f15707a) && this.f15708b == m0Var.f15708b && kotlin.jvm.internal.k.a(this.f15709c, m0Var.f15709c) && kotlin.jvm.internal.k.a(this.f15710d, m0Var.f15710d) && kotlin.jvm.internal.k.a(this.f15711e, m0Var.f15711e) && kotlin.jvm.internal.k.a(this.f15712f, m0Var.f15712f) && this.f15713g == m0Var.f15713g && this.f15714h == m0Var.f15714h && this.f15715i == m0Var.f15715i && kotlin.jvm.internal.k.a(this.f15716j, m0Var.f15716j) && this.f15717k == m0Var.f15717k && this.f15718l == m0Var.f15718l && this.f15719m == m0Var.f15719m && this.f15720n == m0Var.f15720n && this.f15721o == m0Var.f15721o && this.f15722p == m0Var.f15722p && this.f15723q == m0Var.f15723q && this.f15724r == m0Var.f15724r && this.f15725s == m0Var.f15725s && this.f15726t == m0Var.f15726t && this.f15727u == m0Var.f15727u && this.f15728v == m0Var.f15728v && this.f15729w == m0Var.f15729w && kotlin.jvm.internal.k.a(this.f15730x, m0Var.f15730x) && kotlin.jvm.internal.k.a(this.f15731y, m0Var.f15731y);
    }

    public final Boolean f() {
        return this.f15731y;
    }

    public final int g() {
        return this.f15726t;
    }

    public final long h() {
        return this.f15727u;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((this.f15707a.hashCode() * 31) + this.f15708b.hashCode()) * 31) + this.f15709c.hashCode()) * 31) + this.f15710d.hashCode()) * 31) + this.f15711e.hashCode()) * 31) + this.f15712f.hashCode()) * 31) + Long.hashCode(this.f15713g)) * 31) + Long.hashCode(this.f15714h)) * 31) + Long.hashCode(this.f15715i)) * 31) + this.f15716j.hashCode()) * 31) + Integer.hashCode(this.f15717k)) * 31) + this.f15718l.hashCode()) * 31) + Long.hashCode(this.f15719m)) * 31) + Long.hashCode(this.f15720n)) * 31) + Long.hashCode(this.f15721o)) * 31) + Long.hashCode(this.f15722p)) * 31) + Boolean.hashCode(this.f15723q)) * 31) + this.f15724r.hashCode()) * 31) + Integer.hashCode(this.f15725s)) * 31) + Integer.hashCode(this.f15726t)) * 31) + Long.hashCode(this.f15727u)) * 31) + Integer.hashCode(this.f15728v)) * 31) + Integer.hashCode(this.f15729w)) * 31;
        String str = this.f15730x;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f15731y;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final int i() {
        return this.f15728v;
    }

    public final int j() {
        return this.f15725s;
    }

    public final int k() {
        return this.f15729w;
    }

    public final String l() {
        return this.f15730x;
    }

    public final boolean m() {
        return !kotlin.jvm.internal.k.a(androidx.work.d.f5509k, this.f15716j);
    }

    public final boolean n() {
        return this.f15708b == WorkInfo.State.ENQUEUED && this.f15717k > 0;
    }

    public final boolean o() {
        return this.f15714h != 0;
    }

    public final void p(long j10) {
        this.f15727u = j10;
    }

    public final void q(int i10) {
        this.f15728v = i10;
    }

    public final void r(String str) {
        this.f15730x = str;
    }

    public String toString() {
        return "{WorkSpec: " + this.f15707a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ m0(String str, WorkInfo.State state, String str2, String str3, androidx.work.f fVar, androidx.work.f fVar2, long j10, long j11, long j12, androidx.work.d dVar, int i10, BackoffPolicy backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, OutOfQuotaPolicy outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str4, Boolean bool, int i15, kotlin.jvm.internal.f fVar3) {
        String str5;
        WorkInfo.State state2 = (i15 & 2) != 0 ? WorkInfo.State.ENQUEUED : state;
        if ((i15 & 8) != 0) {
            String name = OverwritingInputMerger.class.getName();
            kotlin.jvm.internal.k.e(name, "getName(...)");
            str5 = name;
        } else {
            str5 = str3;
        }
        this(str, state2, str2, str5, (i15 & 16) != 0 ? androidx.work.f.f5531c : fVar, (i15 & 32) != 0 ? androidx.work.f.f5531c : fVar2, (i15 & 64) != 0 ? 0L : j10, (i15 & 128) != 0 ? 0L : j11, (i15 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? 0L : j12, (i15 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? androidx.work.d.f5509k : dVar, (i15 & 1024) != 0 ? 0 : i10, (i15 & 2048) != 0 ? BackoffPolicy.EXPONENTIAL : backoffPolicy, (i15 & BlockstoreClient.MAX_SIZE) != 0 ? 30000L : j13, (i15 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? -1L : j14, (i15 & 16384) == 0 ? j15 : 0L, (32768 & i15) != 0 ? -1L : j16, (65536 & i15) != 0 ? false : z10, (131072 & i15) != 0 ? OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST : outOfQuotaPolicy, (262144 & i15) != 0 ? 0 : i11, (524288 & i15) != 0 ? 0 : i12, (1048576 & i15) != 0 ? Long.MAX_VALUE : j17, (2097152 & i15) != 0 ? 0 : i13, (4194304 & i15) != 0 ? -256 : i14, (8388608 & i15) != 0 ? null : str4, (i15 & 16777216) != 0 ? Boolean.FALSE : bool);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m0(String id, String workerClassName_) {
        this(id, null, workerClassName_, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554426, null);
        kotlin.jvm.internal.k.f(id, "id");
        kotlin.jvm.internal.k.f(workerClassName_, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m0(String newId, m0 other) {
        this(newId, other.f15708b, other.f15709c, other.f15710d, new androidx.work.f(other.f15711e), new androidx.work.f(other.f15712f), other.f15713g, other.f15714h, other.f15715i, new androidx.work.d(other.f15716j), other.f15717k, other.f15718l, other.f15719m, other.f15720n, other.f15721o, other.f15722p, other.f15723q, other.f15724r, other.f15725s, 0, other.f15727u, other.f15728v, other.f15729w, other.f15730x, other.f15731y, 524288, null);
        kotlin.jvm.internal.k.f(newId, "newId");
        kotlin.jvm.internal.k.f(other, "other");
    }
}
