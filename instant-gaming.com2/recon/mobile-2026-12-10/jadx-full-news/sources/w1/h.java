package w1;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17906c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x1.b f17907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f17908b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final z7.m c(i iVar) {
            iVar.getLifecycle().a(new b(iVar));
            return z7.m.f18828a;
        }

        public final h b(final i owner) {
            kotlin.jvm.internal.k.f(owner, "owner");
            return new h(new x1.b(owner, new m8.a() { // from class: w1.g
                @Override // m8.a
                public final Object invoke() {
                    return h.a.c(owner);
                }
            }), null);
        }

        private a() {
        }
    }

    public /* synthetic */ h(x1.b bVar, kotlin.jvm.internal.f fVar) {
        this(bVar);
    }

    public static final h a(i iVar) {
        return f17906c.b(iVar);
    }

    public final f b() {
        return this.f17908b;
    }

    public final void c() {
        this.f17907a.f();
    }

    public final void d(Bundle bundle) {
        this.f17907a.h(bundle);
    }

    public final void e(Bundle outBundle) {
        kotlin.jvm.internal.k.f(outBundle, "outBundle");
        this.f17907a.i(outBundle);
    }

    private h(x1.b bVar) {
        this.f17907a = bVar;
        this.f17908b = new f(bVar);
    }
}
