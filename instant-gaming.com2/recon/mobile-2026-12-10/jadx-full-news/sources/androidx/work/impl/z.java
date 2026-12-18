package androidx.work.impl;

import java.util.List;
import n2.s1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5880a = a.f5881a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f5881a = new a();

        private a() {
        }

        public static /* synthetic */ z c(a aVar, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = true;
            }
            return aVar.b(z10);
        }

        public final z a() {
            return c(this, false, 1, null);
        }

        public final z b(boolean z10) {
            a0 a0Var = new a0();
            return z10 ? new b0(a0Var) : a0Var;
        }
    }

    static z a() {
        return f5880a.a();
    }

    static z d(boolean z10) {
        return f5880a.b(z10);
    }

    y b(n2.z zVar);

    y c(n2.z zVar);

    boolean e(n2.z zVar);

    default y f(n2.m0 spec) {
        kotlin.jvm.internal.k.f(spec, "spec");
        return b(s1.a(spec));
    }

    List remove(String str);
}
