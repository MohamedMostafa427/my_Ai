package w3;

import android.content.Context;
import android.os.Bundle;
import com.facebook.appevents.f;
import kotlin.jvm.internal.j;
import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0264a f17929b = new C0264a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f17930c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f17931a;

    /* JADX INFO: renamed from: w3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0264a {
        public /* synthetic */ C0264a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0264a() {
        }
    }

    static {
        f17930c = Random.f15030a.c() <= 1.0E-4d;
    }

    public a(Context context) {
        j.f(context, "context");
        this.f17931a = new f(context);
    }

    private final boolean a(String str) {
        if (str != null) {
            return kotlin.text.f.R(str, "gps", false, 2, null);
        }
        return false;
    }

    public final void b(String str, Bundle bundle) {
        if (f17930c && a(str)) {
            this.f17931a.g(str, bundle);
        }
    }
}
