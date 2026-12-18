package h9;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k implements f9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f9.d f13595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f9.d f13596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f13597d;

    public /* synthetic */ k(String str, f9.d dVar, f9.d dVar2, kotlin.jvm.internal.f fVar) {
        this(str, dVar, dVar2);
    }

    @Override // f9.d
    public String a() {
        return this.f13594a;
    }

    @Override // f9.d
    public boolean c() {
        return f9.d.a.c(this);
    }

    @Override // f9.d
    public int d(String name) {
        kotlin.jvm.internal.k.f(name, "name");
        Integer numQ = kotlin.text.f.q(name);
        if (numQ != null) {
            return numQ.intValue();
        }
        throw new IllegalArgumentException(name + " is not a valid map index");
    }

    @Override // f9.d
    public f9.f e() {
        return f9.g.c.f13410a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.k.a(a(), kVar.a()) && kotlin.jvm.internal.k.a(this.f13595b, kVar.f13595b) && kotlin.jvm.internal.k.a(this.f13596c, kVar.f13596c);
    }

    @Override // f9.d
    public int f() {
        return this.f13597d;
    }

    @Override // f9.d
    public String g(int i10) {
        return String.valueOf(i10);
    }

    @Override // f9.d
    public List getAnnotations() {
        return f9.d.a.a(this);
    }

    @Override // f9.d
    public List h(int i10) {
        if (i10 >= 0) {
            return kotlin.collections.k.l();
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + a() + " expects only non-negative indices").toString());
    }

    public int hashCode() {
        return (((a().hashCode() * 31) + this.f13595b.hashCode()) * 31) + this.f13596c.hashCode();
    }

    @Override // f9.d
    public f9.d i(int i10) {
        if (i10 >= 0) {
            int i11 = i10 % 2;
            if (i11 == 0) {
                return this.f13595b;
            }
            if (i11 == 1) {
                return this.f13596c;
            }
            throw new IllegalStateException("Unreached");
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + a() + " expects only non-negative indices").toString());
    }

    @Override // f9.d
    public boolean isInline() {
        return f9.d.a.b(this);
    }

    @Override // f9.d
    public boolean j(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + a() + " expects only non-negative indices").toString());
    }

    public String toString() {
        return a() + '(' + this.f13595b + ", " + this.f13596c + ')';
    }

    private k(String str, f9.d dVar, f9.d dVar2) {
        this.f13594a = str;
        this.f13595b = dVar;
        this.f13596c = dVar2;
        this.f13597d = 2;
    }
}
