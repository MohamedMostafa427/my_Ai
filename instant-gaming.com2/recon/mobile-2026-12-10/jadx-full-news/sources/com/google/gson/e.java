package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends f implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f12232a = new ArrayList();

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof e) && ((e) obj).f12232a.equals(this.f12232a);
        }
        return true;
    }

    public int hashCode() {
        return this.f12232a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f12232a.iterator();
    }

    public void l(f fVar) {
        if (fVar == null) {
            fVar = g.f12233a;
        }
        this.f12232a.add(fVar);
    }
}
