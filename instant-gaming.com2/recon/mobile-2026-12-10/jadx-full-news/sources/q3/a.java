package q3;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f16845a = new C0230a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements d {
        b() {
        }

        @Override // q3.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c implements g {
        c() {
        }

        @Override // q3.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            list.clear();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface d {
        Object a();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class e implements p0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f16846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f16847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p0.d f16848c;

        e(p0.d dVar, d dVar2, g gVar) {
            this.f16848c = dVar;
            this.f16846a = dVar2;
            this.f16847b = gVar;
        }

        @Override // p0.d
        public boolean a(Object obj) {
            if (obj instanceof f) {
                ((f) obj).b().b(true);
            }
            this.f16847b.a(obj);
            return this.f16848c.a(obj);
        }

        @Override // p0.d
        public Object b() {
            Object objB = this.f16848c.b();
            if (objB == null) {
                objB = this.f16846a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    objB.getClass().toString();
                }
            }
            if (objB instanceof f) {
                ((f) objB).b().b(false);
            }
            return objB;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface f {
        q3.c b();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface g {
        void a(Object obj);
    }

    private static p0.d a(p0.d dVar, d dVar2) {
        return b(dVar, dVar2, c());
    }

    private static p0.d b(p0.d dVar, d dVar2, g gVar) {
        return new e(dVar, dVar2, gVar);
    }

    private static g c() {
        return f16845a;
    }

    public static p0.d d(int i10, d dVar) {
        return a(new p0.f(i10), dVar);
    }

    public static p0.d e() {
        return f(20);
    }

    public static p0.d f(int i10) {
        return b(new p0.f(i10), new b(), new c());
    }

    /* JADX INFO: renamed from: q3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0230a implements g {
        C0230a() {
        }

        @Override // q3.a.g
        public void a(Object obj) {
        }
    }
}
