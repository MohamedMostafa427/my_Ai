package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class TimeoutCancellationException extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient u1 f15081a;

    public TimeoutCancellationException(String str, u1 u1Var) {
        super(str);
        this.f15081a = u1Var;
    }

    public TimeoutCancellationException(String str) {
        this(str, null);
    }
}
