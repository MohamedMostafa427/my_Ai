package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f2661a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f2662b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2663c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray f2664d = new SparseArray();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList f2666b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f2668d;

        a(Context context, XmlPullParser xmlPullParser) {
            this.f2667c = -1;
            this.f2668d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.Ea);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == e.Fa) {
                    this.f2665a = typedArrayObtainStyledAttributes.getResourceId(index, this.f2665a);
                } else if (index == e.Ga) {
                    this.f2667c = typedArrayObtainStyledAttributes.getResourceId(index, this.f2667c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2667c);
                    context.getResources().getResourceName(this.f2667c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2668d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f2666b.add(bVar);
        }

        public int b(float f10, float f11) {
            for (int i10 = 0; i10 < this.f2666b.size(); i10++) {
                if (((b) this.f2666b.get(i10)).a(f10, f11)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f2669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f2670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f2671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f2672d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2673e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f2674f;

        b(Context context, XmlPullParser xmlPullParser) {
            this.f2669a = Float.NaN;
            this.f2670b = Float.NaN;
            this.f2671c = Float.NaN;
            this.f2672d = Float.NaN;
            this.f2673e = -1;
            this.f2674f = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.jb);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == e.kb) {
                    this.f2673e = typedArrayObtainStyledAttributes.getResourceId(index, this.f2673e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2673e);
                    context.getResources().getResourceName(this.f2673e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2674f = true;
                    }
                } else if (index == e.lb) {
                    this.f2672d = typedArrayObtainStyledAttributes.getDimension(index, this.f2672d);
                } else if (index == e.mb) {
                    this.f2670b = typedArrayObtainStyledAttributes.getDimension(index, this.f2670b);
                } else if (index == e.nb) {
                    this.f2671c = typedArrayObtainStyledAttributes.getDimension(index, this.f2671c);
                } else if (index == e.ob) {
                    this.f2669a = typedArrayObtainStyledAttributes.getDimension(index, this.f2669a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f10, float f11) {
            if (!Float.isNaN(this.f2669a) && f10 < this.f2669a) {
                return false;
            }
            if (!Float.isNaN(this.f2670b) && f11 < this.f2670b) {
                return false;
            }
            if (Float.isNaN(this.f2671c) || f10 <= this.f2671c) {
                return Float.isNaN(this.f2672d) || f11 <= this.f2672d;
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
                this.f2661a = typedArrayObtainStyledAttributes.getResourceId(index, this.f2661a);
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
                                this.f2664d.put(aVar.f2665a, aVar);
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
        a aVar = (a) this.f2664d.get(i11);
        if (aVar == null) {
            return i11;
        }
        int i12 = 0;
        if (f10 != -1.0f && f11 != -1.0f) {
            ArrayList arrayList = aVar.f2666b;
            int size = arrayList.size();
            b bVar = null;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                b bVar2 = (b) obj;
                if (bVar2.a(f10, f11)) {
                    if (i10 != bVar2.f2673e) {
                        bVar = bVar2;
                    }
                }
            }
            return bVar != null ? bVar.f2673e : aVar.f2667c;
        }
        if (aVar.f2667c != i10) {
            ArrayList arrayList2 = aVar.f2666b;
            int size2 = arrayList2.size();
            while (i12 < size2) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                if (i10 == ((b) obj2).f2673e) {
                }
            }
            return aVar.f2667c;
        }
        return i10;
    }

    public int c(int i10, int i11, int i12) {
        return d(-1, i10, i11, i12);
    }

    public int d(int i10, int i11, float f10, float f11) {
        int iB;
        if (i10 != i11) {
            a aVar = (a) this.f2664d.get(i11);
            if (aVar == null) {
                return -1;
            }
            int iB2 = aVar.b(f10, f11);
            return iB2 == -1 ? aVar.f2667c : ((b) aVar.f2666b.get(iB2)).f2673e;
        }
        a aVar2 = i11 == -1 ? (a) this.f2664d.valueAt(0) : (a) this.f2664d.get(this.f2662b);
        if (aVar2 == null) {
            return -1;
        }
        if ((this.f2663c == -1 || !((b) aVar2.f2666b.get(i10)).a(f10, f11)) && i10 != (iB = aVar2.b(f10, f11))) {
            return iB == -1 ? aVar2.f2667c : ((b) aVar2.f2666b.get(iB)).f2673e;
        }
        return i10;
    }
}
