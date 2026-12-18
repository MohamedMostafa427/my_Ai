package com.facebook.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import androidx.activity.result.ActivityResultRegistry;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f8147a = new h();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        Bundle a();

        Bundle getParameters();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b extends i.a {
        b() {
        }

        @Override // i.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, Intent input) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(input, "input");
            return input;
        }

        @Override // i.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Pair c(int i10, Intent intent) {
            Pair pairCreate = Pair.create(Integer.valueOf(i10), intent);
            kotlin.jvm.internal.j.e(pairCreate, "create(resultCode, intent)");
            return pairCreate;
        }
    }

    private h() {
    }

    public static final boolean b(f feature) {
        kotlin.jvm.internal.j.f(feature, "feature");
        return c(feature).d() != -1;
    }

    public static final q0.f c(f feature) {
        kotlin.jvm.internal.j.f(feature, "feature");
        String strN = com.facebook.z.n();
        String strB = feature.b();
        return q0.w(strB, f8147a.d(strN, strB, feature));
    }

    private final int[] d(String str, String str2, f fVar) {
        int[] iArrC;
        s.b bVarA = s.H.a(str, str2, fVar.name());
        return (bVarA == null || (iArrC = bVarA.c()) == null) ? new int[]{fVar.a()} : iArrC;
    }

    public static final void e(com.facebook.internal.a appCall, Activity activity) {
        kotlin.jvm.internal.j.f(appCall, "appCall");
        kotlin.jvm.internal.j.f(activity, "activity");
        activity.startActivityForResult(appCall.e(), appCall.d());
        appCall.f();
    }

    public static final void f(com.facebook.internal.a appCall, ActivityResultRegistry registry, com.facebook.m mVar) {
        kotlin.jvm.internal.j.f(appCall, "appCall");
        kotlin.jvm.internal.j.f(registry, "registry");
        Intent intentE = appCall.e();
        if (intentE == null) {
            return;
        }
        m(registry, mVar, intentE, appCall.d());
        appCall.f();
    }

    public static final void g(com.facebook.internal.a appCall, b0 fragmentWrapper) {
        kotlin.jvm.internal.j.f(appCall, "appCall");
        kotlin.jvm.internal.j.f(fragmentWrapper, "fragmentWrapper");
        fragmentWrapper.d(appCall.e(), appCall.d());
        appCall.f();
    }

    public static final void h(com.facebook.internal.a appCall) {
        kotlin.jvm.internal.j.f(appCall, "appCall");
        k(appCall, new FacebookException("Unable to show the provided content via the web or the installed version of the Facebook app. Some dialogs are only supported starting API 14."));
    }

    public static final void i(com.facebook.internal.a appCall, FacebookException facebookException) {
        kotlin.jvm.internal.j.f(appCall, "appCall");
        if (facebookException == null) {
            return;
        }
        z0.f(com.facebook.z.m());
        Intent intent = new Intent();
        intent.setClass(com.facebook.z.m(), FacebookActivity.class);
        intent.setAction("PassThrough");
        q0.F(intent, appCall.c().toString(), null, q0.z(), q0.j(facebookException));
        appCall.g(intent);
    }

    public static final void j(com.facebook.internal.a appCall, a parameterProvider, f feature) {
        kotlin.jvm.internal.j.f(appCall, "appCall");
        kotlin.jvm.internal.j.f(parameterProvider, "parameterProvider");
        kotlin.jvm.internal.j.f(feature, "feature");
        Context contextM = com.facebook.z.m();
        String strB = feature.b();
        q0.f fVarC = c(feature);
        int iD = fVarC.d();
        if (iD == -1) {
            throw new FacebookException("Cannot present this dialog. This likely means that the Facebook app is not installed.");
        }
        Bundle parameters = q0.E(iD) ? parameterProvider.getParameters() : parameterProvider.a();
        if (parameters == null) {
            parameters = new Bundle();
        }
        Intent intentN = q0.n(contextM, appCall.c().toString(), strB, fVarC, parameters);
        if (intentN == null) {
            throw new FacebookException("Unable to create Intent; this likely means theFacebook app is not installed.");
        }
        appCall.g(intentN);
    }

    public static final void k(com.facebook.internal.a appCall, FacebookException facebookException) {
        kotlin.jvm.internal.j.f(appCall, "appCall");
        i(appCall, facebookException);
    }

    public static final void l(com.facebook.internal.a appCall, String str, Bundle bundle) {
        kotlin.jvm.internal.j.f(appCall, "appCall");
        z0.f(com.facebook.z.m());
        z0.h(com.facebook.z.m());
        Bundle bundle2 = new Bundle();
        bundle2.putString("action", str);
        bundle2.putBundle("params", bundle);
        Intent intent = new Intent();
        q0.F(intent, appCall.c().toString(), str, q0.z(), bundle2);
        intent.setClass(com.facebook.z.m(), FacebookActivity.class);
        intent.setAction("FacebookDialogFragment");
        appCall.g(intent);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, h.b] */
    public static final void m(ActivityResultRegistry registry, final com.facebook.m mVar, Intent intent, final int i10) {
        kotlin.jvm.internal.j.f(registry, "registry");
        kotlin.jvm.internal.j.f(intent, "intent");
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? M = registry.m("facebook-dialog-request-" + i10, new b(), new h.a() { // from class: com.facebook.internal.g
            @Override // h.a
            public final void a(Object obj) {
                h.n(mVar, i10, ref$ObjectRef, (Pair) obj);
            }
        });
        ref$ObjectRef.element = M;
        if (M != 0) {
            M.b(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void n(com.facebook.m mVar, int i10, Ref$ObjectRef launcher, Pair pair) {
        kotlin.jvm.internal.j.f(launcher, "$launcher");
        if (mVar == null) {
            mVar = new CallbackManagerImpl();
        }
        Object obj = pair.first;
        kotlin.jvm.internal.j.e(obj, "result.first");
        mVar.a(i10, ((Number) obj).intValue(), (Intent) pair.second);
        h.b bVar = (h.b) launcher.element;
        if (bVar != null) {
            synchronized (bVar) {
                bVar.d();
                launcher.element = null;
                z7.m mVar2 = z7.m.f18844a;
            }
        }
    }
}
