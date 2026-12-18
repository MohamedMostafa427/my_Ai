package androidx.work;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f5508j = new b(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f5509k = new d(null, false, false, false, 15, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NetworkType f5510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.impl.utils.c0 f5511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f5513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f5516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f5517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set f5518i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f5519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5520b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f5524f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.work.impl.utils.c0 f5521c = new androidx.work.impl.utils.c0(null, 1, null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private NetworkType f5522d = NetworkType.NOT_REQUIRED;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f5525g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f5526h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Set f5527i = new LinkedHashSet();

        public final a a(Uri uri, boolean z10) {
            kotlin.jvm.internal.k.f(uri, "uri");
            this.f5527i.add(new c(uri, z10));
            return this;
        }

        public final d b() {
            Set setO0 = kotlin.collections.k.o0(this.f5527i);
            return new d(this.f5521c, this.f5522d, this.f5519a, this.f5520b, this.f5523e, this.f5524f, this.f5525g, this.f5526h, setO0);
        }

        public final a c(NetworkRequest networkRequest, NetworkType networkType) {
            kotlin.jvm.internal.k.f(networkRequest, "networkRequest");
            kotlin.jvm.internal.k.f(networkType, "networkType");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 28) {
                this.f5522d = networkType;
                return this;
            }
            if (i10 >= 31 && androidx.work.impl.utils.y.f5865a.a(networkRequest) != null) {
                throw new IllegalArgumentException("NetworkRequests with NetworkSpecifiers set aren't supported.");
            }
            this.f5521c = new androidx.work.impl.utils.c0(networkRequest);
            this.f5522d = NetworkType.NOT_REQUIRED;
            return this;
        }

        public final a d(NetworkType networkType) {
            kotlin.jvm.internal.k.f(networkType, "networkType");
            this.f5522d = networkType;
            this.f5521c = new androidx.work.impl.utils.c0(null, 1, null);
            return this;
        }

        public final a e(boolean z10) {
            this.f5523e = z10;
            return this;
        }

        public final a f(boolean z10) {
            this.f5519a = z10;
            return this;
        }

        public final a g(boolean z10) {
            this.f5520b = z10;
            return this;
        }

        public final a h(boolean z10) {
            this.f5524f = z10;
            return this;
        }

        public final a i(long j10, TimeUnit timeUnit) {
            kotlin.jvm.internal.k.f(timeUnit, "timeUnit");
            this.f5526h = timeUnit.toMillis(j10);
            return this;
        }

        public final a j(long j10, TimeUnit timeUnit) {
            kotlin.jvm.internal.k.f(timeUnit, "timeUnit");
            this.f5525g = timeUnit.toMillis(j10);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f5528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5529b;

        public c(Uri uri, boolean z10) {
            kotlin.jvm.internal.k.f(uri, "uri");
            this.f5528a = uri;
            this.f5529b = z10;
        }

        public final Uri a() {
            return this.f5528a;
        }

        public final boolean b() {
            return this.f5529b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!kotlin.jvm.internal.k.a(c.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            c cVar = (c) obj;
            return kotlin.jvm.internal.k.a(this.f5528a, cVar.f5528a) && this.f5529b == cVar.f5529b;
        }

        public int hashCode() {
            return (this.f5528a.hashCode() * 31) + Boolean.hashCode(this.f5529b);
        }
    }

    public /* synthetic */ d(NetworkType networkType, boolean z10, boolean z11, boolean z12, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? NetworkType.NOT_REQUIRED : networkType, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12);
    }

    public final long a() {
        return this.f5517h;
    }

    public final long b() {
        return this.f5516g;
    }

    public final Set c() {
        return this.f5518i;
    }

    public final NetworkRequest d() {
        return this.f5511b.b();
    }

    public final androidx.work.impl.utils.c0 e() {
        return this.f5511b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.k.a(d.class, obj.getClass())) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f5512c == dVar.f5512c && this.f5513d == dVar.f5513d && this.f5514e == dVar.f5514e && this.f5515f == dVar.f5515f && this.f5516g == dVar.f5516g && this.f5517h == dVar.f5517h && kotlin.jvm.internal.k.a(d(), dVar.d()) && this.f5510a == dVar.f5510a) {
            return kotlin.jvm.internal.k.a(this.f5518i, dVar.f5518i);
        }
        return false;
    }

    public final NetworkType f() {
        return this.f5510a;
    }

    public final boolean g() {
        return !this.f5518i.isEmpty();
    }

    public final boolean h() {
        return this.f5514e;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f5510a.hashCode() * 31) + (this.f5512c ? 1 : 0)) * 31) + (this.f5513d ? 1 : 0)) * 31) + (this.f5514e ? 1 : 0)) * 31) + (this.f5515f ? 1 : 0)) * 31;
        long j10 = this.f5516g;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f5517h;
        int iHashCode2 = (((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f5518i.hashCode()) * 31;
        NetworkRequest networkRequestD = d();
        return iHashCode2 + (networkRequestD != null ? networkRequestD.hashCode() : 0);
    }

    public final boolean i() {
        return this.f5512c;
    }

    public final boolean j() {
        return this.f5513d;
    }

    public final boolean k() {
        return this.f5515f;
    }

    public String toString() {
        return "Constraints{requiredNetworkType=" + this.f5510a + ", requiresCharging=" + this.f5512c + ", requiresDeviceIdle=" + this.f5513d + ", requiresBatteryNotLow=" + this.f5514e + ", requiresStorageNotLow=" + this.f5515f + ", contentTriggerUpdateDelayMillis=" + this.f5516g + ", contentTriggerMaxDelayMillis=" + this.f5517h + ", contentUriTriggers=" + this.f5518i + ", }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12) {
        this(requiredNetworkType, z10, false, z11, z12);
        kotlin.jvm.internal.k.f(requiredNetworkType, "requiredNetworkType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13) {
        this(requiredNetworkType, z10, z11, z12, z13, -1L, 0L, null, 192, null);
        kotlin.jvm.internal.k.f(requiredNetworkType, "requiredNetworkType");
    }

    public /* synthetic */ d(NetworkType networkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set set, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? NetworkType.NOT_REQUIRED : networkType, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? false : z13, (i10 & 32) != 0 ? -1L : j10, (i10 & 64) != 0 ? -1L : j11, (i10 & 128) != 0 ? kotlin.collections.c0.e() : set);
    }

    public d(NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set contentUriTriggers) {
        kotlin.jvm.internal.k.f(requiredNetworkType, "requiredNetworkType");
        kotlin.jvm.internal.k.f(contentUriTriggers, "contentUriTriggers");
        this.f5511b = new androidx.work.impl.utils.c0(null, 1, null);
        this.f5510a = requiredNetworkType;
        this.f5512c = z10;
        this.f5513d = z11;
        this.f5514e = z12;
        this.f5515f = z13;
        this.f5516g = j10;
        this.f5517h = j11;
        this.f5518i = contentUriTriggers;
    }

    public d(androidx.work.impl.utils.c0 requiredNetworkRequestCompat, NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set contentUriTriggers) {
        kotlin.jvm.internal.k.f(requiredNetworkRequestCompat, "requiredNetworkRequestCompat");
        kotlin.jvm.internal.k.f(requiredNetworkType, "requiredNetworkType");
        kotlin.jvm.internal.k.f(contentUriTriggers, "contentUriTriggers");
        this.f5511b = requiredNetworkRequestCompat;
        this.f5510a = requiredNetworkType;
        this.f5512c = z10;
        this.f5513d = z11;
        this.f5514e = z12;
        this.f5515f = z13;
        this.f5516g = j10;
        this.f5517h = j11;
        this.f5518i = contentUriTriggers;
    }

    public d(d other) {
        kotlin.jvm.internal.k.f(other, "other");
        this.f5512c = other.f5512c;
        this.f5513d = other.f5513d;
        this.f5511b = other.f5511b;
        this.f5510a = other.f5510a;
        this.f5514e = other.f5514e;
        this.f5515f = other.f5515f;
        this.f5518i = other.f5518i;
        this.f5516g = other.f5516g;
        this.f5517h = other.f5517h;
    }
}
