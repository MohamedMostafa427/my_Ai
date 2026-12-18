package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class TimeoutCancellationException extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient u1 f15065a;

    public TimeoutCancellationException(String str, u1 u1Var) {
        super(str);
        this.f15065a = u1Var;
    }

    public TimeoutCancellationException(String str) {
        this(str, null);
    }
}
