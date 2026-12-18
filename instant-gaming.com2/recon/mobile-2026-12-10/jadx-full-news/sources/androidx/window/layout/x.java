package androidx.window.layout;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5391a;

    public x(List displayFeatures) {
        kotlin.jvm.internal.k.f(displayFeatures, "displayFeatures");
        this.f5391a = displayFeatures;
    }

    public final List a() {
        return this.f5391a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.k.a(x.class, obj.getClass())) {
            return false;
        }
        return kotlin.jvm.internal.k.a(this.f5391a, ((x) obj).f5391a);
    }

    public int hashCode() {
        return this.f5391a.hashCode();
    }

    public String toString() {
        return kotlin.collections.k.U(this.f5391a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", 0, null, null, 56, null);
    }
}
