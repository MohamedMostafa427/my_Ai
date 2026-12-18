package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.r0;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Objects;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f3732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0 f3733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Fragment f3734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3735d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3736e = -1;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3739a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            f3739a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3739a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3739a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3739a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    f0(w wVar, g0 g0Var, Fragment fragment) {
        this.f3732a = wVar;
        this.f3733b = g0Var;
        this.f3734c = fragment;
    }

    private boolean l(View view) {
        if (view == this.f3734c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f3734c.mView) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        Bundle bundle = this.f3734c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f3734c.performActivityCreated(bundle2);
        this.f3732a.a(this.f3734c, bundle2, false);
    }

    void b() {
        Fragment fragmentK0 = FragmentManager.k0(this.f3734c.mContainer);
        Fragment parentFragment = this.f3734c.getParentFragment();
        if (fragmentK0 != null && !fragmentK0.equals(parentFragment)) {
            Fragment fragment = this.f3734c;
            FragmentStrictMode.o(fragment, fragmentK0, fragment.mContainerId);
        }
        int iJ = this.f3733b.j(this.f3734c);
        Fragment fragment2 = this.f3734c;
        fragment2.mContainer.addView(fragment2.mView, iJ);
    }

    void c() {
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        Fragment fragment = this.f3734c;
        Fragment fragment2 = fragment.mTarget;
        f0 f0VarN = null;
        if (fragment2 != null) {
            f0 f0VarN2 = this.f3733b.n(fragment2.mWho);
            if (f0VarN2 == null) {
                throw new IllegalStateException("Fragment " + this.f3734c + " declared target fragment " + this.f3734c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f3734c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            f0VarN = f0VarN2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (f0VarN = this.f3733b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f3734c + " declared target fragment " + this.f3734c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (f0VarN != null) {
            f0VarN.m();
        }
        Fragment fragment4 = this.f3734c;
        fragment4.mHost = fragment4.mFragmentManager.u0();
        Fragment fragment5 = this.f3734c;
        fragment5.mParentFragment = fragment5.mFragmentManager.x0();
        this.f3732a.g(this.f3734c, false);
        this.f3734c.performAttach();
        this.f3732a.b(this.f3734c, false);
    }

    int d() {
        Fragment fragment = this.f3734c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f3736e;
        int i10 = b.f3739a[fragment.mMaxState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.f3734c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.f3736e, 2);
                View view = this.f3734c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f3736e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        if (!this.f3734c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment3 = this.f3734c;
        ViewGroup viewGroup = fragment3.mContainer;
        SpecialEffectsController.Operation.LifecycleImpact lifecycleImpactP = viewGroup != null ? SpecialEffectsController.r(viewGroup, fragment3.getParentFragmentManager()).p(this) : null;
        if (lifecycleImpactP == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (lifecycleImpactP == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.f3734c;
            if (fragment4.mRemoving) {
                iMin = fragment4.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.f3734c;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (FragmentManager.H0(2)) {
            Objects.toString(this.f3734c);
        }
        return iMin;
    }

    void e() {
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        Bundle bundle = this.f3734c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f3734c;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            this.f3732a.h(fragment, bundle2, false);
            this.f3734c.performCreate(bundle2);
            this.f3732a.c(this.f3734c, bundle2, false);
        }
    }

    void f() {
        String resourceName;
        if (this.f3734c.mFromLayout) {
            return;
        }
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        Bundle bundle = this.f3734c.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.f3734c.performGetLayoutInflater(bundle2);
        Fragment fragment = this.f3734c;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = fragment.mContainerId;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f3734c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.q0().c(this.f3734c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f3734c;
                    if (!fragment2.mRestored) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.f3734c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f3734c.mContainerId) + " (" + resourceName + ") for fragment " + this.f3734c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    FragmentStrictMode.n(this.f3734c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f3734c;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (this.f3734c.mView != null) {
            if (FragmentManager.H0(3)) {
                Objects.toString(this.f3734c);
            }
            this.f3734c.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f3734c;
            fragment4.mView.setTag(i1.b.f13636a, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.f3734c;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            if (y0.O(this.f3734c.mView)) {
                y0.g0(this.f3734c.mView);
            } else {
                View view = this.f3734c.mView;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f3734c.performViewCreated();
            w wVar = this.f3732a;
            Fragment fragment6 = this.f3734c;
            wVar.m(fragment6, fragment6.mView, bundle2, false);
            int visibility = this.f3734c.mView.getVisibility();
            this.f3734c.setPostOnViewCreatedAlpha(this.f3734c.mView.getAlpha());
            Fragment fragment7 = this.f3734c;
            if (fragment7.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment7.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f3734c.setFocusedView(viewFindFocus);
                    if (FragmentManager.H0(2)) {
                        viewFindFocus.toString();
                        Objects.toString(this.f3734c);
                    }
                }
                this.f3734c.mView.setAlpha(0.0f);
            }
        }
        this.f3734c.mState = 2;
    }

    void g() {
        Fragment fragmentF;
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        Fragment fragment = this.f3734c;
        boolean zIsChangingConfigurations = true;
        boolean z10 = fragment.mRemoving && !fragment.isInBackStack();
        if (z10) {
            Fragment fragment2 = this.f3734c;
            if (!fragment2.mBeingSaved) {
                this.f3733b.B(fragment2.mWho, null);
            }
        }
        if (!z10 && !this.f3733b.p().q(this.f3734c)) {
            String str = this.f3734c.mTargetWho;
            if (str != null && (fragmentF = this.f3733b.f(str)) != null && fragmentF.mRetainInstance) {
                this.f3734c.mTarget = fragmentF;
            }
            this.f3734c.mState = 0;
            return;
        }
        u uVar = this.f3734c.mHost;
        if (uVar instanceof r0) {
            zIsChangingConfigurations = this.f3733b.p().n();
        } else if (uVar.f() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) uVar.f()).isChangingConfigurations();
        }
        if ((z10 && !this.f3734c.mBeingSaved) || zIsChangingConfigurations) {
            this.f3733b.p().f(this.f3734c, false);
        }
        this.f3734c.performDestroy();
        this.f3732a.d(this.f3734c, false);
        for (f0 f0Var : this.f3733b.k()) {
            if (f0Var != null) {
                Fragment fragmentK = f0Var.k();
                if (this.f3734c.mWho.equals(fragmentK.mTargetWho)) {
                    fragmentK.mTarget = this.f3734c;
                    fragmentK.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f3734c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f3733b.f(str2);
        }
        this.f3733b.s(this);
    }

    void h() {
        View view;
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        Fragment fragment = this.f3734c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f3734c.performDestroyView();
        this.f3732a.n(this.f3734c, false);
        Fragment fragment2 = this.f3734c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.n(null);
        this.f3734c.mInLayout = false;
    }

    void i() {
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        this.f3734c.performDetach();
        this.f3732a.e(this.f3734c, false);
        Fragment fragment = this.f3734c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f3733b.p().q(this.f3734c)) {
            return;
        }
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        this.f3734c.initState();
    }

    void j() {
        Fragment fragment = this.f3734c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.H0(3)) {
                Objects.toString(this.f3734c);
            }
            Bundle bundle = this.f3734c.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f3734c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), null, bundle2);
            View view = this.f3734c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f3734c;
                fragment3.mView.setTag(i1.b.f13636a, fragment3);
                Fragment fragment4 = this.f3734c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f3734c.performViewCreated();
                w wVar = this.f3732a;
                Fragment fragment5 = this.f3734c;
                wVar.m(fragment5, fragment5.mView, bundle2, false);
                this.f3734c.mState = 2;
            }
        }
    }

    Fragment k() {
        return this.f3734c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f3735d) {
            if (FragmentManager.H0(2)) {
                Objects.toString(k());
                return;
            }
            return;
        }
        try {
            this.f3735d = true;
            boolean z10 = false;
            while (true) {
                int iD = d();
                Fragment fragment = this.f3734c;
                int i10 = fragment.mState;
                if (iD == i10) {
                    if (!z10 && i10 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f3734c.mBeingSaved) {
                        if (FragmentManager.H0(3)) {
                            Objects.toString(this.f3734c);
                        }
                        this.f3733b.p().f(this.f3734c, true);
                        this.f3733b.s(this);
                        if (FragmentManager.H0(3)) {
                            Objects.toString(this.f3734c);
                        }
                        this.f3734c.initState();
                    }
                    Fragment fragment2 = this.f3734c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            SpecialEffectsController specialEffectsControllerR = SpecialEffectsController.r(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f3734c.mHidden) {
                                specialEffectsControllerR.g(this);
                            } else {
                                specialEffectsControllerR.i(this);
                            }
                        }
                        Fragment fragment3 = this.f3734c;
                        FragmentManager fragmentManager = fragment3.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.F0(fragment3);
                        }
                        Fragment fragment4 = this.f3734c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f3734c.mChildFragmentManager.H();
                    }
                    return;
                }
                if (iD <= i10) {
                    switch (i10 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f3733b.q(fragment.mWho) == null) {
                                this.f3733b.B(this.f3734c.mWho, q());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f3734c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.H0(3)) {
                                Objects.toString(this.f3734c);
                            }
                            Fragment fragment5 = this.f3734c;
                            if (fragment5.mBeingSaved) {
                                this.f3733b.B(fragment5.mWho, q());
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                r();
                            }
                            Fragment fragment6 = this.f3734c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                SpecialEffectsController.r(viewGroup2, fragment6.getParentFragmentManager()).h(this);
                            }
                            this.f3734c.mState = 3;
                            break;
                        case 4:
                            u();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i10 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                SpecialEffectsController.r(viewGroup3, fragment.getParentFragmentManager()).f(SpecialEffectsController.Operation.State.c(this.f3734c.mView.getVisibility()), this);
                            }
                            this.f3734c.mState = 4;
                            break;
                        case 5:
                            t();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z10 = true;
            }
        } finally {
            this.f3735d = false;
        }
    }

    void n() {
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        this.f3734c.performPause();
        this.f3732a.f(this.f3734c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f3734c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f3734c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.f3734c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        Fragment fragment = this.f3734c;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
        Fragment fragment2 = this.f3734c;
        fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
        FragmentState fragmentState = (FragmentState) this.f3734c.mSavedFragmentState.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE);
        if (fragmentState != null) {
            Fragment fragment3 = this.f3734c;
            fragment3.mTargetWho = fragmentState.f3666p;
            fragment3.mTargetRequestCode = fragmentState.f3667q;
            Boolean bool = fragment3.mSavedUserVisibleHint;
            if (bool != null) {
                fragment3.mUserVisibleHint = bool.booleanValue();
                this.f3734c.mSavedUserVisibleHint = null;
            } else {
                fragment3.mUserVisibleHint = fragmentState.f3668r;
            }
        }
        Fragment fragment4 = this.f3734c;
        if (fragment4.mUserVisibleHint) {
            return;
        }
        fragment4.mDeferStart = true;
    }

    void p() {
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        View focusedView = this.f3734c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            focusedView.requestFocus();
            if (FragmentManager.H0(2)) {
                focusedView.toString();
                Objects.toString(this.f3734c);
                Objects.toString(this.f3734c.mView.findFocus());
            }
        }
        this.f3734c.setFocusedView(null);
        this.f3734c.performResume();
        this.f3732a.i(this.f3734c, false);
        this.f3733b.B(this.f3734c.mWho, null);
        Fragment fragment = this.f3734c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    Bundle q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f3734c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable(RemoteConfigConstants.ResponseFieldKey.STATE, new FragmentState(this.f3734c));
        if (this.f3734c.mState > -1) {
            Bundle bundle3 = new Bundle();
            this.f3734c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f3732a.j(this.f3734c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f3734c.mSavedStateRegistryController.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleI1 = this.f3734c.mChildFragmentManager.i1();
            if (!bundleI1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleI1);
            }
            if (this.f3734c.mView != null) {
                r();
            }
            SparseArray<Parcelable> sparseArray = this.f3734c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f3734c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f3734c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void r() {
        if (this.f3734c.mView == null) {
            return;
        }
        if (FragmentManager.H0(2)) {
            Objects.toString(this.f3734c);
            Objects.toString(this.f3734c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f3734c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f3734c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f3734c.mViewLifecycleOwner.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f3734c.mSavedViewRegistryState = bundle;
    }

    void s(int i10) {
        this.f3736e = i10;
    }

    void t() {
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        this.f3734c.performStart();
        this.f3732a.k(this.f3734c, false);
    }

    void u() {
        if (FragmentManager.H0(3)) {
            Objects.toString(this.f3734c);
        }
        this.f3734c.performStop();
        this.f3732a.l(this.f3734c, false);
    }

    f0(w wVar, g0 g0Var, ClassLoader classLoader, t tVar, Bundle bundle) {
        this.f3732a = wVar;
        this.f3733b = g0Var;
        Fragment fragmentA = ((FragmentState) bundle.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE)).a(tVar, classLoader);
        this.f3734c = fragmentA;
        fragmentA.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentA.setArguments(bundle2);
        if (FragmentManager.H0(2)) {
            Objects.toString(fragmentA);
        }
    }

    f0(w wVar, g0 g0Var, Fragment fragment, Bundle bundle) {
        this.f3732a = wVar;
        this.f3733b = g0Var;
        this.f3734c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f3737a;

        a(View view) {
            this.f3737a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f3737a.removeOnAttachStateChangeListener(this);
            y0.g0(this.f3737a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
