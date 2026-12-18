package w9;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f18075h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f18076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s f18081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s f18082g;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public s() {
        this.f18076a = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        this.f18080e = true;
        this.f18079d = false;
    }

    public final void a() {
        int i10;
        s sVar = this.f18082g;
        if (sVar == this) {
            throw new IllegalStateException("cannot compact");
        }
        kotlin.jvm.internal.k.c(sVar);
        if (sVar.f18080e) {
            int i11 = this.f18078c - this.f18077b;
            s sVar2 = this.f18082g;
            kotlin.jvm.internal.k.c(sVar2);
            int i12 = 8192 - sVar2.f18078c;
            s sVar3 = this.f18082g;
            kotlin.jvm.internal.k.c(sVar3);
            if (sVar3.f18079d) {
                i10 = 0;
            } else {
                s sVar4 = this.f18082g;
                kotlin.jvm.internal.k.c(sVar4);
                i10 = sVar4.f18077b;
            }
            if (i11 > i12 + i10) {
                return;
            }
            s sVar5 = this.f18082g;
            kotlin.jvm.internal.k.c(sVar5);
            f(sVar5, i11);
            b();
            t.b(this);
        }
    }

    public final s b() {
        s sVar = this.f18081f;
        if (sVar == this) {
            sVar = null;
        }
        s sVar2 = this.f18082g;
        kotlin.jvm.internal.k.c(sVar2);
        sVar2.f18081f = this.f18081f;
        s sVar3 = this.f18081f;
        kotlin.jvm.internal.k.c(sVar3);
        sVar3.f18082g = this.f18082g;
        this.f18081f = null;
        this.f18082g = null;
        return sVar;
    }

    public final s c(s segment) {
        kotlin.jvm.internal.k.f(segment, "segment");
        segment.f18082g = this;
        segment.f18081f = this.f18081f;
        s sVar = this.f18081f;
        kotlin.jvm.internal.k.c(sVar);
        sVar.f18082g = segment;
        this.f18081f = segment;
        return segment;
    }

    public final s d() {
        this.f18079d = true;
        return new s(this.f18076a, this.f18077b, this.f18078c, true, false);
    }

    public final s e(int i10) {
        s sVarC;
        if (i10 <= 0 || i10 > this.f18078c - this.f18077b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            sVarC = d();
        } else {
            sVarC = t.c();
            byte[] bArr = this.f18076a;
            byte[] bArr2 = sVarC.f18076a;
            int i11 = this.f18077b;
            kotlin.collections.e.k(bArr, bArr2, 0, i11, i11 + i10, 2, null);
        }
        sVarC.f18078c = sVarC.f18077b + i10;
        this.f18077b += i10;
        s sVar = this.f18082g;
        kotlin.jvm.internal.k.c(sVar);
        sVar.c(sVarC);
        return sVarC;
    }

    public final void f(s sink, int i10) {
        kotlin.jvm.internal.k.f(sink, "sink");
        if (!sink.f18080e) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.f18078c;
        if (i11 + i10 > 8192) {
            if (sink.f18079d) {
                throw new IllegalArgumentException();
            }
            int i12 = sink.f18077b;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f18076a;
            kotlin.collections.e.k(bArr, bArr, 0, i12, i11, 2, null);
            sink.f18078c -= sink.f18077b;
            sink.f18077b = 0;
        }
        byte[] bArr2 = this.f18076a;
        byte[] bArr3 = sink.f18076a;
        int i13 = sink.f18078c;
        int i14 = this.f18077b;
        kotlin.collections.e.f(bArr2, bArr3, i13, i14, i14 + i10);
        sink.f18078c += i10;
        this.f18077b += i10;
    }

    public s(byte[] data, int i10, int i11, boolean z10, boolean z11) {
        kotlin.jvm.internal.k.f(data, "data");
        this.f18076a = data;
        this.f18077b = i10;
        this.f18078c = i11;
        this.f18079d = z10;
        this.f18080e = z11;
    }
}
