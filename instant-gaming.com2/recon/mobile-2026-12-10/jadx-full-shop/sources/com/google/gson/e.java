package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends f implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f12246a = new ArrayList();

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof e) && ((e) obj).f12246a.equals(this.f12246a);
        }
        return true;
    }

    public int hashCode() {
        return this.f12246a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f12246a.iterator();
    }

    public void l(f fVar) {
        if (fVar == null) {
            fVar = g.f12247a;
        }
        this.f12246a.add(fVar);
    }
}
