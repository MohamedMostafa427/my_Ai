package androidx.work;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f5503j = new b(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f5504k = new d(null, false, false, false, 15, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NetworkType f5505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.impl.utils.c0 f5506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f5508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f5511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f5512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set f5513i;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f5514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5515b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5518e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f5519f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.work.impl.utils.c0 f5516c = new androidx.work.impl.utils.c0(null, 1, null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private NetworkType f5517d = NetworkType.NOT_REQUIRED;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f5520g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f5521h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Set f5522i = new LinkedHashSet();

        public final a a(Uri uri, boolean z10) {
            kotlin.jvm.internal.j.f(uri, "uri");
            this.f5522i.add(new c(uri, z10));
            return this;
        }

        public final d b() {
            Set setO0 = kotlin.collections.k.o0(this.f5522i);
            return new d(this.f5516c, this.f5517d, this.f5514a, this.f5515b, this.f5518e, this.f5519f, this.f5520g, this.f5521h, setO0);
        }

        public final a c(NetworkRequest networkRequest, NetworkType networkType) {
            kotlin.jvm.internal.j.f(networkRequest, "networkRequest");
            kotlin.jvm.internal.j.f(networkType, "networkType");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 28) {
                this.f5517d = networkType;
                return this;
            }
            if (i10 >= 31 && androidx.work.impl.utils.y.f5860a.a(networkRequest) != null) {
                throw new IllegalArgumentException("NetworkRequests with NetworkSpecifiers set aren't supported.");
            }
            this.f5516c = new androidx.work.impl.utils.c0(networkRequest);
            this.f5517d = NetworkType.NOT_REQUIRED;
            return this;
        }

        public final a d(NetworkType networkType) {
            kotlin.jvm.internal.j.f(networkType, "networkType");
            this.f5517d = networkType;
            this.f5516c = new androidx.work.impl.utils.c0(null, 1, null);
            return this;
        }

        public final a e(boolean z10) {
            this.f5518e = z10;
            return this;
        }

        public final a f(boolean z10) {
            this.f5514a = z10;
            return this;
        }

        public final a g(boolean z10) {
            this.f5515b = z10;
            return this;
        }

        public final a h(boolean z10) {
            this.f5519f = z10;
            return this;
        }

        public final a i(long j10, TimeUnit timeUnit) {
            kotlin.jvm.internal.j.f(timeUnit, "timeUnit");
            this.f5521h = timeUnit.toMillis(j10);
            return this;
        }

        public final a j(long j10, TimeUnit timeUnit) {
            kotlin.jvm.internal.j.f(timeUnit, "timeUnit");
            this.f5520g = timeUnit.toMillis(j10);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f5523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5524b;

        public c(Uri uri, boolean z10) {
            kotlin.jvm.internal.j.f(uri, "uri");
            this.f5523a = uri;
            this.f5524b = z10;
        }

        public final Uri a() {
            return this.f5523a;
        }

        public final boolean b() {
            return this.f5524b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!kotlin.jvm.internal.j.a(c.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            kotlin.jvm.internal.j.d(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            c cVar = (c) obj;
            return kotlin.jvm.internal.j.a(this.f5523a, cVar.f5523a) && this.f5524b == cVar.f5524b;
        }

        public int hashCode() {
            return (this.f5523a.hashCode() * 31) + Boolean.hashCode(this.f5524b);
        }
    }

    public /* synthetic */ d(NetworkType networkType, boolean z10, boolean z11, boolean z12, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? NetworkType.NOT_REQUIRED : networkType, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12);
    }

    public final long a() {
        return this.f5512h;
    }

    public final long b() {
        return this.f5511g;
    }

    public final Set c() {
        return this.f5513i;
    }

    public final NetworkRequest d() {
        return this.f5506b.b();
    }

    public final androidx.work.impl.utils.c0 e() {
        return this.f5506b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.j.a(d.class, obj.getClass())) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f5507c == dVar.f5507c && this.f5508d == dVar.f5508d && this.f5509e == dVar.f5509e && this.f5510f == dVar.f5510f && this.f5511g == dVar.f5511g && this.f5512h == dVar.f5512h && kotlin.jvm.internal.j.a(d(), dVar.d()) && this.f5505a == dVar.f5505a) {
            return kotlin.jvm.internal.j.a(this.f5513i, dVar.f5513i);
        }
        return false;
    }

    public final NetworkType f() {
        return this.f5505a;
    }

    public final boolean g() {
        return !this.f5513i.isEmpty();
    }

    public final boolean h() {
        return this.f5509e;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f5505a.hashCode() * 31) + (this.f5507c ? 1 : 0)) * 31) + (this.f5508d ? 1 : 0)) * 31) + (this.f5509e ? 1 : 0)) * 31) + (this.f5510f ? 1 : 0)) * 31;
        long j10 = this.f5511g;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f5512h;
        int iHashCode2 = (((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f5513i.hashCode()) * 31;
        NetworkRequest networkRequestD = d();
        return iHashCode2 + (networkRequestD != null ? networkRequestD.hashCode() : 0);
    }

    public final boolean i() {
        return this.f5507c;
    }

    public final boolean j() {
        return this.f5508d;
    }

    public final boolean k() {
        return this.f5510f;
    }

    public String toString() {
        return "Constraints{requiredNetworkType=" + this.f5505a + ", requiresCharging=" + this.f5507c + ", requiresDeviceIdle=" + this.f5508d + ", requiresBatteryNotLow=" + this.f5509e + ", requiresStorageNotLow=" + this.f5510f + ", contentTriggerUpdateDelayMillis=" + this.f5511g + ", contentTriggerMaxDelayMillis=" + this.f5512h + ", contentUriTriggers=" + this.f5513i + ", }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12) {
        this(requiredNetworkType, z10, false, z11, z12);
        kotlin.jvm.internal.j.f(requiredNetworkType, "requiredNetworkType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13) {
        this(requiredNetworkType, z10, z11, z12, z13, -1L, 0L, null, 192, null);
        kotlin.jvm.internal.j.f(requiredNetworkType, "requiredNetworkType");
    }

    public /* synthetic */ d(NetworkType networkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set set, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? NetworkType.NOT_REQUIRED : networkType, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? false : z13, (i10 & 32) != 0 ? -1L : j10, (i10 & 64) != 0 ? -1L : j11, (i10 & 128) != 0 ? kotlin.collections.c0.e() : set);
    }

    public d(NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set contentUriTriggers) {
        kotlin.jvm.internal.j.f(requiredNetworkType, "requiredNetworkType");
        kotlin.jvm.internal.j.f(contentUriTriggers, "contentUriTriggers");
        this.f5506b = new androidx.work.impl.utils.c0(null, 1, null);
        this.f5505a = requiredNetworkType;
        this.f5507c = z10;
        this.f5508d = z11;
        this.f5509e = z12;
        this.f5510f = z13;
        this.f5511g = j10;
        this.f5512h = j11;
        this.f5513i = contentUriTriggers;
    }

    public d(androidx.work.impl.utils.c0 requiredNetworkRequestCompat, NetworkType requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set contentUriTriggers) {
        kotlin.jvm.internal.j.f(requiredNetworkRequestCompat, "requiredNetworkRequestCompat");
        kotlin.jvm.internal.j.f(requiredNetworkType, "requiredNetworkType");
        kotlin.jvm.internal.j.f(contentUriTriggers, "contentUriTriggers");
        this.f5506b = requiredNetworkRequestCompat;
        this.f5505a = requiredNetworkType;
        this.f5507c = z10;
        this.f5508d = z11;
        this.f5509e = z12;
        this.f5510f = z13;
        this.f5511g = j10;
        this.f5512h = j11;
        this.f5513i = contentUriTriggers;
    }

    public d(d other) {
        kotlin.jvm.internal.j.f(other, "other");
        this.f5507c = other.f5507c;
        this.f5508d = other.f5508d;
        this.f5506b = other.f5506b;
        this.f5505a = other.f5505a;
        this.f5509e = other.f5509e;
        this.f5510f = other.f5510f;
        this.f5513i = other.f5513i;
        this.f5511g = other.f5511g;
        this.f5512h = other.f5512h;
    }
}
