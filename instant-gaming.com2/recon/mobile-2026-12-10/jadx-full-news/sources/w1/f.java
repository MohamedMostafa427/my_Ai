package w1;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x1.b f17903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private w1.b.C0261b f17904b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void a(i iVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        Bundle a();
    }

    public f(x1.b impl) {
        kotlin.jvm.internal.k.f(impl, "impl");
        this.f17903a = impl;
    }

    public final Bundle a(String key) {
        kotlin.jvm.internal.k.f(key, "key");
        return this.f17903a.c(key);
    }

    public final b b(String key) {
        kotlin.jvm.internal.k.f(key, "key");
        return this.f17903a.d(key);
    }

    public final void c(String key, b provider) {
        kotlin.jvm.internal.k.f(key, "key");
        kotlin.jvm.internal.k.f(provider, "provider");
        this.f17903a.j(key, provider);
    }

    public final void d(Class clazz) {
        kotlin.jvm.internal.k.f(clazz, "clazz");
        if (!this.f17903a.e()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        w1.b.C0261b c0261b = this.f17904b;
        if (c0261b == null) {
            c0261b = new w1.b.C0261b(this);
        }
        this.f17904b = c0261b;
        try {
            clazz.getDeclaredConstructor(null);
            w1.b.C0261b c0261b2 = this.f17904b;
            if (c0261b2 != null) {
                String name = clazz.getName();
                kotlin.jvm.internal.k.e(name, "getName(...)");
                c0261b2.b(name);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
