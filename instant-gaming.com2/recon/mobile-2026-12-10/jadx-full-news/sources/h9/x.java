package h9;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class x implements f9.d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f9.d f13622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f13624c;

    public x(f9.d original) {
        kotlin.jvm.internal.k.f(original, "original");
        this.f13622a = original;
        this.f13623b = original.a() + '?';
        this.f13624c = n.a(original);
    }

    @Override // f9.d
    public String a() {
        return this.f13623b;
    }

    @Override // h9.c
    public Set b() {
        return this.f13624c;
    }

    @Override // f9.d
    public boolean c() {
        return true;
    }

    @Override // f9.d
    public int d(String name) {
        kotlin.jvm.internal.k.f(name, "name");
        return this.f13622a.d(name);
    }

    @Override // f9.d
    public f9.f e() {
        return this.f13622a.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && kotlin.jvm.internal.k.a(this.f13622a, ((x) obj).f13622a);
    }

    @Override // f9.d
    public int f() {
        return this.f13622a.f();
    }

    @Override // f9.d
    public String g(int i10) {
        return this.f13622a.g(i10);
    }

    @Override // f9.d
    public List getAnnotations() {
        return this.f13622a.getAnnotations();
    }

    @Override // f9.d
    public List h(int i10) {
        return this.f13622a.h(i10);
    }

    public int hashCode() {
        return this.f13622a.hashCode() * 31;
    }

    @Override // f9.d
    public f9.d i(int i10) {
        return this.f13622a.i(i10);
    }

    @Override // f9.d
    public boolean isInline() {
        return this.f13622a.isInline();
    }

    @Override // f9.d
    public boolean j(int i10) {
        return this.f13622a.j(i10);
    }

    public final f9.d k() {
        return this.f13622a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f13622a);
        sb.append('?');
        return sb.toString();
    }
}
