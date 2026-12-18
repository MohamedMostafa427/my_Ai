package com.bumptech.glide.load.engine;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class c implements u2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u2.b f6817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u2.b f6818c;

    c(u2.b bVar, u2.b bVar2) {
        this.f6817b = bVar;
        this.f6818c = bVar2;
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        this.f6817b.a(messageDigest);
        this.f6818c.a(messageDigest);
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f6817b.equals(cVar.f6817b) && this.f6818c.equals(cVar.f6818c)) {
                return true;
            }
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        return (this.f6817b.hashCode() * 31) + this.f6818c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f6817b + ", signature=" + this.f6818c + '}';
    }
}
