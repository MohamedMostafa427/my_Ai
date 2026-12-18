package a5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import x4.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f276e = new C0012a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f280d;

    /* JADX INFO: renamed from: a5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0012a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f281a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f282b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f283c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f284d = "";

        C0012a() {
        }

        public C0012a a(c cVar) {
            this.f282b.add(cVar);
            return this;
        }

        public a b() {
            return new a(this.f281a, Collections.unmodifiableList(this.f282b), this.f283c, this.f284d);
        }

        public C0012a c(String str) {
            this.f284d = str;
            return this;
        }

        public C0012a d(b bVar) {
            this.f283c = bVar;
            return this;
        }

        public C0012a e(e eVar) {
            this.f281a = eVar;
            return this;
        }
    }

    a(e eVar, List list, b bVar, String str) {
        this.f277a = eVar;
        this.f278b = list;
        this.f279c = bVar;
        this.f280d = str;
    }

    public static C0012a e() {
        return new C0012a();
    }

    public String a() {
        return this.f280d;
    }

    public b b() {
        return this.f279c;
    }

    public List c() {
        return this.f278b;
    }

    public e d() {
        return this.f277a;
    }

    public byte[] f() {
        return m.a(this);
    }
}
