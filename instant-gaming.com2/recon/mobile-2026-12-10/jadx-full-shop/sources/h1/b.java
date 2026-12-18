package h1;

import android.text.Editable;
import androidx.emoji2.text.o;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f13552a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f13553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class f13554c;

    private b() {
        try {
            f13554c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f13553b == null) {
            synchronized (f13552a) {
                try {
                    if (f13553b == null) {
                        f13553b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f13553b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f13554c;
        return cls != null ? o.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
