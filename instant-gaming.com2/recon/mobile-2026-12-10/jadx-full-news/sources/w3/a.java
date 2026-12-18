package w3;

import android.content.Context;
import android.os.Bundle;
import com.facebook.appevents.f;
import kotlin.jvm.internal.k;
import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0263a f17914b = new C0263a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f17915c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f17916a;

    /* JADX INFO: renamed from: w3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0263a {
        public /* synthetic */ C0263a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0263a() {
        }
    }

    static {
        f17915c = Random.f15014a.c() <= 1.0E-4d;
    }

    public a(Context context) {
        k.f(context, "context");
        this.f17916a = new f(context);
    }

    private final boolean a(String str) {
        if (str != null) {
            return kotlin.text.f.R(str, "gps", false, 2, null);
        }
        return false;
    }

    public final void b(String str, Bundle bundle) {
        if (f17915c && a(str)) {
            this.f17916a.g(str, bundle);
        }
    }
}
