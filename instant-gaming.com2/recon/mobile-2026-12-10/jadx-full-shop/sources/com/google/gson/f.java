package com.google.gson;

import com.google.gson.internal.x;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public e c() {
        if (g()) {
            return (e) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public h e() {
        if (i()) {
            return (h) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public i f() {
        if (j()) {
            return (i) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public boolean g() {
        return this instanceof e;
    }

    public boolean h() {
        return this instanceof g;
    }

    public boolean i() {
        return this instanceof h;
    }

    public boolean j() {
        return this instanceof i;
    }

    public String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            j7.b bVar = new j7.b(x.b(sb));
            bVar.j0(Strictness.LENIENT);
            x.a(this, bVar);
            return sb.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
