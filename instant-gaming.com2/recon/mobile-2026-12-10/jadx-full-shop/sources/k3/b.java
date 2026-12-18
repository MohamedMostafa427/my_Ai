package k3;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f14329a = new ArrayList();

    public synchronized void a(ImageHeaderParser imageHeaderParser) {
        this.f14329a.add(imageHeaderParser);
    }

    public synchronized List b() {
        return this.f14329a;
    }
}
