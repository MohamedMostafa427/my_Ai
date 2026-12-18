package androidx.room.coroutines;

import kotlin.jvm.internal.j;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RunBlockingUninterruptible_androidKt {
    public static final Object a(p block) {
        j.f(block, "block");
        Thread.interrupted();
        return kotlinx.coroutines.h.b(null, new RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1(block, null), 1, null);
    }
}
