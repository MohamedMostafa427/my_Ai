package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import y4.f;
import y4.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory implements y4.c {
    @Override // y4.c
    public k create(f fVar) {
        return new d(fVar.b(), fVar.e(), fVar.d());
    }
}
