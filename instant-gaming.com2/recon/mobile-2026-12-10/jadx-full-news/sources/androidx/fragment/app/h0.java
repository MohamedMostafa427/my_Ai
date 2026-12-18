package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f3747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f3748b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f3750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f3751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f3752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f3753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f3754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f3755i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f3757k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f3758l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    CharSequence f3759m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f3760n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    CharSequence f3761o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f3762p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f3763q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ArrayList f3765s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList f3749c = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f3756j = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f3764r = false;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f3767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3769d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f3770e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f3771f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f3772g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Lifecycle.State f3773h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Lifecycle.State f3774i;

        a() {
        }

        a(int i10, Fragment fragment) {
            this.f3766a = i10;
            this.f3767b = fragment;
            this.f3768c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f3773h = state;
            this.f3774i = state;
        }

        a(int i10, Fragment fragment, boolean z10) {
            this.f3766a = i10;
            this.f3767b = fragment;
            this.f3768c = z10;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f3773h = state;
            this.f3774i = state;
        }
    }

    h0(t tVar, ClassLoader classLoader) {
        this.f3747a = tVar;
        this.f3748b = classLoader;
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
        this.f3749c.add(aVar);
        aVar.f3769d = this.f3750d;
        aVar.f3770e = this.f3751e;
        aVar.f3771f = this.f3752f;
        aVar.f3772g = this.f3753g;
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
        if (this.f3755i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f3756j = false;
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
        this.f3764r = z10;
        return this;
    }
}
