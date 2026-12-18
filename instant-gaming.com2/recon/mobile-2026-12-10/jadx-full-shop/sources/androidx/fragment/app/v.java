package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class v implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final FragmentManager f3853a;

    v(FragmentManager fragmentManager) {
        this.f3853a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        f0 f0VarU;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f3853a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i1.c.f13656a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(i1.c.f13657b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(i1.c.f13658c, -1);
        String string = typedArrayObtainStyledAttributes.getString(i1.c.f13659d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !t.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentG0 = resourceId != -1 ? this.f3853a.g0(resourceId) : null;
        if (fragmentG0 == null && string != null) {
            fragmentG0 = this.f3853a.h0(string);
        }
        if (fragmentG0 == null && id != -1) {
            fragmentG0 = this.f3853a.g0(id);
        }
        if (fragmentG0 == null) {
            fragmentG0 = this.f3853a.s0().a(context.getClassLoader(), attributeValue);
            fragmentG0.mFromLayout = true;
            fragmentG0.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentG0.mContainerId = id;
            fragmentG0.mTag = string;
            fragmentG0.mInLayout = true;
            FragmentManager fragmentManager = this.f3853a;
            fragmentG0.mFragmentManager = fragmentManager;
            fragmentG0.mHost = fragmentManager.u0();
            fragmentG0.onInflate(this.f3853a.u0().f(), attributeSet, fragmentG0.mSavedFragmentState);
            f0VarU = this.f3853a.h(fragmentG0);
            if (FragmentManager.H0(2)) {
                fragmentG0.toString();
                Integer.toHexString(resourceId);
            }
        } else {
            if (fragmentG0.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentG0.mInLayout = true;
            FragmentManager fragmentManager2 = this.f3853a;
            fragmentG0.mFragmentManager = fragmentManager2;
            fragmentG0.mHost = fragmentManager2.u0();
            fragmentG0.onInflate(this.f3853a.u0().f(), attributeSet, fragmentG0.mSavedFragmentState);
            f0VarU = this.f3853a.u(fragmentG0);
            if (FragmentManager.H0(2)) {
                fragmentG0.toString();
                Integer.toHexString(resourceId);
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        FragmentStrictMode.g(fragmentG0, viewGroup);
        fragmentG0.mContainer = viewGroup;
        f0VarU.m();
        f0VarU.j();
        View view2 = fragmentG0.mView;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentG0.mView.getTag() == null) {
            fragmentG0.mView.setTag(string);
        }
        fragmentG0.mView.addOnAttachStateChangeListener(new a(f0VarU));
        return fragmentG0.mView;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0 f3854a;

        a(f0 f0Var) {
            this.f3854a = f0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.f3854a.k();
            this.f3854a.m();
            SpecialEffectsController.r((ViewGroup) fragmentK.mView.getParent(), v.this.f3853a).n();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
