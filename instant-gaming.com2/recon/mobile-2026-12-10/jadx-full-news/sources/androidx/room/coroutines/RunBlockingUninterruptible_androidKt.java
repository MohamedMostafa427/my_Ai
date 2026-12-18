package androidx.room.coroutines;

import kotlin.jvm.internal.k;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class RunBlockingUninterruptible_androidKt {
    public static final Object a(p block) {
        k.f(block, "block");
        Thread.interrupted();
        return kotlinx.coroutines.h.b(null, new RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1(block, null), 1, null);
    }
}
