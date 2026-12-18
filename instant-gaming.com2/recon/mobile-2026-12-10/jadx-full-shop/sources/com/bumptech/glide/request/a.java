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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable {
    private boolean A;
    private boolean B;
    private boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7108a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f7112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f7113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f7114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f7115l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7120q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Drawable f7122s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f7123t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f7127x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Resources.Theme f7128y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f7129z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f7109c = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private w2.a f7110e = w2.a.f17928e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Priority f7111h = Priority.NORMAL;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f7116m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f7117n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f7118o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private u2.b f7119p = o3.a.c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f7121r = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d f7124u = new d();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Map f7125v = new p3.b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Class f7126w = Object.class;
    private boolean C = true;

    private boolean G(int i10) {
        return H(this.f7108a, i10);
    }

    private static boolean H(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public final boolean A() {
        return this.A;
    }

    protected final boolean B() {
        return this.f7129z;
    }

    public final boolean C(a aVar) {
        return Float.compare(aVar.f7109c, this.f7109c) == 0 && this.f7113j == aVar.f7113j && l.e(this.f7112i, aVar.f7112i) && this.f7115l == aVar.f7115l && l.e(this.f7114k, aVar.f7114k) && this.f7123t == aVar.f7123t && l.e(this.f7122s, aVar.f7122s) && this.f7116m == aVar.f7116m && this.f7117n == aVar.f7117n && this.f7118o == aVar.f7118o && this.f7120q == aVar.f7120q && this.f7121r == aVar.f7121r && this.A == aVar.A && this.B == aVar.B && this.f7110e.equals(aVar.f7110e) && this.f7111h == aVar.f7111h && this.f7124u.equals(aVar.f7124u) && this.f7125v.equals(aVar.f7125v) && this.f7126w.equals(aVar.f7126w) && l.e(this.f7119p, aVar.f7119p) && l.e(this.f7128y, aVar.f7128y);
    }

    public final boolean D() {
        return this.f7116m;
    }

    public final boolean E() {
        return G(8);
    }

    boolean F() {
        return this.C;
    }

    public final boolean I() {
        return this.f7120q;
    }

    public final boolean J() {
        return l.u(this.f7118o, this.f7117n);
    }

    public a K() {
        this.f7127x = true;
        return N();
    }

    public a L(int i10, int i11) {
        if (this.f7129z) {
            return clone().L(i10, i11);
        }
        this.f7118o = i10;
        this.f7117n = i11;
        this.f7108a |= UserVerificationMethods.USER_VERIFY_NONE;
        return O();
    }

    public a M(Priority priority) {
        if (this.f7129z) {
            return clone().M(priority);
        }
        this.f7111h = (Priority) k.e(priority);
        this.f7108a |= 8;
        return O();
    }

    protected final a O() {
        if (this.f7127x) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return N();
    }

    public a P(u2.b bVar) {
        if (this.f7129z) {
            return clone().P(bVar);
        }
        this.f7119p = (u2.b) k.e(bVar);
        this.f7108a |= 1024;
        return O();
    }

    public a Q(float f10) {
        if (this.f7129z) {
            return clone().Q(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f7109c = f10;
        this.f7108a |= 2;
        return O();
    }

    public a R(boolean z10) {
        if (this.f7129z) {
            return clone().R(true);
        }
        this.f7116m = !z10;
        this.f7108a |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
        return O();
    }

    a S(Class cls, g gVar, boolean z10) {
        if (this.f7129z) {
            return clone().S(cls, gVar, z10);
        }
        k.e(cls);
        k.e(gVar);
        this.f7125v.put(cls, gVar);
        int i10 = this.f7108a;
        this.f7121r = true;
        this.f7108a = 67584 | i10;
        this.C = false;
        if (z10) {
            this.f7108a = i10 | 198656;
            this.f7120q = true;
        }
        return O();
    }

    public a T(g gVar) {
        return U(gVar, true);
    }

    a U(g gVar, boolean z10) {
        if (this.f7129z) {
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
        if (this.f7129z) {
            return clone().V(z10);
        }
        this.D = z10;
        this.f7108a |= 1048576;
        return O();
    }

    public a d(a aVar) {
        if (this.f7129z) {
            return clone().d(aVar);
        }
        if (H(aVar.f7108a, 2)) {
            this.f7109c = aVar.f7109c;
        }
        if (H(aVar.f7108a, 262144)) {
            this.A = aVar.A;
        }
        if (H(aVar.f7108a, 1048576)) {
            this.D = aVar.D;
        }
        if (H(aVar.f7108a, 4)) {
            this.f7110e = aVar.f7110e;
        }
        if (H(aVar.f7108a, 8)) {
            this.f7111h = aVar.f7111h;
        }
        if (H(aVar.f7108a, 16)) {
            this.f7112i = aVar.f7112i;
            this.f7113j = 0;
            this.f7108a &= -33;
        }
        if (H(aVar.f7108a, 32)) {
            this.f7113j = aVar.f7113j;
            this.f7112i = null;
            this.f7108a &= -17;
        }
        if (H(aVar.f7108a, 64)) {
            this.f7114k = aVar.f7114k;
            this.f7115l = 0;
            this.f7108a &= -129;
        }
        if (H(aVar.f7108a, 128)) {
            this.f7115l = aVar.f7115l;
            this.f7114k = null;
            this.f7108a &= -65;
        }
        if (H(aVar.f7108a, UserVerificationMethods.USER_VERIFY_HANDPRINT)) {
            this.f7116m = aVar.f7116m;
        }
        if (H(aVar.f7108a, UserVerificationMethods.USER_VERIFY_NONE)) {
            this.f7118o = aVar.f7118o;
            this.f7117n = aVar.f7117n;
        }
        if (H(aVar.f7108a, 1024)) {
            this.f7119p = aVar.f7119p;
        }
        if (H(aVar.f7108a, BlockstoreClient.MAX_SIZE)) {
            this.f7126w = aVar.f7126w;
        }
        if (H(aVar.f7108a, UserMetadata.MAX_INTERNAL_KEY_SIZE)) {
            this.f7122s = aVar.f7122s;
            this.f7123t = 0;
            this.f7108a &= -16385;
        }
        if (H(aVar.f7108a, 16384)) {
            this.f7123t = aVar.f7123t;
            this.f7122s = null;
            this.f7108a &= -8193;
        }
        if (H(aVar.f7108a, 32768)) {
            this.f7128y = aVar.f7128y;
        }
        if (H(aVar.f7108a, 65536)) {
            this.f7121r = aVar.f7121r;
        }
        if (H(aVar.f7108a, 131072)) {
            this.f7120q = aVar.f7120q;
        }
        if (H(aVar.f7108a, 2048)) {
            this.f7125v.putAll(aVar.f7125v);
            this.C = aVar.C;
        }
        if (H(aVar.f7108a, 524288)) {
            this.B = aVar.B;
        }
        if (!this.f7121r) {
            this.f7125v.clear();
            int i10 = this.f7108a;
            this.f7120q = false;
            this.f7108a = i10 & (-133121);
            this.C = true;
        }
        this.f7108a |= aVar.f7108a;
        this.f7124u.d(aVar.f7124u);
        return O();
    }

    public a e() {
        if (this.f7127x && !this.f7129z) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f7129z = true;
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
            aVar.f7124u = dVar;
            dVar.d(this.f7124u);
            p3.b bVar = new p3.b();
            aVar.f7125v = bVar;
            bVar.putAll(this.f7125v);
            aVar.f7127x = false;
            aVar.f7129z = false;
            return aVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public a g(Class cls) {
        if (this.f7129z) {
            return clone().g(cls);
        }
        this.f7126w = (Class) k.e(cls);
        this.f7108a |= BlockstoreClient.MAX_SIZE;
        return O();
    }

    public a h(w2.a aVar) {
        if (this.f7129z) {
            return clone().h(aVar);
        }
        this.f7110e = (w2.a) k.e(aVar);
        this.f7108a |= 4;
        return O();
    }

    public int hashCode() {
        return l.p(this.f7128y, l.p(this.f7119p, l.p(this.f7126w, l.p(this.f7125v, l.p(this.f7124u, l.p(this.f7111h, l.p(this.f7110e, l.q(this.B, l.q(this.A, l.q(this.f7121r, l.q(this.f7120q, l.o(this.f7118o, l.o(this.f7117n, l.q(this.f7116m, l.p(this.f7122s, l.o(this.f7123t, l.p(this.f7114k, l.o(this.f7115l, l.p(this.f7112i, l.o(this.f7113j, l.m(this.f7109c)))))))))))))))))))));
    }

    public final w2.a i() {
        return this.f7110e;
    }

    public final int j() {
        return this.f7113j;
    }

    public final Drawable k() {
        return this.f7112i;
    }

    public final Drawable l() {
        return this.f7122s;
    }

    public final int m() {
        return this.f7123t;
    }

    public final boolean n() {
        return this.B;
    }

    public final d o() {
        return this.f7124u;
    }

    public final int p() {
        return this.f7117n;
    }

    public final int q() {
        return this.f7118o;
    }

    public final Drawable r() {
        return this.f7114k;
    }

    public final int s() {
        return this.f7115l;
    }

    public final Priority t() {
        return this.f7111h;
    }

    public final Class u() {
        return this.f7126w;
    }

    public final u2.b v() {
        return this.f7119p;
    }

    public final float w() {
        return this.f7109c;
    }

    public final Resources.Theme x() {
        return this.f7128y;
    }

    public final Map y() {
        return this.f7125v;
    }

    public final boolean z() {
        return this.D;
    }

    private a N() {
        return this;
    }
}
