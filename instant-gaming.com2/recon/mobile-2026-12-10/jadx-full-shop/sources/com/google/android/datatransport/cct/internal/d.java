package com.google.android.datatransport.cct.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9057a;

    d(List list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f9057a = list;
    }

    @Override // com.google.android.datatransport.cct.internal.m
    public List c() {
        return this.f9057a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return this.f9057a.equals(((m) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f9057a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f9057a + "}";
    }
}
