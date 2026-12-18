package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f2244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.constraintlayout.widget.b f2245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2246c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f2247d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray f2248e = new SparseArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SparseArray f2249f = new SparseArray();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class C0027a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList f2251b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        androidx.constraintlayout.widget.b f2253d;

        C0027a(Context context, XmlPullParser xmlPullParser) {
            this.f2252c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.Ea);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == e.Fa) {
                    this.f2250a = typedArrayObtainStyledAttributes.getResourceId(index, this.f2250a);
                } else if (index == e.Ga) {
                    this.f2252c = typedArrayObtainStyledAttributes.getResourceId(index, this.f2252c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2252c);
                    context.getResources().getResourceName(this.f2252c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.f2253d = bVar;
                        bVar.o(context, this.f2252c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f2251b.add(bVar);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f2251b.size(); i10++) {
                if (((b) this.f2251b.get(i10)).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f2254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f2255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f2256c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f2257d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2258e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.constraintlayout.widget.b f2259f;

        b(Context context, XmlPullParser xmlPullParser) {
            this.f2254a = Float.NaN;
            this.f2255b = Float.NaN;
            this.f2256c = Float.NaN;
            this.f2257d = Float.NaN;
            this.f2258e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.jb);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == e.kb) {
                    this.f2258e = typedArrayObtainStyledAttributes.getResourceId(index, this.f2258e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2258e);
                    context.getResources().getResourceName(this.f2258e);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.f2259f = bVar;
                        bVar.o(context, this.f2258e);
                    }
                } else if (index == e.lb) {
                    this.f2257d = typedArrayObtainStyledAttributes.getDimension(index, this.f2257d);
                } else if (index == e.mb) {
                    this.f2255b = typedArrayObtainStyledAttributes.getDimension(index, this.f2255b);
                } else if (index == e.nb) {
                    this.f2256c = typedArrayObtainStyledAttributes.getDimension(index, this.f2256c);
                } else if (index == e.ob) {
                    this.f2254a = typedArrayObtainStyledAttributes.getDimension(index, this.f2254a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f2254a) && f10 < this.f2254a) {
                return false;
            }
            if (!Float.isNaN(this.f2255b) && f11 < this.f2255b) {
                return false;
            }
            if (Float.isNaN(this.f2256c) || f10 <= this.f2256c) {
                return Float.isNaN(this.f2257d) || f11 <= this.f2257d;
            }
            return false;
        }
    }

    a(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f2244a = constraintLayout;
        a(context, i10);
    }

    private void a(Context context, int i10) {
        String str;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            C0027a c0027a = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                C0027a c0027a2 = new C0027a(context, xml);
                                this.f2248e.put(c0027a2.f2250a, c0027a2);
                                c0027a = c0027a2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xml);
                                if (c0027a != null) {
                                    c0027a.a(bVar);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1 && attributeValue.length() > 1) {
                    identifier = Integer.parseInt(attributeValue.substring(1));
                }
                bVar.F(context, xmlPullParser);
                this.f2249f.put(identifier, bVar);
                return;
            }
        }
    }

    public void d(int i10, float f10, float f11) {
        int iB;
        int i11 = this.f2246c;
        if (i11 != i10) {
            this.f2246c = i10;
            C0027a c0027a = (C0027a) this.f2248e.get(i10);
            int iB2 = c0027a.b(f10, f11);
            androidx.constraintlayout.widget.b bVar = iB2 == -1 ? c0027a.f2253d : ((b) c0027a.f2251b.get(iB2)).f2259f;
            if (iB2 != -1) {
                int i12 = ((b) c0027a.f2251b.get(iB2)).f2258e;
            }
            if (bVar == null) {
                return;
            }
            this.f2247d = iB2;
            bVar.i(this.f2244a);
            return;
        }
        C0027a c0027a2 = i10 == -1 ? (C0027a) this.f2248e.valueAt(0) : (C0027a) this.f2248e.get(i11);
        int i13 = this.f2247d;
        if ((i13 == -1 || !((b) c0027a2.f2251b.get(i13)).a(f10, f11)) && this.f2247d != (iB = c0027a2.b(f10, f11))) {
            androidx.constraintlayout.widget.b bVar2 = iB == -1 ? this.f2245b : ((b) c0027a2.f2251b.get(iB)).f2259f;
            if (iB != -1) {
                int i14 = ((b) c0027a2.f2251b.get(iB)).f2258e;
            }
            if (bVar2 == null) {
                return;
            }
            this.f2247d = iB;
            bVar2.i(this.f2244a);
        }
    }

    public void c(c cVar) {
    }
}
