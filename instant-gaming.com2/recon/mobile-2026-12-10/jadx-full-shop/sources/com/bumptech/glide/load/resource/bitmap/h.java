package com.bumptech.glide.load.resource.bitmap;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class h implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f7017a;

    public h(k kVar) {
        this.f7017a = kVar;
    }

    @Override // u2.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w2.c b(ByteBuffer byteBuffer, int i10, int i11, u2.d dVar) {
        return this.f7017a.g(byteBuffer, i10, i11, dVar);
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, u2.d dVar) {
        return this.f7017a.q(byteBuffer);
    }
}
