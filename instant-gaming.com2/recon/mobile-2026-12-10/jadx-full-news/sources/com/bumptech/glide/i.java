package com.bumptech.glide;

import p3.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n3.c f6683a = n3.a.a();

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final i clone() {
        try {
            return (i) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    final n3.c e() {
        return this.f6683a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return l.e(this.f6683a, ((i) obj).f6683a);
        }
        return false;
    }

    public int hashCode() {
        n3.c cVar = this.f6683a;
        if (cVar != null) {
            return cVar.hashCode();
        }
        return 0;
    }
}
