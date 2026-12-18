package p5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import com.google.android.material.internal.z;
import k5.e;
import k5.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static Rect a(Context context, int i10, int i11) {
        TypedArray typedArrayI = z.i(context, null, m.f14739i4, i10, i11, new int[0]);
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(m.f14772l4, context.getResources().getDimensionPixelSize(e.f14472q0));
        int dimensionPixelSize2 = typedArrayI.getDimensionPixelSize(m.f14783m4, context.getResources().getDimensionPixelSize(e.f14474r0));
        int dimensionPixelSize3 = typedArrayI.getDimensionPixelSize(m.f14761k4, context.getResources().getDimensionPixelSize(e.f14470p0));
        int dimensionPixelSize4 = typedArrayI.getDimensionPixelSize(m.f14750j4, context.getResources().getDimensionPixelSize(e.f14468o0));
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
