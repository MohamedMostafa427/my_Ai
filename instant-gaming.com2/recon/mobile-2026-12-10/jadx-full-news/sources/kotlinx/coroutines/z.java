package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f15370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m8.q f15371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f15372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f15373e;

    public z(Object obj, k kVar, m8.q qVar, Object obj2, Throwable th) {
        this.f15369a = obj;
        this.f15370b = kVar;
        this.f15371c = qVar;
        this.f15372d = obj2;
        this.f15373e = th;
    }

    public static /* synthetic */ z b(z zVar, Object obj, k kVar, m8.q qVar, Object obj2, Throwable th, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = zVar.f15369a;
        }
        if ((i10 & 2) != 0) {
            kVar = zVar.f15370b;
        }
        if ((i10 & 4) != 0) {
            qVar = zVar.f15371c;
        }
        if ((i10 & 8) != 0) {
            obj2 = zVar.f15372d;
        }
        if ((i10 & 16) != 0) {
            th = zVar.f15373e;
        }
        Throwable th2 = th;
        m8.q qVar2 = qVar;
        return zVar.a(obj, kVar, qVar2, obj2, th2);
    }

    public final z a(Object obj, k kVar, m8.q qVar, Object obj2, Throwable th) {
        return new z(obj, kVar, qVar, obj2, th);
    }

    public final boolean c() {
        return this.f15373e != null;
    }

    public final void d(n nVar, Throwable th) {
        k kVar = this.f15370b;
        if (kVar != null) {
            nVar.n(kVar, th);
        }
        m8.q qVar = this.f15371c;
        if (qVar != null) {
            nVar.o(qVar, th, this.f15369a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.k.a(this.f15369a, zVar.f15369a) && kotlin.jvm.internal.k.a(this.f15370b, zVar.f15370b) && kotlin.jvm.internal.k.a(this.f15371c, zVar.f15371c) && kotlin.jvm.internal.k.a(this.f15372d, zVar.f15372d) && kotlin.jvm.internal.k.a(this.f15373e, zVar.f15373e);
    }

    public int hashCode() {
        Object obj = this.f15369a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        k kVar = this.f15370b;
        int iHashCode2 = (iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
        m8.q qVar = this.f15371c;
        int iHashCode3 = (iHashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        Object obj2 = this.f15372d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f15373e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f15369a + ", cancelHandler=" + this.f15370b + ", onCancellation=" + this.f15371c + ", idempotentResume=" + this.f15372d + ", cancelCause=" + this.f15373e + ')';
    }

    public /* synthetic */ z(Object obj, k kVar, m8.q qVar, Object obj2, Throwable th, int i10, kotlin.jvm.internal.f fVar) {
        this(obj, (i10 & 2) != 0 ? null : kVar, (i10 & 4) != 0 ? null : qVar, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th);
    }
}
