package q3;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f16861a = new C0231a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements d {
        b() {
        }

        @Override // q3.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements g {
        c() {
        }

        @Override // q3.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            list.clear();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface d {
        Object a();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class e implements p0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f16862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f16863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p0.d f16864c;

        e(p0.d dVar, d dVar2, g gVar) {
            this.f16864c = dVar;
            this.f16862a = dVar2;
            this.f16863b = gVar;
        }

        @Override // p0.d
        public boolean a(Object obj) {
            if (obj instanceof f) {
                ((f) obj).b().b(true);
            }
            this.f16863b.a(obj);
            return this.f16864c.a(obj);
        }

        @Override // p0.d
        public Object b() {
            Object objB = this.f16864c.b();
            if (objB == null) {
                objB = this.f16862a.a();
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface f {
        q3.c b();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        return f16861a;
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
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class C0231a implements g {
        C0231a() {
        }

        @Override // q3.a.g
        public void a(Object obj) {
        }
    }
}
