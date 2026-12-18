package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class l0 extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f1245c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList f1246d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f1247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources.Theme f1248b;

    private l0(Context context) {
        super(context);
        if (!u0.c()) {
            this.f1247a = new n0(this, context.getResources());
            this.f1248b = null;
            return;
        }
        u0 u0Var = new u0(this, context.getResources());
        this.f1247a = u0Var;
        Resources.Theme themeNewTheme = u0Var.newTheme();
        this.f1248b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        return ((context instanceof l0) || (context.getResources() instanceof n0) || (context.getResources() instanceof u0) || !u0.c()) ? false : true;
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f1245c) {
            try {
                ArrayList arrayList = f1246d;
                if (arrayList == null) {
                    f1246d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f1246d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f1246d.remove(size);
                        }
                    }
                    for (int size2 = f1246d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f1246d.get(size2);
                        l0 l0Var = weakReference2 != null ? (l0) weakReference2.get() : null;
                        if (l0Var != null && l0Var.getBaseContext() == context) {
                            return l0Var;
                        }
                    }
                }
                l0 l0Var2 = new l0(context);
                f1246d.add(new WeakReference(l0Var2));
                return l0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1247a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1247a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1248b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.f1248b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
