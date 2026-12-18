package a3;

import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p3.h f175a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue f177d = p3.l.g(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f180c;

        private b() {
        }

        static b a(Object obj, int i10, int i11) {
            b bVar;
            Queue queue = f177d;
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
            this.f180c = obj;
            this.f179b = i10;
            this.f178a = i11;
        }

        public void c() {
            Queue queue = f177d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f179b == bVar.f179b && this.f178a == bVar.f178a && this.f180c.equals(bVar.f180c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f178a * 31) + this.f179b) * 31) + this.f180c.hashCode();
        }
    }

    public m(long j10) {
        this.f175a = new a(j10);
    }

    public Object a(Object obj, int i10, int i11) {
        b bVarA = b.a(obj, i10, i11);
        Object objG = this.f175a.g(bVarA);
        bVarA.c();
        return objG;
    }

    public void b(Object obj, int i10, int i11, Object obj2) {
        this.f175a.k(b.a(obj, i10, i11), obj2);
    }
}
