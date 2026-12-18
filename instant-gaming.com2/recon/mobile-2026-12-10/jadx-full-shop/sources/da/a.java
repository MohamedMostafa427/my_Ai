package da;

import ca.f;
import ca.g;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f13069c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f13070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f13071b;

    static {
        f13069c = b.c() ? b.b() : null;
    }

    public a(f fVar, g gVar) {
        this.f13070a = fVar;
        this.f13071b = gVar;
    }

    public static boolean a() {
        return f13069c != null;
    }

    public static a b() {
        return f13069c;
    }
}
