package androidx.lifecycle;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f3886c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f3887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m1.b f3888b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final d0 a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                return new d0();
            }
            ClassLoader classLoader = d0.class.getClassLoader();
            kotlin.jvm.internal.j.c(classLoader);
            bundle.setClassLoader(classLoader);
            return new d0(w1.c.g(w1.c.a(bundle)));
        }

        private a() {
        }
    }

    public d0(Map initialState) {
        kotlin.jvm.internal.j.f(initialState, "initialState");
        this.f3887a = new LinkedHashMap();
        this.f3888b = new m1.b(initialState);
    }

    public final w1.f.b a() {
        return this.f3888b.b();
    }

    public d0() {
        this.f3887a = new LinkedHashMap();
        this.f3888b = new m1.b(null, 1, null);
    }
}
