package androidx.work.impl.constraints;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f5639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5640e;

    public g(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f5636a = z10;
        this.f5637b = z11;
        this.f5638c = z12;
        this.f5639d = z13;
        this.f5640e = z14;
    }

    public static /* synthetic */ g b(g gVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = gVar.f5636a;
        }
        if ((i10 & 2) != 0) {
            z11 = gVar.f5637b;
        }
        if ((i10 & 4) != 0) {
            z12 = gVar.f5638c;
        }
        if ((i10 & 8) != 0) {
            z13 = gVar.f5639d;
        }
        if ((i10 & 16) != 0) {
            z14 = gVar.f5640e;
        }
        boolean z15 = z14;
        boolean z16 = z12;
        return gVar.a(z10, z11, z16, z13, z15);
    }

    public final g a(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new g(z10, z11, z12, z13, z14);
    }

    public final boolean c() {
        return this.f5640e;
    }

    public final boolean d() {
        return this.f5636a;
    }

    public final boolean e() {
        return this.f5638c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f5636a == gVar.f5636a && this.f5637b == gVar.f5637b && this.f5638c == gVar.f5638c && this.f5639d == gVar.f5639d && this.f5640e == gVar.f5640e;
    }

    public final boolean f() {
        return this.f5639d;
    }

    public final boolean g() {
        return this.f5637b;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.f5636a) * 31) + Boolean.hashCode(this.f5637b)) * 31) + Boolean.hashCode(this.f5638c)) * 31) + Boolean.hashCode(this.f5639d)) * 31) + Boolean.hashCode(this.f5640e);
    }

    public String toString() {
        return "NetworkState(isConnected=" + this.f5636a + ", isValidated=" + this.f5637b + ", isMetered=" + this.f5638c + ", isNotRoaming=" + this.f5639d + ", isBlocked=" + this.f5640e + ')';
    }
}
