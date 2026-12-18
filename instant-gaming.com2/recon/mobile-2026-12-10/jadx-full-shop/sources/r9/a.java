package r9;

import kotlin.jvm.internal.j;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0238a f17162d = new C0238a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteString f17163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ByteString f17164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ByteString f17165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ByteString f17166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ByteString f17167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ByteString f17168j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString f17169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteString f17170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17171c;

    /* JADX INFO: renamed from: r9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0238a {
        public /* synthetic */ C0238a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0238a() {
        }
    }

    static {
        ByteString.a aVar = ByteString.f16535e;
        f17163e = aVar.c(":");
        f17164f = aVar.c(":status");
        f17165g = aVar.c(":method");
        f17166h = aVar.c(":path");
        f17167i = aVar.c(":scheme");
        f17168j = aVar.c(":authority");
    }

    public a(ByteString name, ByteString value) {
        j.f(name, "name");
        j.f(value, "value");
        this.f17169a = name;
        this.f17170b = value;
        this.f17171c = name.t() + 32 + value.t();
    }

    public final ByteString a() {
        return this.f17169a;
    }

    public final ByteString b() {
        return this.f17170b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.f17169a, aVar.f17169a) && j.a(this.f17170b, aVar.f17170b);
    }

    public int hashCode() {
        return (this.f17169a.hashCode() * 31) + this.f17170b.hashCode();
    }

    public String toString() {
        return this.f17169a.w() + ": " + this.f17170b.w();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(String name, String value) {
        j.f(name, "name");
        j.f(value, "value");
        ByteString.a aVar = ByteString.f16535e;
        this(aVar.c(name), aVar.c(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(ByteString name, String value) {
        this(name, ByteString.f16535e.c(value));
        j.f(name, "name");
        j.f(value, "value");
    }
}
