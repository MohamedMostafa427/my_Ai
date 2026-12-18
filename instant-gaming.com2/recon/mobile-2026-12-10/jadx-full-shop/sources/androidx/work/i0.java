package androidx.work;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f5535e = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f5537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f5538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f5539d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final C0076a f5540e = new C0076a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f5541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f5542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f5543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f5544d;

        /* JADX INFO: renamed from: androidx.work.i0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0076a {
            public /* synthetic */ C0076a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final a a(List ids) {
                kotlin.jvm.internal.j.f(ids, "ids");
                a aVar = new a(null);
                aVar.a(ids);
                return aVar;
            }

            private C0076a() {
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static final a f(List list) {
            return f5540e.a(list);
        }

        public final a a(List ids) {
            kotlin.jvm.internal.j.f(ids, "ids");
            kotlin.collections.k.z(this.f5541a, ids);
            return this;
        }

        public final a b(List states) {
            kotlin.jvm.internal.j.f(states, "states");
            kotlin.collections.k.z(this.f5544d, states);
            return this;
        }

        public final a c(List tags) {
            kotlin.jvm.internal.j.f(tags, "tags");
            kotlin.collections.k.z(this.f5543c, tags);
            return this;
        }

        public final a d(List uniqueWorkNames) {
            kotlin.jvm.internal.j.f(uniqueWorkNames, "uniqueWorkNames");
            kotlin.collections.k.z(this.f5542b, uniqueWorkNames);
            return this;
        }

        public final i0 e() {
            if (this.f5541a.isEmpty() && this.f5542b.isEmpty() && this.f5543c.isEmpty() && this.f5544d.isEmpty()) {
                throw new IllegalArgumentException("Must specify ids, uniqueNames, tags or states when building a WorkQuery");
            }
            return new i0(this.f5541a, this.f5542b, this.f5543c, this.f5544d);
        }

        private a() {
            this.f5541a = new ArrayList();
            this.f5542b = new ArrayList();
            this.f5543c = new ArrayList();
            this.f5544d = new ArrayList();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    public i0(List ids, List uniqueWorkNames, List tags, List states) {
        kotlin.jvm.internal.j.f(ids, "ids");
        kotlin.jvm.internal.j.f(uniqueWorkNames, "uniqueWorkNames");
        kotlin.jvm.internal.j.f(tags, "tags");
        kotlin.jvm.internal.j.f(states, "states");
        this.f5536a = ids;
        this.f5537b = uniqueWorkNames;
        this.f5538c = tags;
        this.f5539d = states;
    }

    public final List a() {
        return this.f5536a;
    }

    public final List b() {
        return this.f5539d;
    }

    public final List c() {
        return this.f5538c;
    }

    public final List d() {
        return this.f5537b;
    }
}
