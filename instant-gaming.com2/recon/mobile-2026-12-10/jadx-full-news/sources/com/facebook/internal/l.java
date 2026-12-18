package com.facebook.internal;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.facebook.FacebookException;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends androidx.fragment.app.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8174c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Dialog f8175a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(l this$0, Bundle bundle, FacebookException facebookException) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        this$0.p(bundle, facebookException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(l this$0, Bundle bundle, FacebookException facebookException) {
        kotlin.jvm.internal.k.f(this$0, "this$0");
        this$0.q(bundle);
    }

    private final void p(Bundle bundle, FacebookException facebookException) {
        androidx.fragment.app.p activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = activity.getIntent();
        kotlin.jvm.internal.k.e(intent, "fragmentActivity.intent");
        activity.setResult(facebookException == null ? -1 : 0, p0.p(intent, bundle, facebookException));
        activity.finish();
    }

    private final void q(Bundle bundle) {
        androidx.fragment.app.p activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = new Intent();
        if (bundle == null) {
            bundle = new Bundle();
        }
        intent.putExtras(bundle);
        activity.setResult(-1, intent);
        activity.finish();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m() {
        androidx.fragment.app.p activity;
        WebDialog webDialogA;
        if (this.f8175a == null && (activity = getActivity()) != null) {
            Intent intent = activity.getIntent();
            kotlin.jvm.internal.k.e(intent, "intent");
            Bundle bundleA = p0.A(intent);
            if (bundleA != null ? bundleA.getBoolean("is_fallback", false) : false) {
                String string = bundleA != null ? bundleA.getString(ImagesContract.URL) : null;
                if (w0.e0(string)) {
                    w0.l0("FacebookDialogFragment", "Cannot start a fallback WebDialog with an empty/missing 'url'");
                    activity.finish();
                    return;
                }
                kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
                String str = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{com.facebook.z.n()}, 1));
                kotlin.jvm.internal.k.e(str, "format(format, *args)");
                o.a aVar = o.f8197u;
                kotlin.jvm.internal.k.d(string, "null cannot be cast to non-null type kotlin.String");
                webDialogA = aVar.a(activity, string, str);
                webDialogA.B(new WebDialog.d() { // from class: com.facebook.internal.k
                    @Override // com.facebook.internal.WebDialog.d
                    public final void a(Bundle bundle, FacebookException facebookException) {
                        l.o(this.f8171a, bundle, facebookException);
                    }
                });
            } else {
                String string2 = bundleA != null ? bundleA.getString("action") : null;
                Bundle bundle = bundleA != null ? bundleA.getBundle("params") : null;
                if (w0.e0(string2)) {
                    w0.l0("FacebookDialogFragment", "Cannot start a WebDialog with an empty/missing 'actionName'");
                    activity.finish();
                    return;
                } else {
                    kotlin.jvm.internal.k.d(string2, "null cannot be cast to non-null type kotlin.String");
                    webDialogA = new WebDialog.a(activity, string2, bundle).h(new WebDialog.d() { // from class: com.facebook.internal.j
                        @Override // com.facebook.internal.WebDialog.d
                        public final void a(Bundle bundle2, FacebookException facebookException) {
                            l.n(this.f8168a, bundle2, facebookException);
                        }
                    }).a();
                }
            }
            this.f8175a = webDialogA;
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.k.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if ((this.f8175a instanceof WebDialog) && isResumed()) {
            Dialog dialog = this.f8175a;
            kotlin.jvm.internal.k.d(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
            ((WebDialog) dialog).x();
        }
    }

    @Override // androidx.fragment.app.j, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m();
    }

    @Override // androidx.fragment.app.j
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f8175a;
        if (dialog != null) {
            kotlin.jvm.internal.k.d(dialog, "null cannot be cast to non-null type android.app.Dialog");
            return dialog;
        }
        p(null, null);
        setShowsDialog(false);
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        kotlin.jvm.internal.k.e(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.j, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Dialog dialog = this.f8175a;
        if (dialog instanceof WebDialog) {
            kotlin.jvm.internal.k.d(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
            ((WebDialog) dialog).x();
        }
    }

    public final void r(Dialog dialog) {
        this.f8175a = dialog;
    }
}
