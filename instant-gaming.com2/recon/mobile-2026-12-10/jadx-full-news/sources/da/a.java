package da;

import ca.f;
import ca.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f13052c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f13053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f13054b;

    static {
        f13052c = b.c() ? b.b() : null;
    }

    public a(f fVar, g gVar) {
        this.f13053a = fVar;
        this.f13054b = gVar;
    }

    public static boolean a() {
        return f13052c != null;
    }

    public static a b() {
        return f13052c;
    }
}
