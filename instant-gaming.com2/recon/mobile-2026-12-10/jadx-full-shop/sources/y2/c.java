package y2;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p3.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f18611a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f18612b = new b();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f18613a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f18614b;

        a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f18615a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVar;
            synchronized (this.f18615a) {
                aVar = (a) this.f18615a.poll();
            }
            return aVar == null ? new a() : aVar;
        }

        void b(a aVar) {
            synchronized (this.f18615a) {
                try {
                    if (this.f18615a.size() < 10) {
                        this.f18615a.offer(aVar);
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
                aVarA = (a) this.f18611a.get(str);
                if (aVarA == null) {
                    aVarA = this.f18612b.a();
                    this.f18611a.put(str, aVarA);
                }
                aVarA.f18614b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarA.f18613a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) k.e((a) this.f18611a.get(str));
                int i10 = aVar.f18614b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f18614b);
                }
                int i11 = i10 - 1;
                aVar.f18614b = i11;
                if (i11 == 0) {
                    a aVar2 = (a) this.f18611a.remove(str);
                    if (!aVar2.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                    }
                    this.f18612b.b(aVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f18613a.unlock();
    }
}
