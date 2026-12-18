package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f15386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m8.q f15387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f15388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f15389e;

    public z(Object obj, k kVar, m8.q qVar, Object obj2, Throwable th) {
        this.f15385a = obj;
        this.f15386b = kVar;
        this.f15387c = qVar;
        this.f15388d = obj2;
        this.f15389e = th;
    }

    public static /* synthetic */ z b(z zVar, Object obj, k kVar, m8.q qVar, Object obj2, Throwable th, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = zVar.f15385a;
        }
        if ((i10 & 2) != 0) {
            kVar = zVar.f15386b;
        }
        if ((i10 & 4) != 0) {
            qVar = zVar.f15387c;
        }
        if ((i10 & 8) != 0) {
            obj2 = zVar.f15388d;
        }
        if ((i10 & 16) != 0) {
            th = zVar.f15389e;
        }
        Throwable th2 = th;
        m8.q qVar2 = qVar;
        return zVar.a(obj, kVar, qVar2, obj2, th2);
    }

    public final z a(Object obj, k kVar, m8.q qVar, Object obj2, Throwable th) {
        return new z(obj, kVar, qVar, obj2, th);
    }

    public final boolean c() {
        return this.f15389e != null;
    }

    public final void d(n nVar, Throwable th) {
        k kVar = this.f15386b;
        if (kVar != null) {
            nVar.n(kVar, th);
        }
        m8.q qVar = this.f15387c;
        if (qVar != null) {
            nVar.o(qVar, th, this.f15385a);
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
        return kotlin.jvm.internal.j.a(this.f15385a, zVar.f15385a) && kotlin.jvm.internal.j.a(this.f15386b, zVar.f15386b) && kotlin.jvm.internal.j.a(this.f15387c, zVar.f15387c) && kotlin.jvm.internal.j.a(this.f15388d, zVar.f15388d) && kotlin.jvm.internal.j.a(this.f15389e, zVar.f15389e);
    }

    public int hashCode() {
        Object obj = this.f15385a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        k kVar = this.f15386b;
        int iHashCode2 = (iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
        m8.q qVar = this.f15387c;
        int iHashCode3 = (iHashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        Object obj2 = this.f15388d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f15389e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f15385a + ", cancelHandler=" + this.f15386b + ", onCancellation=" + this.f15387c + ", idempotentResume=" + this.f15388d + ", cancelCause=" + this.f15389e + ')';
    }

    public /* synthetic */ z(Object obj, k kVar, m8.q qVar, Object obj2, Throwable th, int i10, kotlin.jvm.internal.f fVar) {
        this(obj, (i10 & 2) != 0 ? null : kVar, (i10 & 4) != 0 ? null : qVar, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th);
    }
}
