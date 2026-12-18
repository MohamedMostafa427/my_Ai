package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class l0 extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f1250c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList f1251d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f1252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources.Theme f1253b;

    private l0(Context context) {
        super(context);
        if (!u0.c()) {
            this.f1252a = new n0(this, context.getResources());
            this.f1253b = null;
            return;
        }
        u0 u0Var = new u0(this, context.getResources());
        this.f1252a = u0Var;
        Resources.Theme themeNewTheme = u0Var.newTheme();
        this.f1253b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        return ((context instanceof l0) || (context.getResources() instanceof n0) || (context.getResources() instanceof u0) || !u0.c()) ? false : true;
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f1250c) {
            try {
                ArrayList arrayList = f1251d;
                if (arrayList == null) {
                    f1251d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f1251d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f1251d.remove(size);
                        }
                    }
                    for (int size2 = f1251d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f1251d.get(size2);
                        l0 l0Var = weakReference2 != null ? (l0) weakReference2.get() : null;
                        if (l0Var != null && l0Var.getBaseContext() == context) {
                            return l0Var;
                        }
                    }
                }
                l0 l0Var2 = new l0(context);
                f1251d.add(new WeakReference(l0Var2));
                return l0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1252a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1252a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1253b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.f1253b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
