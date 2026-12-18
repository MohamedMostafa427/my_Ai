package c6;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j implements Closeable {
    public abstract long a();

    protected abstract InputStream b(long j10, long j11);

    public final synchronized InputStream d() {
        return b(0L, a());
    }
}
