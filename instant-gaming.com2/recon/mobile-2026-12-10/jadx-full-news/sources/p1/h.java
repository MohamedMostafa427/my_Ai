package p1;

import androidx.lifecycle.o0;
import androidx.lifecycle.p0;
import androidx.lifecycle.r0;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f16559a = new h();

    private h() {
    }

    public final o1.a a(r0 owner) {
        k.f(owner, "owner");
        return owner instanceof androidx.lifecycle.i ? ((androidx.lifecycle.i) owner).getDefaultViewModelCreationExtras() : o1.a.b.f15920c;
    }

    public final p0.c b(r0 owner) {
        k.f(owner, "owner");
        return owner instanceof androidx.lifecycle.i ? ((androidx.lifecycle.i) owner).getDefaultViewModelProviderFactory() : a.f16553b;
    }

    public final String c(s8.c modelClass) {
        k.f(modelClass, "modelClass");
        String strA = i.a(modelClass);
        if (strA == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + strA;
    }

    public final o0 d() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
