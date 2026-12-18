package com.google.android.datatransport.cct.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9043a;

    d(List list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f9043a = list;
    }

    @Override // com.google.android.datatransport.cct.internal.m
    public List c() {
        return this.f9043a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return this.f9043a.equals(((m) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f9043a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f9043a + "}";
    }
}
