package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;
import com.google.android.material.navigation.NavigationBarView;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class b {
    }

    public boolean f() {
        return false;
    }

    public abstract boolean g();

    public abstract void h(boolean z10);

    public abstract int i();

    public abstract Context j();

    public boolean k() {
        return false;
    }

    public abstract boolean n(int i10, KeyEvent keyEvent);

    public boolean o(KeyEvent keyEvent) {
        return false;
    }

    public boolean p() {
        return false;
    }

    public abstract void q(boolean z10);

    public abstract void r(boolean z10);

    public abstract void s(boolean z10);

    public abstract void t(boolean z10);

    public abstract void u(boolean z10);

    public abstract void v(boolean z10);

    public abstract void w(CharSequence charSequence);

    public androidx.appcompat.view.b x(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class C0022a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f665a;

        public C0022a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f665a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.j.f14061t);
            this.f665a = typedArrayObtainStyledAttributes.getInt(j.j.f14066u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0022a(int i10, int i11) {
            super(i10, i11);
            this.f665a = NavigationBarView.ITEM_GRAVITY_START_CENTER;
        }

        public C0022a(C0022a c0022a) {
            super((ViewGroup.MarginLayoutParams) c0022a);
            this.f665a = 0;
            this.f665a = c0022a.f665a;
        }

        public C0022a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f665a = 0;
        }
    }

    void m() {
    }

    public void l(Configuration configuration) {
    }
}
