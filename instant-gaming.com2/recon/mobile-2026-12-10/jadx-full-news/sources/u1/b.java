package u1;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17585c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f17586d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReentrantLock f17587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f17588b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final c c(String str) {
            return new c(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ReentrantLock d(String str) {
            ReentrantLock reentrantLock;
            synchronized (this) {
                try {
                    Map map = b.f17586d;
                    Object reentrantLock2 = map.get(str);
                    if (reentrantLock2 == null) {
                        reentrantLock2 = new ReentrantLock();
                        map.put(str, reentrantLock2);
                    }
                    reentrantLock = (ReentrantLock) reentrantLock2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return reentrantLock;
        }

        private a() {
        }
    }

    public b(String filename, boolean z10) {
        k.f(filename, "filename");
        a aVar = f17585c;
        this.f17587a = aVar.d(filename);
        this.f17588b = z10 ? aVar.c(filename) : null;
    }

    public final Object b(m8.a onLocked, l onLockError) {
        k.f(onLocked, "onLocked");
        k.f(onLockError, "onLockError");
        this.f17587a.lock();
        boolean z10 = false;
        try {
            c cVar = this.f17588b;
            if (cVar != null) {
                cVar.a();
            }
            z10 = true;
            try {
                Object objInvoke = onLocked.invoke();
                c cVar2 = this.f17588b;
                if (cVar2 != null) {
                    cVar2.b();
                }
                this.f17587a.unlock();
                return objInvoke;
            } catch (Throwable th) {
                c cVar3 = this.f17588b;
                if (cVar3 != null) {
                    cVar3.b();
                }
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (z10) {
                    throw th2;
                }
                onLockError.invoke(th2);
                throw new KotlinNothingValueException();
            } catch (Throwable th3) {
                this.f17587a.unlock();
                throw th3;
            }
        }
    }
}
