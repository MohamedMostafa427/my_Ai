package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionLayout f2027a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MotionEvent f2039m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MotionLayout.h f2042p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2043q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final t f2044r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    float f2045s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f2046t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.constraintlayout.widget.g f2028b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f2029c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2030d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f2031e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f2032f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f2033g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SparseArray f2034h = new SparseArray();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HashMap f2035i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SparseIntArray f2036j = new SparseIntArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2037k = 400;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2038l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2040n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2041o = false;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w.c f2047a;

        a(w.c cVar) {
            this.f2047a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.f2047a.a(f10);
        }
    }

    p(Context context, MotionLayout motionLayout, int i10) {
        this.f2027a = motionLayout;
        this.f2044r = new t(motionLayout);
        O(context, i10);
        SparseArray sparseArray = this.f2034h;
        int i11 = androidx.constraintlayout.widget.d.f2370a;
        sparseArray.put(i11, new androidx.constraintlayout.widget.b());
        this.f2035i.put("motion_base", Integer.valueOf(i11));
    }

    private int B(int i10) {
        int iC;
        androidx.constraintlayout.widget.g gVar = this.f2028b;
        return (gVar == null || (iC = gVar.c(i10, -1, -1)) == -1) ? i10 : iC;
    }

    private boolean L(int i10) {
        int i11 = this.f2036j.get(i10);
        int size = this.f2036j.size();
        while (i11 > 0) {
            if (i11 == i10) {
                return true;
            }
            int i12 = size - 1;
            if (size < 0) {
                return true;
            }
            i11 = this.f2036j.get(i11);
            size = i12;
        }
        return false;
    }

    private boolean M() {
        return this.f2042p != null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void O(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            b bVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                R(context, xml);
                            }
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                g gVar = new g(context, xml);
                                if (bVar != null) {
                                    bVar.f2059k.add(gVar);
                                }
                            }
                            break;
                        case -687739768:
                            if (name.equals("Include")) {
                                T(context, xml);
                            }
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                this.f2044r.a(new s(context, xml));
                            }
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                ArrayList arrayList = this.f2031e;
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.f2029c == null && !bVar.f2050b) {
                                    this.f2029c = bVar;
                                    if (bVar.f2060l != null) {
                                        this.f2029c.f2060l.x(this.f2043q);
                                    }
                                }
                                if (bVar.f2050b) {
                                    if (bVar.f2051c == -1) {
                                        this.f2032f = bVar;
                                    } else {
                                        this.f2033g.add(bVar);
                                    }
                                    this.f2031e.remove(bVar);
                                }
                            }
                            break;
                        case 312750793:
                            if (name.equals("OnClick") && bVar != null && !this.f2027a.isInEditMode()) {
                                bVar.u(context, xml);
                            }
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                if (bVar == null) {
                                    context.getResources().getResourceEntryName(i10);
                                    xml.getLineNumber();
                                }
                                if (bVar != null) {
                                    bVar.f2060l = new q(context, this.f2027a, xml);
                                }
                            }
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                U(context, xml);
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                this.f2028b = new androidx.constraintlayout.widget.g(context, xml);
                            }
                            break;
                        case 1942574248:
                            if (name.equals("include")) {
                                T(context, xml);
                            }
                            break;
                    }
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    private int R(Context context, XmlPullParser xmlPullParser) {
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.T(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int iT = -1;
        int iT2 = -1;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iT2 = t(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        bVar.f2267e = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                bVar.f2267e = 4;
                                break;
                            case "left":
                                bVar.f2267e = 2;
                                break;
                            case "none":
                                bVar.f2267e = 0;
                                break;
                            case "right":
                                bVar.f2267e = 1;
                                break;
                            case "x_right":
                                bVar.f2267e = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iT = t(context, attributeValue);
                    this.f2035i.put(g0(attributeValue), Integer.valueOf(iT));
                    bVar.f2264b = androidx.constraintlayout.motion.widget.a.c(context, iT);
                    break;
                case "stateLabels":
                    bVar.V(attributeValue);
                    break;
            }
        }
        if (iT != -1) {
            if (this.f2027a.mDebugPath != 0) {
                bVar.W(true);
            }
            bVar.F(context, xmlPullParser);
            if (iT2 != -1) {
                this.f2036j.put(iT, iT2);
            }
            this.f2034h.put(iT, bVar);
        }
        return iT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int S(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return R(context, xml);
                }
            }
            return -1;
        } catch (IOException | XmlPullParserException unused) {
            return -1;
        }
    }

    private void T(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.e.Fb);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == androidx.constraintlayout.widget.e.Gb) {
                S(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void U(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.e.V9);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == androidx.constraintlayout.widget.e.W9) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f2037k);
                this.f2037k = i11;
                if (i11 < 8) {
                    this.f2037k = 8;
                }
            } else if (index == androidx.constraintlayout.widget.e.X9) {
                this.f2038l = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void Y(int i10, MotionLayout motionLayout) {
        androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) this.f2034h.get(i10);
        bVar.f2265c = bVar.f2264b;
        int i11 = this.f2036j.get(i10);
        if (i11 > 0) {
            Y(i11, motionLayout);
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) this.f2034h.get(i11);
            if (bVar2 == null) {
                androidx.constraintlayout.motion.widget.a.c(this.f2027a.getContext(), i11);
                return;
            }
            bVar.f2265c += "/" + bVar2.f2265c;
            bVar.O(bVar2);
        } else {
            bVar.f2265c += "  layout";
            bVar.N(motionLayout);
        }
        bVar.h(bVar);
    }

    public static String g0(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf(47);
        return iIndexOf < 0 ? str : str.substring(iIndexOf + 1);
    }

    private int t(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    float A(float f10, float f11) {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return 0.0f;
        }
        return this.f2029c.f2060l.j(f10, f11);
    }

    int C() {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return 0;
        }
        return this.f2029c.f2060l.k();
    }

    float D() {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return 0.0f;
        }
        return this.f2029c.f2060l.l();
    }

    float E() {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return 0.0f;
        }
        return this.f2029c.f2060l.m();
    }

    float F() {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return 0.0f;
        }
        return this.f2029c.f2060l.n();
    }

    float G() {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return 0.0f;
        }
        return this.f2029c.f2060l.o();
    }

    public float H() {
        b bVar = this.f2029c;
        if (bVar != null) {
            return bVar.f2057i;
        }
        return 0.0f;
    }

    int I() {
        b bVar = this.f2029c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f2052d;
    }

    public b J(int i10) {
        ArrayList arrayList = this.f2031e;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            b bVar = (b) obj;
            if (bVar.f2049a == i10) {
                return bVar;
            }
        }
        return null;
    }

    public List K(int i10) {
        int iB = B(i10);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f2031e;
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            b bVar = (b) obj;
            if (bVar.f2052d == iB || bVar.f2051c == iB) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public boolean N(int i10) {
        return this.f2044r.g(i10);
    }

    public int P(String str) {
        Integer num = (Integer) this.f2035i.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String Q(int i10) {
        for (Map.Entry entry : this.f2035i.entrySet()) {
            Integer num = (Integer) entry.getValue();
            if (num != null && num.intValue() == i10) {
                return (String) entry.getKey();
            }
        }
        return null;
    }

    void V(float f10, float f11) {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return;
        }
        this.f2029c.f2060l.u(f10, f11);
    }

    void W(float f10, float f11) {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return;
        }
        this.f2029c.f2060l.v(f10, f11);
    }

    void X(MotionEvent motionEvent, int i10, MotionLayout motionLayout) {
        MotionLayout.h hVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f2042p == null) {
            this.f2042p = this.f2027a.obtainVelocityTracker();
        }
        this.f2042p.b(motionEvent);
        if (i10 != -1) {
            int action = motionEvent.getAction();
            boolean z10 = false;
            if (action == 0) {
                this.f2045s = motionEvent.getRawX();
                this.f2046t = motionEvent.getRawY();
                this.f2039m = motionEvent;
                this.f2040n = false;
                if (this.f2029c.f2060l != null) {
                    RectF rectFF = this.f2029c.f2060l.f(this.f2027a, rectF);
                    if (rectFF != null && !rectFF.contains(this.f2039m.getX(), this.f2039m.getY())) {
                        this.f2039m = null;
                        this.f2040n = true;
                        return;
                    }
                    RectF rectFP = this.f2029c.f2060l.p(this.f2027a, rectF);
                    if (rectFP == null || rectFP.contains(this.f2039m.getX(), this.f2039m.getY())) {
                        this.f2041o = false;
                    } else {
                        this.f2041o = true;
                    }
                    this.f2029c.f2060l.w(this.f2045s, this.f2046t);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f2040n) {
                float rawY = motionEvent.getRawY() - this.f2046t;
                float rawX = motionEvent.getRawX() - this.f2045s;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f2039m) == null) {
                    return;
                }
                b bVarI = i(i10, rawX, rawY, motionEvent2);
                if (bVarI != null) {
                    motionLayout.setTransition(bVarI);
                    RectF rectFP2 = this.f2029c.f2060l.p(this.f2027a, rectF);
                    if (rectFP2 != null && !rectFP2.contains(this.f2039m.getX(), this.f2039m.getY())) {
                        z10 = true;
                    }
                    this.f2041o = z10;
                    this.f2029c.f2060l.z(this.f2045s, this.f2046t);
                }
            }
        }
        if (this.f2040n) {
            return;
        }
        b bVar = this.f2029c;
        if (bVar != null && bVar.f2060l != null && !this.f2041o) {
            this.f2029c.f2060l.s(motionEvent, this.f2042p, i10, this);
        }
        this.f2045s = motionEvent.getRawX();
        this.f2046t = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (hVar = this.f2042p) == null) {
            return;
        }
        hVar.a();
        this.f2042p = null;
        int i11 = motionLayout.mCurrentState;
        if (i11 != -1) {
            h(motionLayout, i11);
        }
    }

    void Z(MotionLayout motionLayout) {
        for (int i10 = 0; i10 < this.f2034h.size(); i10++) {
            int iKeyAt = this.f2034h.keyAt(i10);
            if (L(iKeyAt)) {
                return;
            }
            Y(iKeyAt, motionLayout);
        }
    }

    public void a0(int i10, androidx.constraintlayout.widget.b bVar) {
        this.f2034h.put(i10, bVar);
    }

    public void b0(int i10) {
        b bVar = this.f2029c;
        if (bVar != null) {
            bVar.E(i10);
        } else {
            this.f2037k = i10;
        }
    }

    public void c0(boolean z10) {
        this.f2043q = z10;
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return;
        }
        this.f2029c.f2060l.x(this.f2043q);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0037  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0075 A[SYNTHETIC] */
    void d0(int i10, int i11) {
        int iC;
        int iC2;
        b bVar;
        ArrayList arrayList;
        int size;
        int i12;
        int i13;
        b bVar2;
        ArrayList arrayList2;
        int size2;
        b bVar3;
        b bVar4;
        b bVar5;
        androidx.constraintlayout.widget.g gVar = this.f2028b;
        if (gVar != null) {
            iC = gVar.c(i10, -1, -1);
            if (iC == -1) {
                iC = i10;
            }
            iC2 = this.f2028b.c(i11, -1, -1);
            if (iC2 == -1) {
            }
            bVar = this.f2029c;
            if (bVar == null && bVar.f2051c == i11 && this.f2029c.f2052d == i10) {
                return;
            }
            arrayList = this.f2031e;
            size = arrayList.size();
            i12 = 0;
            i13 = 0;
            while (true) {
                if (i13 < size) {
                    bVar2 = this.f2032f;
                    arrayList2 = this.f2033g;
                    size2 = arrayList2.size();
                    while (i12 < size2) {
                        Object obj = arrayList2.get(i12);
                        i12++;
                        bVar4 = (b) obj;
                        if (bVar4.f2051c == i11) {
                            bVar2 = bVar4;
                        }
                    }
                    bVar3 = new b(this, bVar2);
                    bVar3.f2052d = iC;
                    bVar3.f2051c = iC2;
                    if (iC != -1) {
                        this.f2031e.add(bVar3);
                    }
                    this.f2029c = bVar3;
                    return;
                }
                Object obj2 = arrayList.get(i13);
                i13++;
                bVar5 = (b) obj2;
                if ((bVar5.f2051c != iC2 && bVar5.f2052d == iC) || (bVar5.f2051c == i11 && bVar5.f2052d == i10)) {
                    break;
                }
            }
            this.f2029c = bVar5;
            if (bVar5 != null || bVar5.f2060l == null) {
            }
            this.f2029c.f2060l.x(this.f2043q);
            return;
        }
        iC = i10;
        iC2 = i11;
        bVar = this.f2029c;
        if (bVar == null) {
        }
        arrayList = this.f2031e;
        size = arrayList.size();
        i12 = 0;
        i13 = 0;
        while (true) {
            if (i13 < size) {
                bVar2 = this.f2032f;
                arrayList2 = this.f2033g;
                size2 = arrayList2.size();
                while (i12 < size2) {
                    Object obj3 = arrayList2.get(i12);
                    i12++;
                    bVar4 = (b) obj3;
                    if (bVar4.f2051c == i11) {
                        bVar2 = bVar4;
                    }
                }
                bVar3 = new b(this, bVar2);
                bVar3.f2052d = iC;
                bVar3.f2051c = iC2;
                if (iC != -1) {
                    this.f2031e.add(bVar3);
                }
                this.f2029c = bVar3;
                return;
            }
            Object obj4 = arrayList.get(i13);
            i13++;
            bVar5 = (b) obj4;
            if (bVar5.f2051c != iC2) {
            }
        }
        this.f2029c = bVar5;
        if (bVar5 != null) {
        }
    }

    public void e0(b bVar) {
        this.f2029c = bVar;
        if (bVar == null || bVar.f2060l == null) {
            return;
        }
        this.f2029c.f2060l.x(this.f2043q);
    }

    public void f(MotionLayout motionLayout, int i10) {
        ArrayList arrayList = this.f2031e;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            b bVar = (b) obj;
            if (bVar.f2061m.size() > 0) {
                ArrayList arrayList2 = bVar.f2061m;
                int size2 = arrayList2.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj2 = arrayList2.get(i12);
                    i12++;
                    ((b.a) obj2).c(motionLayout);
                }
            }
        }
        ArrayList arrayList3 = this.f2033g;
        int size3 = arrayList3.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj3 = arrayList3.get(i13);
            i13++;
            b bVar2 = (b) obj3;
            if (bVar2.f2061m.size() > 0) {
                ArrayList arrayList4 = bVar2.f2061m;
                int size4 = arrayList4.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj4 = arrayList4.get(i14);
                    i14++;
                    ((b.a) obj4).c(motionLayout);
                }
            }
        }
        ArrayList arrayList5 = this.f2031e;
        int size5 = arrayList5.size();
        int i15 = 0;
        while (i15 < size5) {
            Object obj5 = arrayList5.get(i15);
            i15++;
            b bVar3 = (b) obj5;
            if (bVar3.f2061m.size() > 0) {
                ArrayList arrayList6 = bVar3.f2061m;
                int size6 = arrayList6.size();
                int i16 = 0;
                while (i16 < size6) {
                    Object obj6 = arrayList6.get(i16);
                    i16++;
                    ((b.a) obj6).a(motionLayout, i10, bVar3);
                }
            }
        }
        ArrayList arrayList7 = this.f2033g;
        int size7 = arrayList7.size();
        int i17 = 0;
        while (i17 < size7) {
            Object obj7 = arrayList7.get(i17);
            i17++;
            b bVar4 = (b) obj7;
            if (bVar4.f2061m.size() > 0) {
                ArrayList arrayList8 = bVar4.f2061m;
                int size8 = arrayList8.size();
                int i18 = 0;
                while (i18 < size8) {
                    Object obj8 = arrayList8.get(i18);
                    i18++;
                    ((b.a) obj8).a(motionLayout, i10, bVar4);
                }
            }
        }
    }

    void f0() {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return;
        }
        this.f2029c.f2060l.A();
    }

    public boolean g(int i10, m mVar) {
        return this.f2044r.d(i10, mVar);
    }

    boolean h(MotionLayout motionLayout, int i10) {
        b bVar;
        if (M() || this.f2030d) {
            return false;
        }
        ArrayList arrayList = this.f2031e;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            b bVar2 = (b) obj;
            if (bVar2.f2062n != 0 && ((bVar = this.f2029c) != bVar2 || !bVar.D(2))) {
                if (i10 == bVar2.f2052d && (bVar2.f2062n == 4 || bVar2.f2062n == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f2062n == 4) {
                        motionLayout.transitionToEnd();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.evaluate(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState);
                        motionLayout.onNewStateAttachHandlers();
                    }
                    return true;
                }
                if (i10 == bVar2.f2051c && (bVar2.f2062n == 3 || bVar2.f2062n == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(bVar2);
                    if (bVar2.f2062n == 3) {
                        motionLayout.transitionToStart();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.evaluate(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState2);
                        motionLayout.onNewStateAttachHandlers();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    boolean h0() {
        ArrayList arrayList = this.f2031e;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (((b) obj).f2060l != null) {
                return true;
            }
        }
        b bVar = this.f2029c;
        return (bVar == null || bVar.f2060l == null) ? false : true;
    }

    public b i(int i10, float f10, float f11, MotionEvent motionEvent) {
        if (i10 == -1) {
            return this.f2029c;
        }
        List<b> listK = K(i10);
        RectF rectF = new RectF();
        float f12 = 0.0f;
        b bVar = null;
        for (b bVar2 : listK) {
            if (!bVar2.f2063o && bVar2.f2060l != null) {
                bVar2.f2060l.x(this.f2043q);
                RectF rectFP = bVar2.f2060l.p(this.f2027a, rectF);
                if (rectFP == null || motionEvent == null || rectFP.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFF = bVar2.f2060l.f(this.f2027a, rectF);
                    if (rectFF == null || motionEvent == null || rectFF.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fA = bVar2.f2060l.a(f10, f11);
                        if (bVar2.f2060l.f2081l && motionEvent != null) {
                            float x10 = motionEvent.getX() - bVar2.f2060l.f2078i;
                            float y10 = motionEvent.getY() - bVar2.f2060l.f2079j;
                            fA = ((float) (Math.atan2(f11 + y10, f10 + x10) - Math.atan2(x10, y10))) * 10.0f;
                        }
                        float f13 = fA * (bVar2.f2051c == i10 ? -1.0f : 1.1f);
                        if (f13 > f12) {
                            bVar = bVar2;
                            f12 = f13;
                        }
                    }
                }
            }
        }
        return bVar;
    }

    public void i0(int i10, View... viewArr) {
        this.f2044r.k(i10, viewArr);
    }

    public void j(boolean z10) {
        this.f2030d = z10;
    }

    public void k(int i10, boolean z10) {
        this.f2044r.e(i10, z10);
    }

    public int l() {
        b bVar = this.f2029c;
        if (bVar != null) {
            return bVar.f2064p;
        }
        return -1;
    }

    int m() {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return 0;
        }
        return this.f2029c.f2060l.d();
    }

    androidx.constraintlayout.widget.b n(int i10) {
        return o(i10, -1, -1);
    }

    androidx.constraintlayout.widget.b o(int i10, int i11, int i12) {
        int iC;
        androidx.constraintlayout.widget.g gVar = this.f2028b;
        if (gVar != null && (iC = gVar.c(i10, i11, i12)) != -1) {
            i10 = iC;
        }
        if (this.f2034h.get(i10) != null) {
            return (androidx.constraintlayout.widget.b) this.f2034h.get(i10);
        }
        androidx.constraintlayout.motion.widget.a.c(this.f2027a.getContext(), i10);
        SparseArray sparseArray = this.f2034h;
        return (androidx.constraintlayout.widget.b) sparseArray.get(sparseArray.keyAt(0));
    }

    public int[] p() {
        int size = this.f2034h.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = this.f2034h.keyAt(i10);
        }
        return iArr;
    }

    public ArrayList q() {
        return this.f2031e;
    }

    public int r() {
        b bVar = this.f2029c;
        return bVar != null ? bVar.f2056h : this.f2037k;
    }

    int s() {
        b bVar = this.f2029c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f2051c;
    }

    public Interpolator u() {
        int i10 = this.f2029c.f2053e;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(this.f2027a.getContext(), this.f2029c.f2055g);
        }
        if (i10 == -1) {
            return new a(w.c.c(this.f2029c.f2054f));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 == 5) {
            return new OvershootInterpolator();
        }
        if (i10 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public void v(m mVar) {
        b bVar = this.f2029c;
        int i10 = 0;
        if (bVar != null) {
            ArrayList arrayList = bVar.f2059k;
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((g) obj).b(mVar);
            }
            return;
        }
        b bVar2 = this.f2032f;
        if (bVar2 != null) {
            ArrayList arrayList2 = bVar2.f2059k;
            int size2 = arrayList2.size();
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                ((g) obj2).b(mVar);
            }
        }
    }

    public int[] w(String... strArr) {
        int size = this.f2034h.size();
        int[] iArr = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) this.f2034h.valueAt(i11);
            int iKeyAt = this.f2034h.keyAt(i11);
            if (bVar.H(strArr)) {
                bVar.A();
                iArr[i10] = iKeyAt;
                i10++;
            }
        }
        return Arrays.copyOf(iArr, i10);
    }

    float x() {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return 0.0f;
        }
        return this.f2029c.f2060l.g();
    }

    float y() {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return 0.0f;
        }
        return this.f2029c.f2060l.h();
    }

    boolean z() {
        b bVar = this.f2029c;
        if (bVar == null || bVar.f2060l == null) {
            return false;
        }
        return this.f2029c.f2060l.i();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f2049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f2051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f2052d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f2053e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f2054f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f2055g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f2056h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f2057i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final p f2058j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ArrayList f2059k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private q f2060l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ArrayList f2061m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f2062n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f2063o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f2064p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f2065q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f2066r;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f2067a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f2068c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f2069e;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f2068c = -1;
                this.f2069e = 17;
                this.f2067a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.e.f2407ca);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i10 = 0; i10 < indexCount; i10++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i10);
                    if (index == androidx.constraintlayout.widget.e.f2431ea) {
                        this.f2068c = typedArrayObtainStyledAttributes.getResourceId(index, this.f2068c);
                    } else if (index == androidx.constraintlayout.widget.e.f2419da) {
                        this.f2069e = typedArrayObtainStyledAttributes.getInt(index, this.f2069e);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public void a(MotionLayout motionLayout, int i10, b bVar) {
                int i11 = this.f2068c;
                View viewFindViewById = motionLayout;
                if (i11 != -1) {
                    viewFindViewById = motionLayout.findViewById(i11);
                }
                if (viewFindViewById == null) {
                    return;
                }
                int i12 = bVar.f2052d;
                int i13 = bVar.f2051c;
                if (i12 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i14 = this.f2069e;
                boolean z10 = false;
                boolean z11 = ((i14 & 1) != 0 && i10 == i12) | ((i14 & 1) != 0 && i10 == i12) | ((i14 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 && i10 == i12) | ((i14 & 16) != 0 && i10 == i13);
                if ((i14 & BlockstoreClient.MAX_SIZE) != 0 && i10 == i13) {
                    z10 = true;
                }
                if (z11 || z10) {
                    viewFindViewById.setOnClickListener(this);
                }
            }

            boolean b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.f2067a;
                if (bVar2 == bVar) {
                    return true;
                }
                int i10 = bVar2.f2051c;
                int i11 = this.f2067a.f2052d;
                if (i11 == -1) {
                    return motionLayout.mCurrentState != i10;
                }
                int i12 = motionLayout.mCurrentState;
                return i12 == i11 || i12 == i10;
            }

            public void c(MotionLayout motionLayout) {
                View viewFindViewById;
                int i10 = this.f2068c;
                if (i10 == -1 || (viewFindViewById = motionLayout.findViewById(i10)) == null) {
                    return;
                }
                viewFindViewById.setOnClickListener(null);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f2067a.f2058j.f2027a;
                if (motionLayout.isInteractionEnabled()) {
                    if (this.f2067a.f2052d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.transitionToState(this.f2067a.f2051c);
                            return;
                        }
                        b bVar = new b(this.f2067a.f2058j, this.f2067a);
                        bVar.f2052d = currentState;
                        bVar.f2051c = this.f2067a.f2051c;
                        motionLayout.setTransition(bVar);
                        motionLayout.transitionToEnd();
                        return;
                    }
                    b bVar2 = this.f2067a.f2058j.f2029c;
                    int i10 = this.f2069e;
                    boolean z10 = false;
                    boolean z11 = ((i10 & 1) == 0 && (i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) ? false : true;
                    boolean z12 = ((i10 & 16) == 0 && (i10 & BlockstoreClient.MAX_SIZE) == 0) ? false : true;
                    if (z11 && z12) {
                        b bVar3 = this.f2067a.f2058j.f2029c;
                        b bVar4 = this.f2067a;
                        if (bVar3 != bVar4) {
                            motionLayout.setTransition(bVar4);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z12 = false;
                            z10 = z11;
                        }
                    } else {
                        z10 = z11;
                    }
                    if (b(bVar2, motionLayout)) {
                        if (z10 && (this.f2069e & 1) != 0) {
                            motionLayout.setTransition(this.f2067a);
                            motionLayout.transitionToEnd();
                            return;
                        }
                        if (z12 && (this.f2069e & 16) != 0) {
                            motionLayout.setTransition(this.f2067a);
                            motionLayout.transitionToStart();
                        } else if (z10 && (this.f2069e & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0) {
                            motionLayout.setTransition(this.f2067a);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z12 || (this.f2069e & BlockstoreClient.MAX_SIZE) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.f2067a);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }
        }

        b(p pVar, b bVar) {
            this.f2049a = -1;
            this.f2050b = false;
            this.f2051c = -1;
            this.f2052d = -1;
            this.f2053e = 0;
            this.f2054f = null;
            this.f2055g = -1;
            this.f2056h = 400;
            this.f2057i = 0.0f;
            this.f2059k = new ArrayList();
            this.f2060l = null;
            this.f2061m = new ArrayList();
            this.f2062n = 0;
            this.f2063o = false;
            this.f2064p = -1;
            this.f2065q = 0;
            this.f2066r = 0;
            this.f2058j = pVar;
            this.f2056h = pVar.f2037k;
            if (bVar != null) {
                this.f2064p = bVar.f2064p;
                this.f2053e = bVar.f2053e;
                this.f2054f = bVar.f2054f;
                this.f2055g = bVar.f2055g;
                this.f2056h = bVar.f2056h;
                this.f2059k = bVar.f2059k;
                this.f2057i = bVar.f2057i;
                this.f2065q = bVar.f2065q;
            }
        }

        private void v(p pVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                if (index == androidx.constraintlayout.widget.e.ab) {
                    this.f2051c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2051c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        bVar.E(context, this.f2051c);
                        pVar.f2034h.append(this.f2051c, bVar);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f2051c = pVar.S(context, this.f2051c);
                    }
                } else if (index == androidx.constraintlayout.widget.e.bb) {
                    this.f2052d = typedArray.getResourceId(index, this.f2052d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f2052d);
                    if ("layout".equals(resourceTypeName2)) {
                        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
                        bVar2.E(context, this.f2052d);
                        pVar.f2034h.append(this.f2052d, bVar2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f2052d = pVar.S(context, this.f2052d);
                    }
                } else if (index == androidx.constraintlayout.widget.e.eb) {
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f2055g = resourceId;
                        if (resourceId != -1) {
                            this.f2053e = -2;
                        }
                    } else if (i11 == 3) {
                        String string = typedArray.getString(index);
                        this.f2054f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f2055g = typedArray.getResourceId(index, -1);
                                this.f2053e = -2;
                            } else {
                                this.f2053e = -1;
                            }
                        }
                    } else {
                        this.f2053e = typedArray.getInteger(index, this.f2053e);
                    }
                } else if (index == androidx.constraintlayout.widget.e.cb) {
                    int i12 = typedArray.getInt(index, this.f2056h);
                    this.f2056h = i12;
                    if (i12 < 8) {
                        this.f2056h = 8;
                    }
                } else if (index == androidx.constraintlayout.widget.e.gb) {
                    this.f2057i = typedArray.getFloat(index, this.f2057i);
                } else if (index == androidx.constraintlayout.widget.e.Za) {
                    this.f2062n = typedArray.getInteger(index, this.f2062n);
                } else if (index == androidx.constraintlayout.widget.e.Ya) {
                    this.f2049a = typedArray.getResourceId(index, this.f2049a);
                } else if (index == androidx.constraintlayout.widget.e.hb) {
                    this.f2063o = typedArray.getBoolean(index, this.f2063o);
                } else if (index == androidx.constraintlayout.widget.e.fb) {
                    this.f2064p = typedArray.getInteger(index, -1);
                } else if (index == androidx.constraintlayout.widget.e.db) {
                    this.f2065q = typedArray.getInteger(index, 0);
                } else if (index == androidx.constraintlayout.widget.e.ib) {
                    this.f2066r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f2052d == -1) {
                this.f2050b = true;
            }
        }

        private void w(p pVar, Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.Xa);
            v(pVar, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        public int A() {
            return this.f2052d;
        }

        public q B() {
            return this.f2060l;
        }

        public boolean C() {
            return !this.f2063o;
        }

        public boolean D(int i10) {
            return (i10 & this.f2066r) != 0;
        }

        public void E(int i10) {
            this.f2056h = Math.max(i10, 8);
        }

        public void F(boolean z10) {
            this.f2063o = !z10;
        }

        public void G(int i10, String str, int i11) {
            this.f2053e = i10;
            this.f2054f = str;
            this.f2055g = i11;
        }

        public void H(int i10) {
            q qVarB = B();
            if (qVarB != null) {
                qVarB.y(i10);
            }
        }

        public void I(int i10) {
            this.f2064p = i10;
        }

        public void t(g gVar) {
            this.f2059k.add(gVar);
        }

        public void u(Context context, XmlPullParser xmlPullParser) {
            this.f2061m.add(new a(context, this, xmlPullParser));
        }

        public int x() {
            return this.f2062n;
        }

        public int y() {
            return this.f2051c;
        }

        public int z() {
            return this.f2065q;
        }

        public b(int i10, p pVar, int i11, int i12) {
            this.f2049a = -1;
            this.f2050b = false;
            this.f2051c = -1;
            this.f2052d = -1;
            this.f2053e = 0;
            this.f2054f = null;
            this.f2055g = -1;
            this.f2056h = 400;
            this.f2057i = 0.0f;
            this.f2059k = new ArrayList();
            this.f2060l = null;
            this.f2061m = new ArrayList();
            this.f2062n = 0;
            this.f2063o = false;
            this.f2064p = -1;
            this.f2065q = 0;
            this.f2066r = 0;
            this.f2049a = i10;
            this.f2058j = pVar;
            this.f2052d = i11;
            this.f2051c = i12;
            this.f2056h = pVar.f2037k;
            this.f2065q = pVar.f2038l;
        }

        b(p pVar, Context context, XmlPullParser xmlPullParser) {
            this.f2049a = -1;
            this.f2050b = false;
            this.f2051c = -1;
            this.f2052d = -1;
            this.f2053e = 0;
            this.f2054f = null;
            this.f2055g = -1;
            this.f2056h = 400;
            this.f2057i = 0.0f;
            this.f2059k = new ArrayList();
            this.f2060l = null;
            this.f2061m = new ArrayList();
            this.f2062n = 0;
            this.f2063o = false;
            this.f2064p = -1;
            this.f2065q = 0;
            this.f2066r = 0;
            this.f2056h = pVar.f2037k;
            this.f2065q = pVar.f2038l;
            this.f2058j = pVar;
            w(pVar, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
