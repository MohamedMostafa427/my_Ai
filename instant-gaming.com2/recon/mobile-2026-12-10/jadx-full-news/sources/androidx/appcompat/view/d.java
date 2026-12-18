package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f768f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f773e;

    public d(Context context, int i10) {
        super(context);
        this.f769a = i10;
    }

    private Resources b() {
        if (this.f773e == null) {
            Configuration configuration = this.f772d;
            if (configuration == null || e(configuration)) {
                this.f773e = super.getResources();
            } else {
                this.f773e = createConfigurationContext(this.f772d).getResources();
            }
        }
        return this.f773e;
    }

    private void d() {
        boolean z10 = this.f770b == null;
        if (z10) {
            this.f770b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f770b.setTo(theme);
            }
        }
        f(this.f770b, this.f769a, z10);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f768f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f768f = configuration2;
        }
        return configuration.equals(f768f);
    }

    public void a(Configuration configuration) {
        if (this.f773e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f772d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f772d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f769a;
    }

    protected void f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f771c == null) {
            this.f771c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f771c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f770b;
        if (theme != null) {
            return theme;
        }
        if (this.f769a == 0) {
            this.f769a = j.i.f13956h;
        }
        d();
        return this.f770b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f769a != i10) {
            this.f769a = i10;
            d();
        }
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f770b = theme;
    }
}
