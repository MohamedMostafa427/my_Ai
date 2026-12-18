package u1;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17600c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f17601d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReentrantLock f17602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f17603b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
                    Map map = b.f17601d;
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
        j.f(filename, "filename");
        a aVar = f17600c;
        this.f17602a = aVar.d(filename);
        this.f17603b = z10 ? aVar.c(filename) : null;
    }

    public final Object b(m8.a onLocked, l onLockError) {
        j.f(onLocked, "onLocked");
        j.f(onLockError, "onLockError");
        this.f17602a.lock();
        boolean z10 = false;
        try {
            c cVar = this.f17603b;
            if (cVar != null) {
                cVar.a();
            }
            z10 = true;
            try {
                Object objInvoke = onLocked.invoke();
                c cVar2 = this.f17603b;
                if (cVar2 != null) {
                    cVar2.b();
                }
                this.f17602a.unlock();
                return objInvoke;
            } catch (Throwable th) {
                c cVar3 = this.f17603b;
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
                this.f17602a.unlock();
                throw th3;
            }
        }
    }
}
