package p5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import com.google.android.material.internal.z;
import k5.e;
import k5.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static Rect a(Context context, int i10, int i11) {
        TypedArray typedArrayI = z.i(context, null, m.f14722i4, i10, i11, new int[0]);
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(m.f14755l4, context.getResources().getDimensionPixelSize(e.f14455q0));
        int dimensionPixelSize2 = typedArrayI.getDimensionPixelSize(m.f14766m4, context.getResources().getDimensionPixelSize(e.f14457r0));
        int dimensionPixelSize3 = typedArrayI.getDimensionPixelSize(m.f14744k4, context.getResources().getDimensionPixelSize(e.f14453p0));
        int dimensionPixelSize4 = typedArrayI.getDimensionPixelSize(m.f14733j4, context.getResources().getDimensionPixelSize(e.f14451o0));
        typedArrayI.recycle();
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int i12 = layoutDirection == 1 ? dimensionPixelSize3 : dimensionPixelSize;
        if (layoutDirection != 1) {
            dimensionPixelSize = dimensionPixelSize3;
        }
        return new Rect(i12, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize4);
    }

    public static InsetDrawable b(Drawable drawable, Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}
