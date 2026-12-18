package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class k implements u2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f6900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f6903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f6904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u2.b f6905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f6906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u2.d f6907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6908j;

    k(Object obj, u2.b bVar, int i10, int i11, Map map, Class cls, Class cls2, u2.d dVar) {
        this.f6900b = p3.k.e(obj);
        this.f6905g = (u2.b) p3.k.f(bVar, "Signature must not be null");
        this.f6901c = i10;
        this.f6902d = i11;
        this.f6906h = (Map) p3.k.e(map);
        this.f6903e = (Class) p3.k.f(cls, "Resource class must not be null");
        this.f6904f = (Class) p3.k.f(cls2, "Transcode class must not be null");
        this.f6907i = (u2.d) p3.k.e(dVar);
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f6900b.equals(kVar.f6900b) && this.f6905g.equals(kVar.f6905g) && this.f6902d == kVar.f6902d && this.f6901c == kVar.f6901c && this.f6906h.equals(kVar.f6906h) && this.f6903e.equals(kVar.f6903e) && this.f6904f.equals(kVar.f6904f) && this.f6907i.equals(kVar.f6907i)) {
                return true;
            }
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        if (this.f6908j == 0) {
            int iHashCode = this.f6900b.hashCode();
            this.f6908j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f6905g.hashCode()) * 31) + this.f6901c) * 31) + this.f6902d;
            this.f6908j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f6906h.hashCode();
            this.f6908j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f6903e.hashCode();
            this.f6908j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f6904f.hashCode();
            this.f6908j = iHashCode5;
            this.f6908j = (iHashCode5 * 31) + this.f6907i.hashCode();
        }
        return this.f6908j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f6900b + ", width=" + this.f6901c + ", height=" + this.f6902d + ", resourceClass=" + this.f6903e + ", transcodeClass=" + this.f6904f + ", signature=" + this.f6905g + ", hashCode=" + this.f6908j + ", transformations=" + this.f6906h + ", options=" + this.f6907i + '}';
    }
}
