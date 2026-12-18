package com.bumptech.glide;

import p3.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n3.c f6696a = n3.a.a();

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final i clone() {
        try {
            return (i) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    final n3.c e() {
        return this.f6696a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return l.e(this.f6696a, ((i) obj).f6696a);
        }
        return false;
    }

    public int hashCode() {
        n3.c cVar = this.f6696a;
        if (cVar != null) {
            return cVar.hashCode();
        }
        return 0;
    }
}
