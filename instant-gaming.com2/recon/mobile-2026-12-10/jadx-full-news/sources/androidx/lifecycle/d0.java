package androidx.lifecycle;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f3891c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f3892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m1.b f3893b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
            kotlin.jvm.internal.k.c(classLoader);
            bundle.setClassLoader(classLoader);
            return new d0(w1.c.g(w1.c.a(bundle)));
        }

        private a() {
        }
    }

    public d0(Map initialState) {
        kotlin.jvm.internal.k.f(initialState, "initialState");
        this.f3892a = new LinkedHashMap();
        this.f3893b = new m1.b(initialState);
    }

    public final w1.f.b a() {
        return this.f3893b.b();
    }

    public d0() {
        this.f3892a = new LinkedHashMap();
        this.f3893b = new m1.b(null, 1, null);
    }
}
