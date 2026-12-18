package h9;

import java.util.List;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class w implements f9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f9.c f13638b;

    public w(String serialName, f9.c kind) {
        kotlin.jvm.internal.j.f(serialName, "serialName");
        kotlin.jvm.internal.j.f(kind, "kind");
        this.f13637a = serialName;
        this.f13638b = kind;
    }

    private final Void b() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // f9.d
    public String a() {
        return this.f13637a;
    }

    @Override // f9.d
    public boolean c() {
        return f9.d.a.c(this);
    }

    @Override // f9.d
    public int d(String name) {
        kotlin.jvm.internal.j.f(name, "name");
        b();
        throw new KotlinNothingValueException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.j.a(a(), wVar.a()) && kotlin.jvm.internal.j.a(e(), wVar.e());
    }

    @Override // f9.d
    public int f() {
        return 0;
    }

    @Override // f9.d
    public String g(int i10) {
        b();
        throw new KotlinNothingValueException();
    }

    @Override // f9.d
    public List getAnnotations() {
        return f9.d.a.a(this);
    }

    @Override // f9.d
    public List h(int i10) {
        b();
        throw new KotlinNothingValueException();
    }

    public int hashCode() {
        return a().hashCode() + (e().hashCode() * 31);
    }

    @Override // f9.d
    public f9.d i(int i10) {
        b();
        throw new KotlinNothingValueException();
    }

    @Override // f9.d
    public boolean isInline() {
        return f9.d.a.b(this);
    }

    @Override // f9.d
    public boolean j(int i10) {
        b();
        throw new KotlinNothingValueException();
    }

    @Override // f9.d
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public f9.c e() {
        return this.f13638b;
    }

    public String toString() {
        return "PrimitiveDescriptor(" + a() + ')';
    }
}
