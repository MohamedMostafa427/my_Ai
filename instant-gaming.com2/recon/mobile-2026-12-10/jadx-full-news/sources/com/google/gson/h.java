package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedTreeMap f12234a = new LinkedTreeMap(false);

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof h) && ((h) obj).f12234a.equals(this.f12234a);
        }
        return true;
    }

    public int hashCode() {
        return this.f12234a.hashCode();
    }

    public void l(String str, f fVar) {
        LinkedTreeMap linkedTreeMap = this.f12234a;
        if (fVar == null) {
            fVar = g.f12233a;
        }
        linkedTreeMap.put(str, fVar);
    }

    public Set m() {
        return this.f12234a.entrySet();
    }
}
