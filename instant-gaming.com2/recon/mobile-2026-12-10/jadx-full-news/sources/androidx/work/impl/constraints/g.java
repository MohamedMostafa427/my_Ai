package androidx.work.impl.constraints;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f5644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5645e;

    public g(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f5641a = z10;
        this.f5642b = z11;
        this.f5643c = z12;
        this.f5644d = z13;
        this.f5645e = z14;
    }

    public static /* synthetic */ g b(g gVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = gVar.f5641a;
        }
        if ((i10 & 2) != 0) {
            z11 = gVar.f5642b;
        }
        if ((i10 & 4) != 0) {
            z12 = gVar.f5643c;
        }
        if ((i10 & 8) != 0) {
            z13 = gVar.f5644d;
        }
        if ((i10 & 16) != 0) {
            z14 = gVar.f5645e;
        }
        boolean z15 = z14;
        boolean z16 = z12;
        return gVar.a(z10, z11, z16, z13, z15);
    }

    public final g a(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new g(z10, z11, z12, z13, z14);
    }

    public final boolean c() {
        return this.f5645e;
    }

    public final boolean d() {
        return this.f5641a;
    }

    public final boolean e() {
        return this.f5643c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f5641a == gVar.f5641a && this.f5642b == gVar.f5642b && this.f5643c == gVar.f5643c && this.f5644d == gVar.f5644d && this.f5645e == gVar.f5645e;
    }

    public final boolean f() {
        return this.f5644d;
    }

    public final boolean g() {
        return this.f5642b;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.f5641a) * 31) + Boolean.hashCode(this.f5642b)) * 31) + Boolean.hashCode(this.f5643c)) * 31) + Boolean.hashCode(this.f5644d)) * 31) + Boolean.hashCode(this.f5645e);
    }

    public String toString() {
        return "NetworkState(isConnected=" + this.f5641a + ", isValidated=" + this.f5642b + ", isMetered=" + this.f5643c + ", isNotRoaming=" + this.f5644d + ", isBlocked=" + this.f5645e + ')';
    }
}
