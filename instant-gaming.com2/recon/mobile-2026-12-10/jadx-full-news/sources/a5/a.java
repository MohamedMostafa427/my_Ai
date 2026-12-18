package a5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import x4.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f281e = new C0012a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f285d;

    /* JADX INFO: renamed from: a5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0012a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f286a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f287b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f288c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f289d = "";

        C0012a() {
        }

        public C0012a a(c cVar) {
            this.f287b.add(cVar);
            return this;
        }

        public a b() {
            return new a(this.f286a, Collections.unmodifiableList(this.f287b), this.f288c, this.f289d);
        }

        public C0012a c(String str) {
            this.f289d = str;
            return this;
        }

        public C0012a d(b bVar) {
            this.f288c = bVar;
            return this;
        }

        public C0012a e(e eVar) {
            this.f286a = eVar;
            return this;
        }
    }

    a(e eVar, List list, b bVar, String str) {
        this.f282a = eVar;
        this.f283b = list;
        this.f284c = bVar;
        this.f285d = str;
    }

    public static C0012a e() {
        return new C0012a();
    }

    public String a() {
        return this.f285d;
    }

    public b b() {
        return this.f284c;
    }

    public List c() {
        return this.f283b;
    }

    public e d() {
        return this.f282a;
    }

    public byte[] f() {
        return m.a(this);
    }
}
