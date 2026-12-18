package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedTreeMap f12248a = new LinkedTreeMap(false);

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof h) && ((h) obj).f12248a.equals(this.f12248a);
        }
        return true;
    }

    public int hashCode() {
        return this.f12248a.hashCode();
    }

    public void l(String str, f fVar) {
        LinkedTreeMap linkedTreeMap = this.f12248a;
        if (fVar == null) {
            fVar = g.f12247a;
        }
        linkedTreeMap.put(str, fVar);
    }

    public Set m() {
        return this.f12248a.entrySet();
    }
}
