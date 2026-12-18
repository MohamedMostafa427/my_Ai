package androidx.window.layout;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5386a;

    public x(List displayFeatures) {
        kotlin.jvm.internal.j.f(displayFeatures, "displayFeatures");
        this.f5386a = displayFeatures;
    }

    public final List a() {
        return this.f5386a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.j.a(x.class, obj.getClass())) {
            return false;
        }
        return kotlin.jvm.internal.j.a(this.f5386a, ((x) obj).f5386a);
    }

    public int hashCode() {
        return this.f5386a.hashCode();
    }

    public String toString() {
        return kotlin.collections.k.U(this.f5386a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", 0, null, null, 56, null);
    }
}
