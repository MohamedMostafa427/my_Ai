package com.bumptech.glide;

import android.content.Context;
import i3.o;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import x2.j;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.engine.h f6630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private x2.d f6631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x2.b f6632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private y2.h f6633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private z2.a f6634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private z2.a f6635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y2.a.InterfaceC0272a f6636i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private y2.i f6637j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i3.c f6638k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private o.b f6641n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private z2.a f6642o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6643p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f6644q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f6628a = new androidx.collection.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.e.a f6629b = new com.bumptech.glide.e.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6639l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.bumptech.glide.b.a f6640m = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements com.bumptech.glide.b.a {
        a() {
        }

        @Override // com.bumptech.glide.b.a
        public l3.e build() {
            return new l3.e();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0102c {
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class d {
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class e {
    }

    com.bumptech.glide.b a(Context context, List list, j3.a aVar) {
        if (this.f6634g == null) {
            this.f6634g = z2.a.p();
        }
        if (this.f6635h == null) {
            this.f6635h = z2.a.n();
        }
        if (this.f6642o == null) {
            this.f6642o = z2.a.e();
        }
        if (this.f6637j == null) {
            this.f6637j = new y2.i.a(context).a();
        }
        if (this.f6638k == null) {
            this.f6638k = new i3.e();
        }
        if (this.f6631d == null) {
            int iB = this.f6637j.b();
            if (iB > 0) {
                this.f6631d = new j(iB);
            } else {
                this.f6631d = new x2.e();
            }
        }
        if (this.f6632e == null) {
            this.f6632e = new x2.i(this.f6637j.a());
        }
        if (this.f6633f == null) {
            this.f6633f = new y2.g(this.f6637j.d());
        }
        if (this.f6636i == null) {
            this.f6636i = new y2.f(context);
        }
        if (this.f6630c == null) {
            this.f6630c = new com.bumptech.glide.load.engine.h(this.f6633f, this.f6636i, this.f6635h, this.f6634g, z2.a.x(), this.f6642o, this.f6643p);
        }
        List list2 = this.f6644q;
        if (list2 == null) {
            this.f6644q = Collections.EMPTY_LIST;
        } else {
            this.f6644q = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.b(context, this.f6630c, this.f6633f, this.f6631d, this.f6632e, new o(this.f6641n), this.f6638k, this.f6639l, this.f6640m, this.f6628a, this.f6644q, list, aVar, this.f6629b.b());
    }

    void b(o.b bVar) {
        this.f6641n = bVar;
    }
}
