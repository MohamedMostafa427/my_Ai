package com.bumptech.glide.load.engine;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class c implements u2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u2.b f6830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u2.b f6831c;

    c(u2.b bVar, u2.b bVar2) {
        this.f6830b = bVar;
        this.f6831c = bVar2;
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        this.f6830b.a(messageDigest);
        this.f6831c.a(messageDigest);
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f6830b.equals(cVar.f6830b) && this.f6831c.equals(cVar.f6831c)) {
                return true;
            }
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        return (this.f6830b.hashCode() * 31) + this.f6831c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f6830b + ", signature=" + this.f6831c + '}';
    }
}
