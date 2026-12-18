package x5;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f18434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f18435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int[][] f18436c = new int[10][];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d[] f18437d = new d[10];

    private void a(int[] iArr, d dVar) {
        int i10 = this.f18434a;
        if (i10 == 0 || iArr.length == 0) {
            this.f18435b = dVar;
        }
        if (i10 >= this.f18436c.length) {
            f(i10, i10 + 10);
        }
        int[][] iArr2 = this.f18436c;
        int i11 = this.f18434a;
        iArr2[i11] = iArr;
        this.f18437d[i11] = dVar;
        this.f18434a = i11 + 1;
    }

    public static v b(Context context, TypedArray typedArray, int i10, d dVar) {
        int next;
        int resourceId = typedArray.getResourceId(i10, 0);
        if (resourceId == 0) {
            return c(o.m(typedArray, i10, dVar));
        }
        if (!context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return c(o.m(typedArray, i10, dVar));
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                v vVar = new v();
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (xml.getName().equals("selector")) {
                    vVar.i(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return vVar;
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
            return c(dVar);
        }
    }

    public static v c(d dVar) {
        v vVar = new v();
        vVar.a(StateSet.WILD_CARD, dVar);
        return vVar;
    }

    private void f(int i10, int i11) {
        int[][] iArr = new int[i11][];
        System.arraycopy(this.f18436c, 0, iArr, 0, i10);
        this.f18436c = iArr;
        d[] dVarArr = new d[i11];
        System.arraycopy(this.f18437d, 0, dVarArr, 0, i10);
        this.f18437d = dVarArr;
    }

    private int g(int[] iArr) {
        int[][] iArr2 = this.f18436c;
        for (int i10 = 0; i10 < this.f18434a; i10++) {
            if (StateSet.stateSetMatches(iArr2[i10], iArr)) {
                return i10;
            }
        }
        return -1;
    }

    private void i(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, k5.m.f14782n9) : theme.obtainStyledAttributes(attributeSet, k5.m.f14782n9, 0, 0);
                d dVarM = o.m(typedArrayObtainAttributes, k5.m.f14848t9, new a(0.0f));
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i10 = 0;
                for (int i11 = 0; i11 < attributeCount; i11++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i11);
                    if (attributeNameResource != k5.c.f14378q) {
                        int i12 = i10 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i10] = attributeNameResource;
                        i10 = i12;
                    }
                }
                a(StateSet.trimStateSet(iArr, i10), dVarM);
            }
        }
    }

    public d d(int[] iArr) {
        int iG = g(iArr);
        if (iG < 0) {
            iG = g(StateSet.WILD_CARD);
        }
        return iG < 0 ? this.f18435b : this.f18437d[iG];
    }

    public d e() {
        return this.f18435b;
    }

    public boolean h() {
        return this.f18434a > 1;
    }
}
