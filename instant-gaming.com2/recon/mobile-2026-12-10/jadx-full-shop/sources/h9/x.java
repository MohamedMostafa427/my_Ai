package h9;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class x implements f9.d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f9.d f13639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f13641c;

    public x(f9.d original) {
        kotlin.jvm.internal.j.f(original, "original");
        this.f13639a = original;
        this.f13640b = original.a() + '?';
        this.f13641c = n.a(original);
    }

    @Override // f9.d
    public String a() {
        return this.f13640b;
    }

    @Override // h9.c
    public Set b() {
        return this.f13641c;
    }

    @Override // f9.d
    public boolean c() {
        return true;
    }

    @Override // f9.d
    public int d(String name) {
        kotlin.jvm.internal.j.f(name, "name");
        return this.f13639a.d(name);
    }

    @Override // f9.d
    public f9.f e() {
        return this.f13639a.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && kotlin.jvm.internal.j.a(this.f13639a, ((x) obj).f13639a);
    }

    @Override // f9.d
    public int f() {
        return this.f13639a.f();
    }

    @Override // f9.d
    public String g(int i10) {
        return this.f13639a.g(i10);
    }

    @Override // f9.d
    public List getAnnotations() {
        return this.f13639a.getAnnotations();
    }

    @Override // f9.d
    public List h(int i10) {
        return this.f13639a.h(i10);
    }

    public int hashCode() {
        return this.f13639a.hashCode() * 31;
    }

    @Override // f9.d
    public f9.d i(int i10) {
        return this.f13639a.i(i10);
    }

    @Override // f9.d
    public boolean isInline() {
        return this.f13639a.isInline();
    }

    @Override // f9.d
    public boolean j(int i10) {
        return this.f13639a.j(i10);
    }

    public final f9.d k() {
        return this.f13639a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f13639a);
        sb.append('?');
        return sb.toString();
    }
}
