package w9;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f18083a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f18084b = 65536;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s f18085c = new s(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f18086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReference[] f18087e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f18086d = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        f18087e = atomicReferenceArr;
    }

    private t() {
    }

    private final AtomicReference a() {
        return f18087e[(int) (Thread.currentThread().getId() & (((long) f18086d) - 1))];
    }

    public static final void b(s segment) {
        kotlin.jvm.internal.k.f(segment, "segment");
        if (segment.f18081f != null || segment.f18082g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f18079d) {
            return;
        }
        AtomicReference atomicReferenceA = f18083a.a();
        s sVar = f18085c;
        s sVar2 = (s) atomicReferenceA.getAndSet(sVar);
        if (sVar2 == sVar) {
            return;
        }
        int i10 = sVar2 != null ? sVar2.f18078c : 0;
        if (i10 >= f18084b) {
            atomicReferenceA.set(sVar2);
            return;
        }
        segment.f18081f = sVar2;
        segment.f18077b = 0;
        segment.f18078c = i10 + UserMetadata.MAX_INTERNAL_KEY_SIZE;
        atomicReferenceA.set(segment);
    }

    public static final s c() {
        AtomicReference atomicReferenceA = f18083a.a();
        s sVar = f18085c;
        s sVar2 = (s) atomicReferenceA.getAndSet(sVar);
        if (sVar2 == sVar) {
            return new s();
        }
        if (sVar2 == null) {
            atomicReferenceA.set(null);
            return new s();
        }
        atomicReferenceA.set(sVar2.f18081f);
        sVar2.f18081f = null;
        sVar2.f18078c = 0;
        return sVar2;
    }
}
