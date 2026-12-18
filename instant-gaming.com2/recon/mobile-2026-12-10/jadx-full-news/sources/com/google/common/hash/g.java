package com.google.common.hash;

import java.nio.Buffer;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class g {
    static void a(Buffer buffer) {
        buffer.flip();
    }

    static void b(Buffer buffer, int i10) {
        buffer.position(i10);
    }
}
