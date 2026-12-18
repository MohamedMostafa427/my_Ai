package androidx.work;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f5540e = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f5542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f5543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f5544d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final C0076a f5545e = new C0076a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f5546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f5547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f5548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f5549d;

        /* JADX INFO: renamed from: androidx.work.i0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0076a {
            public /* synthetic */ C0076a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final a a(List ids) {
                kotlin.jvm.internal.k.f(ids, "ids");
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
            return f5545e.a(list);
        }

        public final a a(List ids) {
            kotlin.jvm.internal.k.f(ids, "ids");
            kotlin.collections.k.z(this.f5546a, ids);
            return this;
        }

        public final a b(List states) {
            kotlin.jvm.internal.k.f(states, "states");
            kotlin.collections.k.z(this.f5549d, states);
            return this;
        }

        public final a c(List tags) {
            kotlin.jvm.internal.k.f(tags, "tags");
            kotlin.collections.k.z(this.f5548c, tags);
            return this;
        }

        public final a d(List uniqueWorkNames) {
            kotlin.jvm.internal.k.f(uniqueWorkNames, "uniqueWorkNames");
            kotlin.collections.k.z(this.f5547b, uniqueWorkNames);
            return this;
        }

        public final i0 e() {
            if (this.f5546a.isEmpty() && this.f5547b.isEmpty() && this.f5548c.isEmpty() && this.f5549d.isEmpty()) {
                throw new IllegalArgumentException("Must specify ids, uniqueNames, tags or states when building a WorkQuery");
            }
            return new i0(this.f5546a, this.f5547b, this.f5548c, this.f5549d);
        }

        private a() {
            this.f5546a = new ArrayList();
            this.f5547b = new ArrayList();
            this.f5548c = new ArrayList();
            this.f5549d = new ArrayList();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    public i0(List ids, List uniqueWorkNames, List tags, List states) {
        kotlin.jvm.internal.k.f(ids, "ids");
        kotlin.jvm.internal.k.f(uniqueWorkNames, "uniqueWorkNames");
        kotlin.jvm.internal.k.f(tags, "tags");
        kotlin.jvm.internal.k.f(states, "states");
        this.f5541a = ids;
        this.f5542b = uniqueWorkNames;
        this.f5543c = tags;
        this.f5544d = states;
    }

    public final List a() {
        return this.f5541a;
    }

    public final List b() {
        return this.f5544d;
    }

    public final List c() {
        return this.f5543c;
    }

    public final List d() {
        return this.f5542b;
    }
}
