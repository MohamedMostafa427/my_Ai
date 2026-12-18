package kotlin;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class NotImplementedError extends Error {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotImplementedError(String message) {
        super(message);
        k.f(message, "message");
    }

    public /* synthetic */ NotImplementedError(String str, int i10, f fVar) {
        this((i10 & 1) != 0 ? "An operation is not implemented." : str);
    }
}
