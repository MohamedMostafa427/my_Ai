package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class k implements u2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f6913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f6916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f6917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u2.b f6918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f6919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u2.d f6920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6921j;

    k(Object obj, u2.b bVar, int i10, int i11, Map map, Class cls, Class cls2, u2.d dVar) {
        this.f6913b = p3.k.e(obj);
        this.f6918g = (u2.b) p3.k.f(bVar, "Signature must not be null");
        this.f6914c = i10;
        this.f6915d = i11;
        this.f6919h = (Map) p3.k.e(map);
        this.f6916e = (Class) p3.k.f(cls, "Resource class must not be null");
        this.f6917f = (Class) p3.k.f(cls2, "Transcode class must not be null");
        this.f6920i = (u2.d) p3.k.e(dVar);
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f6913b.equals(kVar.f6913b) && this.f6918g.equals(kVar.f6918g) && this.f6915d == kVar.f6915d && this.f6914c == kVar.f6914c && this.f6919h.equals(kVar.f6919h) && this.f6916e.equals(kVar.f6916e) && this.f6917f.equals(kVar.f6917f) && this.f6920i.equals(kVar.f6920i)) {
                return true;
            }
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        if (this.f6921j == 0) {
            int iHashCode = this.f6913b.hashCode();
            this.f6921j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f6918g.hashCode()) * 31) + this.f6914c) * 31) + this.f6915d;
            this.f6921j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f6919h.hashCode();
            this.f6921j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f6916e.hashCode();
            this.f6921j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f6917f.hashCode();
            this.f6921j = iHashCode5;
            this.f6921j = (iHashCode5 * 31) + this.f6920i.hashCode();
        }
        return this.f6921j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f6913b + ", width=" + this.f6914c + ", height=" + this.f6915d + ", resourceClass=" + this.f6916e + ", transcodeClass=" + this.f6917f + ", signature=" + this.f6918g + ", hashCode=" + this.f6921j + ", transformations=" + this.f6919h + ", options=" + this.f6920i + '}';
    }
}
