package w1;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17921c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x1.b f17922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f17923b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final z7.m c(i iVar) {
            iVar.getLifecycle().a(new b(iVar));
            return z7.m.f18844a;
        }

        public final h b(final i owner) {
            kotlin.jvm.internal.j.f(owner, "owner");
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
        return f17921c.b(iVar);
    }

    public final f b() {
        return this.f17923b;
    }

    public final void c() {
        this.f17922a.f();
    }

    public final void d(Bundle bundle) {
        this.f17922a.h(bundle);
    }

    public final void e(Bundle outBundle) {
        kotlin.jvm.internal.j.f(outBundle, "outBundle");
        this.f17922a.i(outBundle);
    }

    private h(x1.b bVar) {
        this.f17922a = bVar;
        this.f17923b = new f(bVar);
    }
}
