package com.facebook.internal;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.activity.result.ActivityResultRegistry;
import com.facebook.FacebookException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f8135f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f8136g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f8137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f8138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f8139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.facebook.m f8141e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f8142a = i.f8136g;

        public b() {
        }

        public abstract boolean a(Object obj, boolean z10);

        public abstract com.facebook.internal.a b(Object obj);

        public Object c() {
            return this.f8142a;
        }
    }

    protected i(Activity activity, int i10) {
        kotlin.jvm.internal.k.f(activity, "activity");
        this.f8137a = activity;
        this.f8138b = null;
        this.f8140d = i10;
        this.f8141e = null;
    }

    private final List a() {
        if (this.f8139c == null) {
            this.f8139c = g();
        }
        List list = this.f8139c;
        kotlin.jvm.internal.k.d(list, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.internal.FacebookDialogBase.ModeHandler<CONTENT of com.facebook.internal.FacebookDialogBase, RESULT of com.facebook.internal.FacebookDialogBase>>");
        return list;
    }

    private final com.facebook.internal.a d(Object obj, Object obj2) {
        com.facebook.internal.a aVarB;
        boolean z10 = obj2 == f8136g;
        Iterator it = a().iterator();
        while (true) {
            if (!it.hasNext()) {
                aVarB = null;
                break;
            }
            b bVar = (b) it.next();
            if (z10 || w0.e(bVar.c(), obj2)) {
                if (bVar.a(obj, true)) {
                    try {
                        aVarB = bVar.b(obj);
                        break;
                    } catch (FacebookException e10) {
                        com.facebook.internal.a aVarE = e();
                        h.k(aVarE, e10);
                        aVarB = aVarE;
                    }
                }
            }
        }
        if (aVarB != null) {
            return aVarB;
        }
        com.facebook.internal.a aVarE2 = e();
        h.h(aVarE2);
        return aVarE2;
    }

    public boolean b(Object obj) {
        return c(obj, f8136g);
    }

    protected boolean c(Object obj, Object mode) {
        kotlin.jvm.internal.k.f(mode, "mode");
        boolean z10 = mode == f8136g;
        for (b bVar : a()) {
            if (z10 || w0.e(bVar.c(), mode)) {
                if (bVar.a(obj, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    protected abstract com.facebook.internal.a e();

    /* JADX INFO: Access modifiers changed from: protected */
    public final Activity f() {
        Activity activity = this.f8137a;
        if (activity != null) {
            return activity;
        }
        b0 b0Var = this.f8138b;
        if (b0Var != null) {
            return b0Var.a();
        }
        return null;
    }

    protected abstract List g();

    public final int h() {
        return this.f8140d;
    }

    public final void i(com.facebook.m mVar) {
        this.f8141e = mVar;
    }

    public void j(Object obj) {
        k(obj, f8136g);
    }

    protected void k(Object obj, Object mode) {
        kotlin.jvm.internal.k.f(mode, "mode");
        com.facebook.internal.a aVarD = d(obj, mode);
        if (aVarD == null) {
            if (com.facebook.z.I()) {
                throw new IllegalStateException("No code path should ever result in a null appCall");
            }
            return;
        }
        if (f() instanceof h.d) {
            ComponentCallbacks2 componentCallbacks2F = f();
            kotlin.jvm.internal.k.d(componentCallbacks2F, "null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");
            ActivityResultRegistry activityResultRegistry = ((h.d) componentCallbacks2F).getActivityResultRegistry();
            kotlin.jvm.internal.k.e(activityResultRegistry, "registryOwner.activityResultRegistry");
            h.f(aVarD, activityResultRegistry, this.f8141e);
            aVarD.f();
            return;
        }
        b0 b0Var = this.f8138b;
        if (b0Var != null) {
            h.g(aVarD, b0Var);
            return;
        }
        Activity activity = this.f8137a;
        if (activity != null) {
            h.e(aVarD, activity);
        }
    }

    protected i(b0 fragmentWrapper, int i10) {
        kotlin.jvm.internal.k.f(fragmentWrapper, "fragmentWrapper");
        this.f8138b = fragmentWrapper;
        this.f8137a = null;
        this.f8140d = i10;
        if (fragmentWrapper.a() == null) {
            throw new IllegalArgumentException("Cannot use a fragment that is not attached to an activity");
        }
    }
}
