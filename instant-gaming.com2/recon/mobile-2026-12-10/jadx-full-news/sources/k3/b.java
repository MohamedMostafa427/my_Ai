package k3;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f14312a = new ArrayList();

    public synchronized void a(ImageHeaderParser imageHeaderParser) {
        this.f14312a.add(imageHeaderParser);
    }

    public synchronized List b() {
        return this.f14312a;
    }
}
