package w9;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f18099a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f18100b = 65536;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s f18101c = new s(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f18102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReference[] f18103e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f18102d = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        f18103e = atomicReferenceArr;
    }

    private t() {
    }

    private final AtomicReference a() {
        return f18103e[(int) (Thread.currentThread().getId() & (((long) f18102d) - 1))];
    }

    public static final void b(s segment) {
        kotlin.jvm.internal.j.f(segment, "segment");
        if (segment.f18097f != null || segment.f18098g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f18095d) {
            return;
        }
        AtomicReference atomicReferenceA = f18099a.a();
        s sVar = f18101c;
        s sVar2 = (s) atomicReferenceA.getAndSet(sVar);
        if (sVar2 == sVar) {
            return;
        }
        int i10 = sVar2 != null ? sVar2.f18094c : 0;
        if (i10 >= f18100b) {
            atomicReferenceA.set(sVar2);
            return;
        }
        segment.f18097f = sVar2;
        segment.f18093b = 0;
        segment.f18094c = i10 + UserMetadata.MAX_INTERNAL_KEY_SIZE;
        atomicReferenceA.set(segment);
    }

    public static final s c() {
        AtomicReference atomicReferenceA = f18099a.a();
        s sVar = f18101c;
        s sVar2 = (s) atomicReferenceA.getAndSet(sVar);
        if (sVar2 == sVar) {
            return new s();
        }
        if (sVar2 == null) {
            atomicReferenceA.set(null);
            return new s();
        }
        atomicReferenceA.set(sVar2.f18097f);
        sVar2.f18097f = null;
        sVar2.f18094c = 0;
        return sVar2;
    }
}
