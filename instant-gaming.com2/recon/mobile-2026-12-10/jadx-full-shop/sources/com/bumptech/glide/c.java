package com.bumptech.glide;

import android.content.Context;
import i3.o;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import x2.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.engine.h f6643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private x2.d f6644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x2.b f6645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private y2.h f6646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private z2.a f6647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private z2.a f6648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y2.a.InterfaceC0273a f6649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private y2.i f6650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i3.c f6651k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private o.b f6654n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private z2.a f6655o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6656p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f6657q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f6641a = new androidx.collection.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.e.a f6642b = new com.bumptech.glide.e.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6652l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.bumptech.glide.b.a f6653m = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements com.bumptech.glide.b.a {
        a() {
        }

        @Override // com.bumptech.glide.b.a
        public l3.e build() {
            return new l3.e();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0102c {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class d {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class e {
    }

    com.bumptech.glide.b a(Context context, List list, j3.a aVar) {
        if (this.f6647g == null) {
            this.f6647g = z2.a.p();
        }
        if (this.f6648h == null) {
            this.f6648h = z2.a.n();
        }
        if (this.f6655o == null) {
            this.f6655o = z2.a.e();
        }
        if (this.f6650j == null) {
            this.f6650j = new y2.i.a(context).a();
        }
        if (this.f6651k == null) {
            this.f6651k = new i3.e();
        }
        if (this.f6644d == null) {
            int iB = this.f6650j.b();
            if (iB > 0) {
                this.f6644d = new j(iB);
            } else {
                this.f6644d = new x2.e();
            }
        }
        if (this.f6645e == null) {
            this.f6645e = new x2.i(this.f6650j.a());
        }
        if (this.f6646f == null) {
            this.f6646f = new y2.g(this.f6650j.d());
        }
        if (this.f6649i == null) {
            this.f6649i = new y2.f(context);
        }
        if (this.f6643c == null) {
            this.f6643c = new com.bumptech.glide.load.engine.h(this.f6646f, this.f6649i, this.f6648h, this.f6647g, z2.a.x(), this.f6655o, this.f6656p);
        }
        List list2 = this.f6657q;
        if (list2 == null) {
            this.f6657q = Collections.EMPTY_LIST;
        } else {
            this.f6657q = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.b(context, this.f6643c, this.f6646f, this.f6644d, this.f6645e, new o(this.f6654n), this.f6651k, this.f6652l, this.f6653m, this.f6641a, this.f6657q, list, aVar, this.f6642b.b());
    }

    void b(o.b bVar) {
        this.f6654n = bVar;
    }
}
