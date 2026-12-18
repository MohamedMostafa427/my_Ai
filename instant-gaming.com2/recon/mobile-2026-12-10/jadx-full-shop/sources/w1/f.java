package w1;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x1.b f17918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private w1.b.C0262b f17919b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void a(i iVar);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        Bundle a();
    }

    public f(x1.b impl) {
        kotlin.jvm.internal.j.f(impl, "impl");
        this.f17918a = impl;
    }

    public final Bundle a(String key) {
        kotlin.jvm.internal.j.f(key, "key");
        return this.f17918a.c(key);
    }

    public final b b(String key) {
        kotlin.jvm.internal.j.f(key, "key");
        return this.f17918a.d(key);
    }

    public final void c(String key, b provider) {
        kotlin.jvm.internal.j.f(key, "key");
        kotlin.jvm.internal.j.f(provider, "provider");
        this.f17918a.j(key, provider);
    }

    public final void d(Class clazz) {
        kotlin.jvm.internal.j.f(clazz, "clazz");
        if (!this.f17918a.e()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        w1.b.C0262b c0262b = this.f17919b;
        if (c0262b == null) {
            c0262b = new w1.b.C0262b(this);
        }
        this.f17919b = c0262b;
        try {
            clazz.getDeclaredConstructor(null);
            w1.b.C0262b c0262b2 = this.f17919b;
            if (c0262b2 != null) {
                String name = clazz.getName();
                kotlin.jvm.internal.j.e(name, "getName(...)");
                c0262b2.b(name);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
