package kotlin;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class NotImplementedError extends Error {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotImplementedError(String message) {
        super(message);
        j.f(message, "message");
    }

    public /* synthetic */ NotImplementedError(String str, int i10, f fVar) {
        this((i10 & 1) != 0 ? "An operation is not implemented." : str);
    }
}
