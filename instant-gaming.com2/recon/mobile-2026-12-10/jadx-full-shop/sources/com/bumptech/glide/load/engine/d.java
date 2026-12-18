package com.bumptech.glide.load.engine;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class d implements y2.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u2.a f6832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f6833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u2.d f6834c;

    d(u2.a aVar, Object obj, u2.d dVar) {
        this.f6832a = aVar;
        this.f6833b = obj;
        this.f6834c = dVar;
    }

    @Override // y2.a.b
    public boolean a(File file) {
        return this.f6832a.a(this.f6833b, file, this.f6834c);
    }
}
