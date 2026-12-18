package w9;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f18091h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f18092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s f18097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s f18098g;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public s() {
        this.f18092a = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        this.f18096e = true;
        this.f18095d = false;
    }

    public final void a() {
        int i10;
        s sVar = this.f18098g;
        if (sVar == this) {
            throw new IllegalStateException("cannot compact");
        }
        kotlin.jvm.internal.j.c(sVar);
        if (sVar.f18096e) {
            int i11 = this.f18094c - this.f18093b;
            s sVar2 = this.f18098g;
            kotlin.jvm.internal.j.c(sVar2);
            int i12 = 8192 - sVar2.f18094c;
            s sVar3 = this.f18098g;
            kotlin.jvm.internal.j.c(sVar3);
            if (sVar3.f18095d) {
                i10 = 0;
            } else {
                s sVar4 = this.f18098g;
                kotlin.jvm.internal.j.c(sVar4);
                i10 = sVar4.f18093b;
            }
            if (i11 > i12 + i10) {
                return;
            }
            s sVar5 = this.f18098g;
            kotlin.jvm.internal.j.c(sVar5);
            f(sVar5, i11);
            b();
            t.b(this);
        }
    }

    public final s b() {
        s sVar = this.f18097f;
        if (sVar == this) {
            sVar = null;
        }
        s sVar2 = this.f18098g;
        kotlin.jvm.internal.j.c(sVar2);
        sVar2.f18097f = this.f18097f;
        s sVar3 = this.f18097f;
        kotlin.jvm.internal.j.c(sVar3);
        sVar3.f18098g = this.f18098g;
        this.f18097f = null;
        this.f18098g = null;
        return sVar;
    }

    public final s c(s segment) {
        kotlin.jvm.internal.j.f(segment, "segment");
        segment.f18098g = this;
        segment.f18097f = this.f18097f;
        s sVar = this.f18097f;
        kotlin.jvm.internal.j.c(sVar);
        sVar.f18098g = segment;
        this.f18097f = segment;
        return segment;
    }

    public final s d() {
        this.f18095d = true;
        return new s(this.f18092a, this.f18093b, this.f18094c, true, false);
    }

    public final s e(int i10) {
        s sVarC;
        if (i10 <= 0 || i10 > this.f18094c - this.f18093b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            sVarC = d();
        } else {
            sVarC = t.c();
            byte[] bArr = this.f18092a;
            byte[] bArr2 = sVarC.f18092a;
            int i11 = this.f18093b;
            kotlin.collections.e.k(bArr, bArr2, 0, i11, i11 + i10, 2, null);
        }
        sVarC.f18094c = sVarC.f18093b + i10;
        this.f18093b += i10;
        s sVar = this.f18098g;
        kotlin.jvm.internal.j.c(sVar);
        sVar.c(sVarC);
        return sVarC;
    }

    public final void f(s sink, int i10) {
        kotlin.jvm.internal.j.f(sink, "sink");
        if (!sink.f18096e) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.f18094c;
        if (i11 + i10 > 8192) {
            if (sink.f18095d) {
                throw new IllegalArgumentException();
            }
            int i12 = sink.f18093b;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f18092a;
            kotlin.collections.e.k(bArr, bArr, 0, i12, i11, 2, null);
            sink.f18094c -= sink.f18093b;
            sink.f18093b = 0;
        }
        byte[] bArr2 = this.f18092a;
        byte[] bArr3 = sink.f18092a;
        int i13 = sink.f18094c;
        int i14 = this.f18093b;
        kotlin.collections.e.f(bArr2, bArr3, i13, i14, i14 + i10);
        sink.f18094c += i10;
        this.f18093b += i10;
    }

    public s(byte[] data, int i10, int i11, boolean z10, boolean z11) {
        kotlin.jvm.internal.j.f(data, "data");
        this.f18092a = data;
        this.f18093b = i10;
        this.f18094c = i11;
        this.f18095d = z10;
        this.f18096e = z11;
    }
}
