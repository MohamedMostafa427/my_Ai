package y2;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p3.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f18595a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f18596b = new b();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f18597a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f18598b;

        a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f18599a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVar;
            synchronized (this.f18599a) {
                aVar = (a) this.f18599a.poll();
            }
            return aVar == null ? new a() : aVar;
        }

        void b(a aVar) {
            synchronized (this.f18599a) {
                try {
                    if (this.f18599a.size() < 10) {
                        this.f18599a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    c() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            try {
                aVarA = (a) this.f18595a.get(str);
                if (aVarA == null) {
                    aVarA = this.f18596b.a();
                    this.f18595a.put(str, aVarA);
                }
                aVarA.f18598b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarA.f18597a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) k.e((a) this.f18595a.get(str));
                int i10 = aVar.f18598b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f18598b);
                }
                int i11 = i10 - 1;
                aVar.f18598b = i11;
                if (i11 == 0) {
                    a aVar2 = (a) this.f18595a.remove(str);
                    if (!aVar2.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                    }
                    this.f18596b.b(aVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f18597a.unlock();
    }
}
