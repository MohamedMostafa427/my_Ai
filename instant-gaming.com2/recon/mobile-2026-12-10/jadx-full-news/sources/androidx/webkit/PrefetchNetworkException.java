package androidx.webkit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class PrefetchNetworkException extends PrefetchException {
    public final int httpResponseStatusCode;

    public PrefetchNetworkException(int i10) {
        this.httpResponseStatusCode = i10;
    }

    public PrefetchNetworkException() {
        this(0);
    }
}
