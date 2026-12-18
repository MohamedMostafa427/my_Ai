package x5;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f18438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o f18439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[][] f18440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final o[] f18441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final v f18442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final v f18443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final v f18444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final v f18445h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o f18447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int[][] f18448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private o[] f18449d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private v f18450e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private v f18451f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private v f18452g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private v f18453h;

        private boolean k(int i10, int i11) {
            return (i11 | i10) == i10;
        }

        private void l(int i10, int i11) {
            int[][] iArr = new int[i11][];
            System.arraycopy(this.f18448c, 0, iArr, 0, i10);
            this.f18448c = iArr;
            o[] oVarArr = new o[i11];
            System.arraycopy(this.f18449d, 0, oVarArr, 0, i10);
            this.f18449d = oVarArr;
        }

        private void m() {
            this.f18447b = new o();
            this.f18448c = new int[10][];
            this.f18449d = new o[10];
        }

        public b i(int[] iArr, o oVar) {
            int i10 = this.f18446a;
            if (i10 == 0 || iArr.length == 0) {
                this.f18447b = oVar;
            }
            if (i10 >= this.f18448c.length) {
                l(i10, i10 + 10);
            }
            int[][] iArr2 = this.f18448c;
            int i11 = this.f18446a;
            iArr2[i11] = iArr;
            this.f18449d[i11] = oVar;
            this.f18446a = i11 + 1;
            return this;
        }

        public w j() {
            if (this.f18446a == 0) {
                return null;
            }
            return new w(this);
        }

        public b n(v vVar, int i10) {
            if (k(i10, 1)) {
                this.f18450e = vVar;
            }
            if (k(i10, 2)) {
                this.f18451f = vVar;
            }
            if (k(i10, 4)) {
                this.f18452g = vVar;
            }
            if (k(i10, 8)) {
                this.f18453h = vVar;
            }
            return this;
        }

        public b(w wVar) {
            int i10 = wVar.f18438a;
            this.f18446a = i10;
            this.f18447b = wVar.f18439b;
            int[][] iArr = wVar.f18440c;
            int[][] iArr2 = new int[iArr.length][];
            this.f18448c = iArr2;
            this.f18449d = new o[wVar.f18441d.length];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(wVar.f18441d, 0, this.f18449d, 0, this.f18446a);
            this.f18450e = wVar.f18442e;
            this.f18451f = wVar.f18443f;
            this.f18452g = wVar.f18444g;
            this.f18453h = wVar.f18445h;
        }

        public b(o oVar) {
            m();
            i(StateSet.WILD_CARD, oVar);
        }

        private b(Context context, int i10) {
            int next;
            m();
            try {
                XmlResourceParser xml = context.getResources().getXml(i10);
                try {
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    if (next == 2) {
                        if (xml.getName().equals("selector")) {
                            w.g(this, context, xml, attributeSetAsAttributeSet, context.getTheme());
                        }
                        xml.close();
                        return;
                    }
                    throw new XmlPullParserException("No start tag found");
                } catch (Throwable th) {
                    if (xml != null) {
                        try {
                            xml.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
                m();
            }
        }
    }

    public static w b(Context context, TypedArray typedArray, int i10) {
        int resourceId = typedArray.getResourceId(i10, 0);
        if (resourceId != 0 && Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return new b(context, resourceId).j();
        }
        return null;
    }

    private int e(int[] iArr) {
        int[][] iArr2 = this.f18440c;
        for (int i10 = 0; i10 < this.f18438a; i10++) {
            if (StateSet.stateSetMatches(iArr2[i10], iArr)) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(b bVar, Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, k5.m.f14713h6) : theme.obtainStyledAttributes(attributeSet, k5.m.f14713h6, 0, 0);
                o oVarM = o.b(context, typedArrayObtainAttributes.getResourceId(k5.m.f14724i6, 0), typedArrayObtainAttributes.getResourceId(k5.m.f14735j6, 0)).m();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i10 = 0;
                for (int i11 = 0; i11 < attributeCount; i11++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i11);
                    if (attributeNameResource != k5.c.f14369l0 && attributeNameResource != k5.c.f14371m0) {
                        int i12 = i10 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i10] = attributeNameResource;
                        i10 = i12;
                    }
                }
                bVar.i(StateSet.trimStateSet(iArr, i10), oVarM);
            }
        }
    }

    public static int h(int i10) {
        int i11 = i10 & 5;
        return ((i10 & 10) >> 1) | (i11 << 1);
    }

    public o c(boolean z10) {
        if (!z10 || (this.f18442e == null && this.f18443f == null && this.f18444g == null && this.f18445h == null)) {
            return this.f18439b;
        }
        o.b bVarW = this.f18439b.w();
        v vVar = this.f18442e;
        if (vVar != null) {
            bVarW.F(vVar.e());
        }
        v vVar2 = this.f18443f;
        if (vVar2 != null) {
            bVarW.J(vVar2.e());
        }
        v vVar3 = this.f18444g;
        if (vVar3 != null) {
            bVarW.w(vVar3.e());
        }
        v vVar4 = this.f18445h;
        if (vVar4 != null) {
            bVarW.A(vVar4.e());
        }
        return bVarW.m();
    }

    protected o d(int[] iArr) {
        int iE = e(iArr);
        if (iE < 0) {
            iE = e(StateSet.WILD_CARD);
        }
        if (this.f18442e == null && this.f18443f == null && this.f18444g == null && this.f18445h == null) {
            return this.f18441d[iE];
        }
        o.b bVarW = this.f18441d[iE].w();
        v vVar = this.f18442e;
        if (vVar != null) {
            bVarW.F(vVar.d(iArr));
        }
        v vVar2 = this.f18443f;
        if (vVar2 != null) {
            bVarW.J(vVar2.d(iArr));
        }
        v vVar3 = this.f18444g;
        if (vVar3 != null) {
            bVarW.w(vVar3.d(iArr));
        }
        v vVar4 = this.f18445h;
        if (vVar4 != null) {
            bVarW.A(vVar4.d(iArr));
        }
        return bVarW.m();
    }

    public boolean f() {
        v vVar;
        v vVar2;
        v vVar3;
        v vVar4;
        return this.f18438a > 1 || ((vVar = this.f18442e) != null && vVar.h()) || (((vVar2 = this.f18443f) != null && vVar2.h()) || (((vVar3 = this.f18444g) != null && vVar3.h()) || ((vVar4 = this.f18445h) != null && vVar4.h())));
    }

    public b i() {
        return new b(this);
    }

    private w(b bVar) {
        this.f18438a = bVar.f18446a;
        this.f18439b = bVar.f18447b;
        this.f18440c = bVar.f18448c;
        this.f18441d = bVar.f18449d;
        this.f18442e = bVar.f18450e;
        this.f18443f = bVar.f18451f;
        this.f18444g = bVar.f18452g;
        this.f18445h = bVar.f18453h;
    }
}
