package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import androidx.collection.u;
import androidx.lifecycle.n;
import androidx.lifecycle.o0;
import androidx.lifecycle.p0;
import androidx.lifecycle.q0;
import androidx.lifecycle.v;
import androidx.lifecycle.w;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class b extends androidx.loader.app.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f3991c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f3992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f3993b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a extends v implements androidx.loader.content.b.InterfaceC0048b {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f3994l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Bundle f3995m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final androidx.loader.content.b f3996n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private n f3997o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private C0046b f3998p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private androidx.loader.content.b f3999q;

        a(int i10, Bundle bundle, androidx.loader.content.b bVar, androidx.loader.content.b bVar2) {
            this.f3994l = i10;
            this.f3995m = bundle;
            this.f3996n = bVar;
            this.f3999q = bVar2;
            bVar.registerListener(i10, this);
        }

        @Override // androidx.loader.content.b.InterfaceC0048b
        public void a(androidx.loader.content.b bVar, Object obj) {
            if (b.f3991c) {
                toString();
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                n(obj);
            } else {
                boolean z10 = b.f3991c;
                l(obj);
            }
        }

        @Override // androidx.lifecycle.t
        protected void j() {
            if (b.f3991c) {
                toString();
            }
            this.f3996n.startLoading();
        }

        @Override // androidx.lifecycle.t
        protected void k() {
            if (b.f3991c) {
                toString();
            }
            this.f3996n.stopLoading();
        }

        @Override // androidx.lifecycle.t
        public void m(w wVar) {
            super.m(wVar);
            this.f3997o = null;
            this.f3998p = null;
        }

        @Override // androidx.lifecycle.v, androidx.lifecycle.t
        public void n(Object obj) {
            super.n(obj);
            androidx.loader.content.b bVar = this.f3999q;
            if (bVar != null) {
                bVar.reset();
                this.f3999q = null;
            }
        }

        androidx.loader.content.b o(boolean z10) {
            if (b.f3991c) {
                toString();
            }
            this.f3996n.cancelLoad();
            this.f3996n.abandon();
            C0046b c0046b = this.f3998p;
            if (c0046b != null) {
                m(c0046b);
                if (z10) {
                    c0046b.d();
                }
            }
            this.f3996n.unregisterListener(this);
            if ((c0046b == null || c0046b.c()) && !z10) {
                return this.f3996n;
            }
            this.f3996n.reset();
            return this.f3999q;
        }

        public void p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f3994l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f3995m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f3996n);
            this.f3996n.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f3998p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f3998p);
                this.f3998p.b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(q().dataToString(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(g());
        }

        androidx.loader.content.b q() {
            return this.f3996n;
        }

        void r() {
            n nVar = this.f3997o;
            C0046b c0046b = this.f3998p;
            if (nVar == null || c0046b == null) {
                return;
            }
            super.m(c0046b);
            h(nVar, c0046b);
        }

        androidx.loader.content.b s(n nVar, androidx.loader.app.a.InterfaceC0045a interfaceC0045a) {
            C0046b c0046b = new C0046b(this.f3996n, interfaceC0045a);
            h(nVar, c0046b);
            w wVar = this.f3998p;
            if (wVar != null) {
                m(wVar);
            }
            this.f3997o = nVar;
            this.f3998p = c0046b;
            return this.f3996n;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f3994l);
            sb.append(" : ");
            Class<?> cls = this.f3996n.getClass();
            sb.append(cls.getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(cls)));
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class C0046b implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.loader.content.b f4000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.loader.app.a.InterfaceC0045a f4001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4002c = false;

        C0046b(androidx.loader.content.b bVar, androidx.loader.app.a.InterfaceC0045a interfaceC0045a) {
            this.f4000a = bVar;
            this.f4001b = interfaceC0045a;
        }

        @Override // androidx.lifecycle.w
        public void a(Object obj) {
            if (b.f3991c) {
                Objects.toString(this.f4000a);
                this.f4000a.dataToString(obj);
            }
            this.f4002c = true;
            this.f4001b.onLoadFinished(this.f4000a, obj);
        }

        public void b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f4002c);
        }

        boolean c() {
            return this.f4002c;
        }

        void d() {
            if (this.f4002c) {
                if (b.f3991c) {
                    Objects.toString(this.f4000a);
                }
                this.f4001b.onLoaderReset(this.f4000a);
            }
        }

        public String toString() {
            return this.f4001b.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c extends o0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final p0.c f4003d = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private u f4004b = new u();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4005c = false;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        static class a implements p0.c {
            a() {
            }

            @Override // androidx.lifecycle.p0.c
            public o0 a(Class cls) {
                return new c();
            }
        }

        c() {
        }

        static c g(q0 q0Var) {
            return (c) new p0(q0Var, f4003d).a(c.class);
        }

        @Override // androidx.lifecycle.o0
        protected void d() {
            super.d();
            int iK = this.f4004b.k();
            for (int i10 = 0; i10 < iK; i10++) {
                ((a) this.f4004b.l(i10)).o(true);
            }
            this.f4004b.e();
        }

        public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f4004b.k() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f4004b.k(); i10++) {
                    a aVar = (a) this.f4004b.l(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f4004b.i(i10));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.p(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void f() {
            this.f4005c = false;
        }

        a h(int i10) {
            return (a) this.f4004b.g(i10);
        }

        boolean i() {
            return this.f4005c;
        }

        void j() {
            int iK = this.f4004b.k();
            for (int i10 = 0; i10 < iK; i10++) {
                ((a) this.f4004b.l(i10)).r();
            }
        }

        void k(int i10, a aVar) {
            this.f4004b.j(i10, aVar);
        }

        void l() {
            this.f4005c = true;
        }
    }

    b(n nVar, q0 q0Var) {
        this.f3992a = nVar;
        this.f3993b = c.g(q0Var);
    }

    private androidx.loader.content.b e(int i10, Bundle bundle, androidx.loader.app.a.InterfaceC0045a interfaceC0045a, androidx.loader.content.b bVar) {
        try {
            this.f3993b.l();
            androidx.loader.content.b bVarOnCreateLoader = interfaceC0045a.onCreateLoader(i10, bundle);
            if (bVarOnCreateLoader == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (bVarOnCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(bVarOnCreateLoader.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + bVarOnCreateLoader);
            }
            a aVar = new a(i10, bundle, bVarOnCreateLoader, bVar);
            if (f3991c) {
                aVar.toString();
            }
            this.f3993b.k(i10, aVar);
            this.f3993b.f();
            return aVar.s(this.f3992a, interfaceC0045a);
        } catch (Throwable th) {
            this.f3993b.f();
            throw th;
        }
    }

    @Override // androidx.loader.app.a
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f3993b.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public androidx.loader.content.b c(int i10, Bundle bundle, androidx.loader.app.a.InterfaceC0045a interfaceC0045a) {
        if (this.f3993b.i()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a aVarH = this.f3993b.h(i10);
        if (f3991c) {
            toString();
            Objects.toString(bundle);
        }
        if (aVarH == null) {
            return e(i10, bundle, interfaceC0045a, null);
        }
        if (f3991c) {
            aVarH.toString();
        }
        return aVarH.s(this.f3992a, interfaceC0045a);
    }

    @Override // androidx.loader.app.a
    public void d() {
        this.f3993b.j();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.f3992a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
