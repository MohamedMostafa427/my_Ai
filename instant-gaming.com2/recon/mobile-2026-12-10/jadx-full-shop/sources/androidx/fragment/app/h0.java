package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f3742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f3743b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f3745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f3746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f3747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f3748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f3749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f3750i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f3752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f3753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    CharSequence f3754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f3755n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f3756o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f3757p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f3758q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ArrayList f3760s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList f3744c = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f3751j = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f3759r = false;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f3762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3764d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f3765e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f3766f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f3767g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Lifecycle.State f3768h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Lifecycle.State f3769i;

        a() {
        }

        a(int i10, Fragment fragment) {
            this.f3761a = i10;
            this.f3762b = fragment;
            this.f3763c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f3768h = state;
            this.f3769i = state;
        }

        a(int i10, Fragment fragment, boolean z10) {
            this.f3761a = i10;
            this.f3762b = fragment;
            this.f3763c = z10;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f3768h = state;
            this.f3769i = state;
        }
    }

    h0(t tVar, ClassLoader classLoader) {
        this.f3742a = tVar;
        this.f3743b = classLoader;
    }

    public h0 b(int i10, Fragment fragment, String str) {
        m(i10, fragment, str, 1);
        return this;
    }

    h0 c(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return b(viewGroup.getId(), fragment, str);
    }

    public h0 d(Fragment fragment, String str) {
        m(0, fragment, str, 1);
        return this;
    }

    void e(a aVar) {
        this.f3744c.add(aVar);
        aVar.f3764d = this.f3745d;
        aVar.f3765e = this.f3746e;
        aVar.f3766f = this.f3747f;
        aVar.f3767g = this.f3748g;
    }

    public h0 f(Fragment fragment) {
        e(new a(7, fragment));
        return this;
    }

    public abstract int g();

    public abstract int h();

    public abstract void i();

    public abstract void j();

    public h0 k(Fragment fragment) {
        e(new a(6, fragment));
        return this;
    }

    public h0 l() {
        if (this.f3750i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f3751j = false;
        return this;
    }

    void m(int i10, Fragment fragment, String str, int i11) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            FragmentStrictMode.f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i12 = fragment.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i10);
            }
            fragment.mFragmentId = i10;
            fragment.mContainerId = i10;
        }
        e(new a(i11, fragment));
    }

    public h0 n(Fragment fragment) {
        e(new a(3, fragment));
        return this;
    }

    public h0 o(int i10, Fragment fragment) {
        return p(i10, fragment, null);
    }

    public h0 p(int i10, Fragment fragment, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        m(i10, fragment, str, 2);
        return this;
    }

    public h0 q(boolean z10) {
        this.f3759r = z10;
        return this;
    }
}
