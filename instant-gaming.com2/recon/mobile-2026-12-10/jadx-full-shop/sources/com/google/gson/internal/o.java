package com.google.gson.internal;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements com.google.gson.l, Cloneable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o f12419k = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f12420a = -1.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12421c = 136;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12422e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f12423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f12424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f12425j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile com.google.gson.k f12426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f12427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f12428c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Gson f12429d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ TypeToken f12430e;

        a(boolean z10, boolean z11, Gson gson, TypeToken typeToken) {
            this.f12427b = z10;
            this.f12428c = z11;
            this.f12429d = gson;
            this.f12430e = typeToken;
        }

        private com.google.gson.k e() {
            com.google.gson.k kVar = this.f12426a;
            if (kVar != null) {
                return kVar;
            }
            com.google.gson.k delegateAdapter = this.f12429d.getDelegateAdapter(o.this, this.f12430e);
            this.f12426a = delegateAdapter;
            return delegateAdapter;
        }

        @Override // com.google.gson.k
        public Object b(j7.a aVar) throws IOException {
            if (!this.f12427b) {
                return e().b(aVar);
            }
            aVar.N0();
            return null;
        }

        @Override // com.google.gson.k
        public void d(j7.b bVar, Object obj) throws IOException {
            if (this.f12428c) {
                bVar.J();
            } else {
                e().d(bVar, obj);
            }
        }
    }

    public o() {
        List list = Collections.EMPTY_LIST;
        this.f12424i = list;
        this.f12425j = list;
    }

    private static boolean h(Class cls) {
        return cls.isMemberClass() && !i7.a.n(cls);
    }

    private boolean i(g7.d dVar) {
        if (dVar != null) {
            return this.f12420a >= dVar.value();
        }
        return true;
    }

    private boolean j(g7.e eVar) {
        if (eVar != null) {
            return this.f12420a < eVar.value();
        }
        return true;
    }

    private boolean k(g7.d dVar, g7.e eVar) {
        return i(dVar) && j(eVar);
    }

    @Override // com.google.gson.l
    public com.google.gson.k d(Gson gson, TypeToken typeToken) {
        Class rawType = typeToken.getRawType();
        boolean zF = f(rawType, true);
        boolean zF2 = f(rawType, false);
        if (zF || zF2) {
            return new a(zF2, zF, gson, typeToken);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public o clone() {
        try {
            return (o) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean f(Class cls, boolean z10) {
        if (this.f12420a != -1.0d && !k((g7.d) cls.getAnnotation(g7.d.class), (g7.e) cls.getAnnotation(g7.e.class))) {
            return true;
        }
        if (!this.f12422e && h(cls)) {
            return true;
        }
        if (!z10 && !Enum.class.isAssignableFrom(cls) && i7.a.l(cls)) {
            return true;
        }
        Iterator it = (z10 ? this.f12424i : this.f12425j).iterator();
        if (!it.hasNext()) {
            return false;
        }
        android.support.v4.media.a.a(it.next());
        throw null;
    }

    public boolean g(Field field, boolean z10) {
        g7.a aVar;
        if ((this.f12421c & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f12420a != -1.0d && !k((g7.d) field.getAnnotation(g7.d.class), (g7.e) field.getAnnotation(g7.e.class))) || field.isSynthetic()) {
            return true;
        }
        if ((this.f12423h && ((aVar = (g7.a) field.getAnnotation(g7.a.class)) == null || (!z10 ? aVar.deserialize() : aVar.serialize()))) || f(field.getType(), z10)) {
            return true;
        }
        List list = z10 ? this.f12424i : this.f12425j;
        if (list.isEmpty()) {
            return false;
        }
        new com.google.gson.a(field);
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return false;
        }
        android.support.v4.media.a.a(it.next());
        throw null;
    }
}
