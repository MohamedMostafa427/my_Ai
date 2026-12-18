package a3;

import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p3.h f171a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends p3.h {
        a(long j10) {
            super(j10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p3.h
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(b bVar, Object obj) {
            bVar.c();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue f173d = p3.l.g(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f176c;

        private b() {
        }

        static b a(Object obj, int i10, int i11) {
            b bVar;
            Queue queue = f173d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b();
            }
            bVar.b(obj, i10, i11);
            return bVar;
        }

        private void b(Object obj, int i10, int i11) {
            this.f176c = obj;
            this.f175b = i10;
            this.f174a = i11;
        }

        public void c() {
            Queue queue = f173d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f175b == bVar.f175b && this.f174a == bVar.f174a && this.f176c.equals(bVar.f176c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f174a * 31) + this.f175b) * 31) + this.f176c.hashCode();
        }
    }

    public m(long j10) {
        this.f171a = new a(j10);
    }

    public Object a(Object obj, int i10, int i11) {
        b bVarA = b.a(obj, i10, i11);
        Object objG = this.f171a.g(bVarA);
        bVarA.c();
        return objG;
    }

    public void b(Object obj, int i10, int i11, Object obj2) {
        this.f171a.k(b.a(obj, i10, i11), obj2);
    }
}
