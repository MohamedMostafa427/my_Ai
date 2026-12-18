package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f763f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f768e;

    public d(Context context, int i10) {
        super(context);
        this.f764a = i10;
    }

    private Resources b() {
        if (this.f768e == null) {
            Configuration configuration = this.f767d;
            if (configuration == null || e(configuration)) {
                this.f768e = super.getResources();
            } else {
                this.f768e = createConfigurationContext(this.f767d).getResources();
            }
        }
        return this.f768e;
    }

    private void d() {
        boolean z10 = this.f765b == null;
        if (z10) {
            this.f765b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f765b.setTo(theme);
            }
        }
        f(this.f765b, this.f764a, z10);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f763f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f763f = configuration2;
        }
        return configuration.equals(f763f);
    }

    public void a(Configuration configuration) {
        if (this.f768e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f767d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f767d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f764a;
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
        if (this.f766c == null) {
            this.f766c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f766c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f765b;
        if (theme != null) {
            return theme;
        }
        if (this.f764a == 0) {
            this.f764a = j.i.f13973h;
        }
        d();
        return this.f765b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f764a != i10) {
            this.f764a = i10;
            d();
        }
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f765b = theme;
    }
}
