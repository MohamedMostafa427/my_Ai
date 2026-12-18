package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.resource.bitmap.m;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import g3.f;
import java.util.Map;
import p3.k;
import p3.l;
import u2.d;
import u2.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable {
    private boolean A;
    private boolean B;
    private boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7095a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f7099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f7100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f7101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f7102l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7107q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Drawable f7109s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f7110t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f7114x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Resources.Theme f7115y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f7116z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f7096c = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private w2.a f7097e = w2.a.f17913e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Priority f7098h = Priority.NORMAL;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f7103m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f7104n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f7105o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private u2.b f7106p = o3.a.c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f7108r = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d f7111u = new d();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Map f7112v = new p3.b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Class f7113w = Object.class;
    private boolean C = true;

    private boolean G(int i10) {
        return H(this.f7095a, i10);
    }

    private static boolean H(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public final boolean A() {
        return this.A;
    }

    protected final boolean B() {
        return this.f7116z;
    }

    public final boolean C(a aVar) {
        return Float.compare(aVar.f7096c, this.f7096c) == 0 && this.f7100j == aVar.f7100j && l.e(this.f7099i, aVar.f7099i) && this.f7102l == aVar.f7102l && l.e(this.f7101k, aVar.f7101k) && this.f7110t == aVar.f7110t && l.e(this.f7109s, aVar.f7109s) && this.f7103m == aVar.f7103m && this.f7104n == aVar.f7104n && this.f7105o == aVar.f7105o && this.f7107q == aVar.f7107q && this.f7108r == aVar.f7108r && this.A == aVar.A && this.B == aVar.B && this.f7097e.equals(aVar.f7097e) && this.f7098h == aVar.f7098h && this.f7111u.equals(aVar.f7111u) && this.f7112v.equals(aVar.f7112v) && this.f7113w.equals(aVar.f7113w) && l.e(this.f7106p, aVar.f7106p) && l.e(this.f7115y, aVar.f7115y);
    }

    public final boolean D() {
        return this.f7103m;
    }

    public final boolean E() {
        return G(8);
    }

    boolean F() {
        return this.C;
    }

    public final boolean I() {
        return this.f7107q;
    }

    public final boolean J() {
        return l.u(this.f7105o, this.f7104n);
    }

    public a K() {
        this.f7114x = true;
        return N();
    }

    public a L(int i10, int i11) {
        if (this.f7116z) {
            return clone().L(i10, i11);
        }
        this.f7105o = i10;
        this.f7104n = i11;
        this.f7095a |= UserVerificationMethods.USER_VERIFY_NONE;
        return O();
    }

    public a M(Priority priority) {
        if (this.f7116z) {
            return clone().M(priority);
        }
        this.f7098h = (Priority) k.e(priority);
        this.f7095a |= 8;
        return O();
    }

    protected final a O() {
        if (this.f7114x) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return N();
    }

    public a P(u2.b bVar) {
        if (this.f7116z) {
            return clone().P(bVar);
        }
        this.f7106p = (u2.b) k.e(bVar);
        this.f7095a |= 1024;
        return O();
    }

    public a Q(float f10) {
        if (this.f7116z) {
            return clone().Q(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f7096c = f10;
        this.f7095a |= 2;
        return O();
    }

    public a R(boolean z10) {
        if (this.f7116z) {
            return clone().R(true);
        }
        this.f7103m = !z10;
        this.f7095a |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
        return O();
    }

    a S(Class cls, g gVar, boolean z10) {
        if (this.f7116z) {
            return clone().S(cls, gVar, z10);
        }
        k.e(cls);
        k.e(gVar);
        this.f7112v.put(cls, gVar);
        int i10 = this.f7095a;
        this.f7108r = true;
        this.f7095a = 67584 | i10;
        this.C = false;
        if (z10) {
            this.f7095a = i10 | 198656;
            this.f7107q = true;
        }
        return O();
    }

    public a T(g gVar) {
        return U(gVar, true);
    }

    a U(g gVar, boolean z10) {
        if (this.f7116z) {
            return clone().U(gVar, z10);
        }
        m mVar = new m(gVar, z10);
        S(Bitmap.class, gVar, z10);
        S(Drawable.class, mVar, z10);
        S(BitmapDrawable.class, mVar.c(), z10);
        S(g3.c.class, new f(gVar), z10);
        return O();
    }

    public a V(boolean z10) {
        if (this.f7116z) {
            return clone().V(z10);
        }
        this.D = z10;
        this.f7095a |= 1048576;
        return O();
    }

    public a d(a aVar) {
        if (this.f7116z) {
            return clone().d(aVar);
        }
        if (H(aVar.f7095a, 2)) {
            this.f7096c = aVar.f7096c;
        }
        if (H(aVar.f7095a, 262144)) {
            this.A = aVar.A;
        }
        if (H(aVar.f7095a, 1048576)) {
            this.D = aVar.D;
        }
        if (H(aVar.f7095a, 4)) {
            this.f7097e = aVar.f7097e;
        }
        if (H(aVar.f7095a, 8)) {
            this.f7098h = aVar.f7098h;
        }
        if (H(aVar.f7095a, 16)) {
            this.f7099i = aVar.f7099i;
            this.f7100j = 0;
            this.f7095a &= -33;
        }
        if (H(aVar.f7095a, 32)) {
            this.f7100j = aVar.f7100j;
            this.f7099i = null;
            this.f7095a &= -17;
        }
        if (H(aVar.f7095a, 64)) {
            this.f7101k = aVar.f7101k;
            this.f7102l = 0;
            this.f7095a &= -129;
        }
        if (H(aVar.f7095a, 128)) {
            this.f7102l = aVar.f7102l;
            this.f7101k = null;
            this.f7095a &= -65;
        }
        if (H(aVar.f7095a, UserVerificationMethods.USER_VERIFY_HANDPRINT)) {
            this.f7103m = aVar.f7103m;
        }
        if (H(aVar.f7095a, UserVerificationMethods.USER_VERIFY_NONE)) {
            this.f7105o = aVar.f7105o;
            this.f7104n = aVar.f7104n;
        }
        if (H(aVar.f7095a, 1024)) {
            this.f7106p = aVar.f7106p;
        }
        if (H(aVar.f7095a, BlockstoreClient.MAX_SIZE)) {
            this.f7113w = aVar.f7113w;
        }
        if (H(aVar.f7095a, UserMetadata.MAX_INTERNAL_KEY_SIZE)) {
            this.f7109s = aVar.f7109s;
            this.f7110t = 0;
            this.f7095a &= -16385;
        }
        if (H(aVar.f7095a, 16384)) {
            this.f7110t = aVar.f7110t;
            this.f7109s = null;
            this.f7095a &= -8193;
        }
        if (H(aVar.f7095a, 32768)) {
            this.f7115y = aVar.f7115y;
        }
        if (H(aVar.f7095a, 65536)) {
            this.f7108r = aVar.f7108r;
        }
        if (H(aVar.f7095a, 131072)) {
            this.f7107q = aVar.f7107q;
        }
        if (H(aVar.f7095a, 2048)) {
            this.f7112v.putAll(aVar.f7112v);
            this.C = aVar.C;
        }
        if (H(aVar.f7095a, 524288)) {
            this.B = aVar.B;
        }
        if (!this.f7108r) {
            this.f7112v.clear();
            int i10 = this.f7095a;
            this.f7107q = false;
            this.f7095a = i10 & (-133121);
            this.C = true;
        }
        this.f7095a |= aVar.f7095a;
        this.f7111u.d(aVar.f7111u);
        return O();
    }

    public a e() {
        if (this.f7114x && !this.f7116z) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f7116z = true;
        return K();
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return C((a) obj);
        }
        return false;
    }

    @Override // 
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            d dVar = new d();
            aVar.f7111u = dVar;
            dVar.d(this.f7111u);
            p3.b bVar = new p3.b();
            aVar.f7112v = bVar;
            bVar.putAll(this.f7112v);
            aVar.f7114x = false;
            aVar.f7116z = false;
            return aVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public a g(Class cls) {
        if (this.f7116z) {
            return clone().g(cls);
        }
        this.f7113w = (Class) k.e(cls);
        this.f7095a |= BlockstoreClient.MAX_SIZE;
        return O();
    }

    public a h(w2.a aVar) {
        if (this.f7116z) {
            return clone().h(aVar);
        }
        this.f7097e = (w2.a) k.e(aVar);
        this.f7095a |= 4;
        return O();
    }

    public int hashCode() {
        return l.p(this.f7115y, l.p(this.f7106p, l.p(this.f7113w, l.p(this.f7112v, l.p(this.f7111u, l.p(this.f7098h, l.p(this.f7097e, l.q(this.B, l.q(this.A, l.q(this.f7108r, l.q(this.f7107q, l.o(this.f7105o, l.o(this.f7104n, l.q(this.f7103m, l.p(this.f7109s, l.o(this.f7110t, l.p(this.f7101k, l.o(this.f7102l, l.p(this.f7099i, l.o(this.f7100j, l.m(this.f7096c)))))))))))))))))))));
    }

    public final w2.a i() {
        return this.f7097e;
    }

    public final int j() {
        return this.f7100j;
    }

    public final Drawable k() {
        return this.f7099i;
    }

    public final Drawable l() {
        return this.f7109s;
    }

    public final int m() {
        return this.f7110t;
    }

    public final boolean n() {
        return this.B;
    }

    public final d o() {
        return this.f7111u;
    }

    public final int p() {
        return this.f7104n;
    }

    public final int q() {
        return this.f7105o;
    }

    public final Drawable r() {
        return this.f7101k;
    }

    public final int s() {
        return this.f7102l;
    }

    public final Priority t() {
        return this.f7098h;
    }

    public final Class u() {
        return this.f7113w;
    }

    public final u2.b v() {
        return this.f7106p;
    }

    public final float w() {
        return this.f7096c;
    }

    public final Resources.Theme x() {
        return this.f7115y;
    }

    public final Map y() {
        return this.f7112v;
    }

    public final boolean z() {
        return this.D;
    }

    private a N() {
        return this;
    }
}
