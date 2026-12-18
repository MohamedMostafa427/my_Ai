package r9;

import kotlin.jvm.internal.k;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0237a f17146d = new C0237a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteString f17147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ByteString f17148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ByteString f17149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ByteString f17150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ByteString f17151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ByteString f17152j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString f17153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteString f17154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17155c;

    /* JADX INFO: renamed from: r9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0237a {
        public /* synthetic */ C0237a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0237a() {
        }
    }

    static {
        ByteString.a aVar = ByteString.f16519e;
        f17147e = aVar.c(":");
        f17148f = aVar.c(":status");
        f17149g = aVar.c(":method");
        f17150h = aVar.c(":path");
        f17151i = aVar.c(":scheme");
        f17152j = aVar.c(":authority");
    }

    public a(ByteString name, ByteString value) {
        k.f(name, "name");
        k.f(value, "value");
        this.f17153a = name;
        this.f17154b = value;
        this.f17155c = name.t() + 32 + value.t();
    }

    public final ByteString a() {
        return this.f17153a;
    }

    public final ByteString b() {
        return this.f17154b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return k.a(this.f17153a, aVar.f17153a) && k.a(this.f17154b, aVar.f17154b);
    }

    public int hashCode() {
        return (this.f17153a.hashCode() * 31) + this.f17154b.hashCode();
    }

    public String toString() {
        return this.f17153a.w() + ": " + this.f17154b.w();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(String name, String value) {
        k.f(name, "name");
        k.f(value, "value");
        ByteString.a aVar = ByteString.f16519e;
        this(aVar.c(name), aVar.c(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(ByteString name, String value) {
        this(name, ByteString.f16519e.c(value));
        k.f(name, "name");
        k.f(value, "value");
    }
}
