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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f18454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o f18455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[][] f18456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final o[] f18457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final v f18458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final v f18459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final v f18460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final v f18461h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o f18463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int[][] f18464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private o[] f18465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private v f18466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private v f18467f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private v f18468g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private v f18469h;

        private boolean k(int i10, int i11) {
            return (i11 | i10) == i10;
        }

        private void l(int i10, int i11) {
            int[][] iArr = new int[i11][];
            System.arraycopy(this.f18464c, 0, iArr, 0, i10);
            this.f18464c = iArr;
            o[] oVarArr = new o[i11];
            System.arraycopy(this.f18465d, 0, oVarArr, 0, i10);
            this.f18465d = oVarArr;
        }

        private void m() {
            this.f18463b = new o();
            this.f18464c = new int[10][];
            this.f18465d = new o[10];
        }

        public b i(int[] iArr, o oVar) {
            int i10 = this.f18462a;
            if (i10 == 0 || iArr.length == 0) {
                this.f18463b = oVar;
            }
            if (i10 >= this.f18464c.length) {
                l(i10, i10 + 10);
            }
            int[][] iArr2 = this.f18464c;
            int i11 = this.f18462a;
            iArr2[i11] = iArr;
            this.f18465d[i11] = oVar;
            this.f18462a = i11 + 1;
            return this;
        }

        public w j() {
            if (this.f18462a == 0) {
                return null;
            }
            return new w(this);
        }

        public b n(v vVar, int i10) {
            if (k(i10, 1)) {
                this.f18466e = vVar;
            }
            if (k(i10, 2)) {
                this.f18467f = vVar;
            }
            if (k(i10, 4)) {
                this.f18468g = vVar;
            }
            if (k(i10, 8)) {
                this.f18469h = vVar;
            }
            return this;
        }

        public b(w wVar) {
            int i10 = wVar.f18454a;
            this.f18462a = i10;
            this.f18463b = wVar.f18455b;
            int[][] iArr = wVar.f18456c;
            int[][] iArr2 = new int[iArr.length][];
            this.f18464c = iArr2;
            this.f18465d = new o[wVar.f18457d.length];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(wVar.f18457d, 0, this.f18465d, 0, this.f18462a);
            this.f18466e = wVar.f18458e;
            this.f18467f = wVar.f18459f;
            this.f18468g = wVar.f18460g;
            this.f18469h = wVar.f18461h;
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
        int[][] iArr2 = this.f18456c;
        for (int i10 = 0; i10 < this.f18454a; i10++) {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, k5.m.f14730h6) : theme.obtainStyledAttributes(attributeSet, k5.m.f14730h6, 0, 0);
                o oVarM = o.b(context, typedArrayObtainAttributes.getResourceId(k5.m.f14741i6, 0), typedArrayObtainAttributes.getResourceId(k5.m.f14752j6, 0)).m();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i10 = 0;
                for (int i11 = 0; i11 < attributeCount; i11++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i11);
                    if (attributeNameResource != k5.c.f14386l0 && attributeNameResource != k5.c.f14388m0) {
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
        if (!z10 || (this.f18458e == null && this.f18459f == null && this.f18460g == null && this.f18461h == null)) {
            return this.f18455b;
        }
        o.b bVarW = this.f18455b.w();
        v vVar = this.f18458e;
        if (vVar != null) {
            bVarW.F(vVar.e());
        }
        v vVar2 = this.f18459f;
        if (vVar2 != null) {
            bVarW.J(vVar2.e());
        }
        v vVar3 = this.f18460g;
        if (vVar3 != null) {
            bVarW.w(vVar3.e());
        }
        v vVar4 = this.f18461h;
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
        if (this.f18458e == null && this.f18459f == null && this.f18460g == null && this.f18461h == null) {
            return this.f18457d[iE];
        }
        o.b bVarW = this.f18457d[iE].w();
        v vVar = this.f18458e;
        if (vVar != null) {
            bVarW.F(vVar.d(iArr));
        }
        v vVar2 = this.f18459f;
        if (vVar2 != null) {
            bVarW.J(vVar2.d(iArr));
        }
        v vVar3 = this.f18460g;
        if (vVar3 != null) {
            bVarW.w(vVar3.d(iArr));
        }
        v vVar4 = this.f18461h;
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
        return this.f18454a > 1 || ((vVar = this.f18458e) != null && vVar.h()) || (((vVar2 = this.f18459f) != null && vVar2.h()) || (((vVar3 = this.f18460g) != null && vVar3.h()) || ((vVar4 = this.f18461h) != null && vVar4.h())));
    }

    public b i() {
        return new b(this);
    }

    private w(b bVar) {
        this.f18454a = bVar.f18462a;
        this.f18455b = bVar.f18463b;
        this.f18456c = bVar.f18464c;
        this.f18457d = bVar.f18465d;
        this.f18458e = bVar.f18466e;
        this.f18459f = bVar.f18467f;
        this.f18460g = bVar.f18468g;
        this.f18461h = bVar.f18469h;
    }
}
