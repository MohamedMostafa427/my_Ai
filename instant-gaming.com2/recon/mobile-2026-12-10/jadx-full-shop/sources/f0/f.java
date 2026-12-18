package f0;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class f {
    private static a a(a aVar, int i10, int i11, boolean z10, int i12) {
        if (aVar != null) {
            return aVar;
        }
        return z10 ? new a(i10, i12, i11) : new a(i10, i11);
    }

    static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayI = k.i(resources, theme, attributeSet, c0.c.B);
        float f10 = k.f(typedArrayI, xmlPullParser, "startX", c0.c.K, 0.0f);
        float f11 = k.f(typedArrayI, xmlPullParser, "startY", c0.c.L, 0.0f);
        float f12 = k.f(typedArrayI, xmlPullParser, "endX", c0.c.M, 0.0f);
        float f13 = k.f(typedArrayI, xmlPullParser, "endY", c0.c.N, 0.0f);
        float f14 = k.f(typedArrayI, xmlPullParser, "centerX", c0.c.F, 0.0f);
        float f15 = k.f(typedArrayI, xmlPullParser, "centerY", c0.c.G, 0.0f);
        int iG = k.g(typedArrayI, xmlPullParser, "type", c0.c.E, 0);
        int iB = k.b(typedArrayI, xmlPullParser, "startColor", c0.c.C, 0);
        boolean zH = k.h(xmlPullParser, "centerColor");
        int iB2 = k.b(typedArrayI, xmlPullParser, "centerColor", c0.c.J, 0);
        int iB3 = k.b(typedArrayI, xmlPullParser, "endColor", c0.c.D, 0);
        int iG2 = k.g(typedArrayI, xmlPullParser, "tileMode", c0.c.I, 0);
        float f16 = k.f(typedArrayI, xmlPullParser, "gradientRadius", c0.c.H, 0.0f);
        typedArrayI.recycle();
        a aVarA = a(c(resources, xmlPullParser, attributeSet, theme), iB, iB3, zH, iB2);
        if (iG != 1) {
            return iG != 2 ? new LinearGradient(f10, f11, f12, f13, aVarA.f13224a, aVarA.f13225b, d(iG2)) : new SweepGradient(f14, f15, aVarA.f13224a, aVarA.f13225b);
        }
        if (f16 > 0.0f) {
            return new RadialGradient(f14, f15, f16, aVarA.f13224a, aVarA.f13225b, d(iG2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    private static a c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayI = k.i(resources, theme, attributeSet, c0.c.O);
                int i10 = c0.c.P;
                boolean zHasValue = typedArrayI.hasValue(i10);
                int i11 = c0.c.Q;
                boolean zHasValue2 = typedArrayI.hasValue(i11);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayI.getColor(i10, 0);
                float f10 = typedArrayI.getFloat(i11, 0.0f);
                typedArrayI.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f10));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    private static Shader.TileMode d(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f13224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float[] f13225b;

        a(List list, List list2) {
            int size = list.size();
            this.f13224a = new int[size];
            this.f13225b = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                this.f13224a[i10] = ((Integer) list.get(i10)).intValue();
                this.f13225b[i10] = ((Float) list2.get(i10)).floatValue();
            }
        }

        a(int i10, int i11) {
            this.f13224a = new int[]{i10, i11};
            this.f13225b = new float[]{0.0f, 1.0f};
        }

        a(int i10, int i11, int i12) {
            this.f13224a = new int[]{i10, i11, i12};
            this.f13225b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
