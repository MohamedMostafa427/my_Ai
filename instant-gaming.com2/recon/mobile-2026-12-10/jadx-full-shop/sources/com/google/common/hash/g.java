package com.google.common.hash;

import java.nio.Buffer;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class g {
    static void a(Buffer buffer) {
        buffer.flip();
    }

    static void b(Buffer buffer, int i10) {
        buffer.position(i10);
    }
}
