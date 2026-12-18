package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f3941b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o1.a.c f3942c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o1.d f3943a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ p0 b(b bVar, r0 r0Var, c cVar, o1.a aVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                cVar = p1.h.f16559a.b(r0Var);
            }
            if ((i10 & 4) != 0) {
                aVar = p1.h.f16559a.a(r0Var);
            }
            return bVar.a(r0Var, cVar, aVar);
        }

        public final p0 a(r0 owner, c factory, o1.a extras) {
            kotlin.jvm.internal.k.f(owner, "owner");
            kotlin.jvm.internal.k.f(factory, "factory");
            kotlin.jvm.internal.k.f(extras, "extras");
            return new p0(owner.getViewModelStore(), factory, extras);
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3948a = a.f3949a;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f3949a = new a();

            private a() {
            }
        }

        default o0 a(Class modelClass) {
            kotlin.jvm.internal.k.f(modelClass, "modelClass");
            return p1.h.f16559a.d();
        }

        default o0 b(Class modelClass, o1.a extras) {
            kotlin.jvm.internal.k.f(modelClass, "modelClass");
            kotlin.jvm.internal.k.f(extras, "extras");
            return a(modelClass);
        }

        default o0 c(s8.c modelClass, o1.a extras) {
            kotlin.jvm.internal.k.f(modelClass, "modelClass");
            kotlin.jvm.internal.k.f(extras, "extras");
            return b(l8.a.a(modelClass), extras);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class d implements c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static d f3951c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f3950b = new a(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final o1.a.c f3952d = p0.f3942c;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final d a() {
                if (d.f3951c == null) {
                    d.f3951c = new d();
                }
                d dVar = d.f3951c;
                kotlin.jvm.internal.k.c(dVar);
                return dVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.p0.c
        public o0 a(Class modelClass) {
            kotlin.jvm.internal.k.f(modelClass, "modelClass");
            return p1.b.f16554a.a(modelClass);
        }

        @Override // androidx.lifecycle.p0.c
        public o0 b(Class modelClass, o1.a extras) {
            kotlin.jvm.internal.k.f(modelClass, "modelClass");
            kotlin.jvm.internal.k.f(extras, "extras");
            return a(modelClass);
        }

        @Override // androidx.lifecycle.p0.c
        public o0 c(s8.c modelClass, o1.a extras) {
            kotlin.jvm.internal.k.f(modelClass, "modelClass");
            kotlin.jvm.internal.k.f(extras, "extras");
            return b(l8.a.a(modelClass), extras);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class e {
        public abstract void d(o0 o0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class f implements o1.a.c {
    }

    static {
        o1.a.C0208a c0208a = o1.a.f15918b;
        f3942c = new f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p0(q0 store, c factory) {
        this(store, factory, null, 4, null);
        kotlin.jvm.internal.k.f(store, "store");
        kotlin.jvm.internal.k.f(factory, "factory");
    }

    public o0 a(Class modelClass) {
        kotlin.jvm.internal.k.f(modelClass, "modelClass");
        return c(l8.a.c(modelClass));
    }

    public final o0 b(String key, s8.c modelClass) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(modelClass, "modelClass");
        return this.f3943a.d(modelClass, key);
    }

    public final o0 c(s8.c modelClass) {
        kotlin.jvm.internal.k.f(modelClass, "modelClass");
        return o1.d.e(this.f3943a, modelClass, null, 2, null);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final C0044a f3944f = new C0044a(null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static a f3945g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final o1.a.c f3946h;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Application f3947e;

        /* JADX INFO: renamed from: androidx.lifecycle.p0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0044a {
            public /* synthetic */ C0044a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final a a(Application application) {
                kotlin.jvm.internal.k.f(application, "application");
                if (a.f3945g == null) {
                    a.f3945g = new a(application);
                }
                a aVar = a.f3945g;
                kotlin.jvm.internal.k.c(aVar);
                return aVar;
            }

            private C0044a() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class b implements o1.a.c {
        }

        static {
            o1.a.C0208a c0208a = o1.a.f15918b;
            f3946h = new b();
        }

        private a(Application application, int i10) {
            this.f3947e = application;
        }

        private final o0 h(Class cls, Application application) {
            if (!androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                o0 o0Var = (o0) cls.getConstructor(Application.class).newInstance(application);
                kotlin.jvm.internal.k.c(o0Var);
                return o0Var;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }

        @Override // androidx.lifecycle.p0.d, androidx.lifecycle.p0.c
        public o0 a(Class modelClass) {
            kotlin.jvm.internal.k.f(modelClass, "modelClass");
            Application application = this.f3947e;
            if (application != null) {
                return h(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.p0.d, androidx.lifecycle.p0.c
        public o0 b(Class modelClass, o1.a extras) {
            kotlin.jvm.internal.k.f(modelClass, "modelClass");
            kotlin.jvm.internal.k.f(extras, "extras");
            if (this.f3947e != null) {
                return a(modelClass);
            }
            Application application = (Application) extras.a(f3946h);
            if (application != null) {
                return h(modelClass, application);
            }
            if (androidx.lifecycle.a.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.a(modelClass);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            kotlin.jvm.internal.k.f(application, "application");
        }
    }

    private p0(o1.d dVar) {
        this.f3943a = dVar;
    }

    public /* synthetic */ p0(q0 q0Var, c cVar, o1.a aVar, int i10, kotlin.jvm.internal.f fVar) {
        this(q0Var, cVar, (i10 & 4) != 0 ? o1.a.b.f15920c : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p0(q0 store, c factory, o1.a defaultCreationExtras) {
        this(new o1.d(store, factory, defaultCreationExtras));
        kotlin.jvm.internal.k.f(store, "store");
        kotlin.jvm.internal.k.f(factory, "factory");
        kotlin.jvm.internal.k.f(defaultCreationExtras, "defaultCreationExtras");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p0(r0 owner) {
        kotlin.jvm.internal.k.f(owner, "owner");
        q0 viewModelStore = owner.getViewModelStore();
        p1.h hVar = p1.h.f16559a;
        this(viewModelStore, hVar.b(owner), hVar.a(owner));
    }
}
