package h1;

import android.text.Editable;
import androidx.emoji2.text.o;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f13535a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f13536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class f13537c;

    private b() {
        try {
            f13537c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f13536b == null) {
            synchronized (f13535a) {
                try {
                    if (f13536b == null) {
                        f13536b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f13536b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f13537c;
        return cls != null ? o.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
