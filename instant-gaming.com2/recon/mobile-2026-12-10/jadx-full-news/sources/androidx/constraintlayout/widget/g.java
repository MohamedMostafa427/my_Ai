package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f2666a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f2667b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2668c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray f2669d = new SparseArray();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList f2671b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2672c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f2673d;

        a(Context context, XmlPullParser xmlPullParser) {
            this.f2672c = -1;
            this.f2673d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.Ea);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == e.Fa) {
                    this.f2670a = typedArrayObtainStyledAttributes.getResourceId(index, this.f2670a);
                } else if (index == e.Ga) {
                    this.f2672c = typedArrayObtainStyledAttributes.getResourceId(index, this.f2672c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2672c);
                    context.getResources().getResourceName(this.f2672c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2673d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f2671b.add(bVar);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f2671b.size(); i10++) {
                if (((b) this.f2671b.get(i10)).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f2674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f2675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f2676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f2677d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2678e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f2679f;

        b(Context context, XmlPullParser xmlPullParser) {
            this.f2674a = Float.NaN;
            this.f2675b = Float.NaN;
            this.f2676c = Float.NaN;
            this.f2677d = Float.NaN;
            this.f2678e = -1;
            this.f2679f = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.jb);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == e.kb) {
                    this.f2678e = typedArrayObtainStyledAttributes.getResourceId(index, this.f2678e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2678e);
                    context.getResources().getResourceName(this.f2678e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2679f = true;
                    }
                } else if (index == e.lb) {
                    this.f2677d = typedArrayObtainStyledAttributes.getDimension(index, this.f2677d);
                } else if (index == e.mb) {
                    this.f2675b = typedArrayObtainStyledAttributes.getDimension(index, this.f2675b);
                } else if (index == e.nb) {
                    this.f2676c = typedArrayObtainStyledAttributes.getDimension(index, this.f2676c);
                } else if (index == e.ob) {
                    this.f2674a = typedArrayObtainStyledAttributes.getDimension(index, this.f2674a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f2674a) && f10 < this.f2674a) {
                return false;
            }
            if (!Float.isNaN(this.f2675b) && f11 < this.f2675b) {
                return false;
            }
            if (Float.isNaN(this.f2676c) || f10 <= this.f2676c) {
                return Float.isNaN(this.f2677d) || f11 <= this.f2677d;
            }
            return false;
        }
    }

    public g(Context context, XmlPullParser xmlPullParser) {
        b(context, xmlPullParser);
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.Ha);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == e.Ia) {
                this.f2666a = typedArrayObtainStyledAttributes.getResourceId(index, this.f2666a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                aVar = new a(context, xmlPullParser);
                                this.f2669d.put(aVar.f2670a, aVar);
                            }
                            break;
                        case 1301459538:
                            name.equals("LayoutDescription");
                            break;
                        case 1382829617:
                            name.equals("StateSet");
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xmlPullParser);
                                if (aVar != null) {
                                    aVar.a(bVar);
                                }
                            }
                            break;
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public int a(int i10, int i11, float f10, float f11) {
        a aVar = (a) this.f2669d.get(i11);
        if (aVar == null) {
            return i11;
        }
        int i12 = 0;
        if (f10 != -1.0f && f11 != -1.0f) {
            ArrayList arrayList = aVar.f2671b;
            int size = arrayList.size();
            b bVar = null;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                b bVar2 = (b) obj;
                if (bVar2.a(f10, f11)) {
                    if (i10 != bVar2.f2678e) {
                        bVar = bVar2;
                    }
                }
            }
            return bVar != null ? bVar.f2678e : aVar.f2672c;
        }
        if (aVar.f2672c != i10) {
            ArrayList arrayList2 = aVar.f2671b;
            int size2 = arrayList2.size();
            while (i12 < size2) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                if (i10 == ((b) obj2).f2678e) {
                }
            }
            return aVar.f2672c;
        }
        return i10;
    }

    public int c(int i10, int i11, int i12) {
        return d(-1, i10, i11, i12);
    }

    public int d(int i10, int i11, float f10, float f11) {
        int iB;
        if (i10 != i11) {
            a aVar = (a) this.f2669d.get(i11);
            if (aVar == null) {
                return -1;
            }
            int iB2 = aVar.b(f10, f11);
            return iB2 == -1 ? aVar.f2672c : ((b) aVar.f2671b.get(iB2)).f2678e;
        }
        a aVar2 = i11 == -1 ? (a) this.f2669d.valueAt(0) : (a) this.f2669d.get(this.f2667b);
        if (aVar2 == null) {
            return -1;
        }
        if ((this.f2668c == -1 || !((b) aVar2.f2671b.get(i10)).a(f10, f11)) && i10 != (iB = aVar2.b(f10, f11))) {
            return iB == -1 ? aVar2.f2672c : ((b) aVar2.f2671b.get(iB)).f2678e;
        }
        return i10;
    }
}
