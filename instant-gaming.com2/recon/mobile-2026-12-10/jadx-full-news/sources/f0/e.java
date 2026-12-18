package f0;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {
        static int a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d[] f13195a;

        public c(d[] dVarArr) {
            this.f13195a = dVarArr;
        }

        public d[] a() {
            return this.f13195a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f13196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f13198c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f13199d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f13200e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f13201f;

        public d(String str, int i10, boolean z10, String str2, int i11, int i12) {
            this.f13196a = str;
            this.f13197b = i10;
            this.f13198c = z10;
            this.f13199d = str2;
            this.f13200e = i11;
            this.f13201f = i12;
        }

        public String a() {
            return this.f13196a;
        }

        public int b() {
            return this.f13201f;
        }

        public int c() {
            return this.f13200e;
        }

        public String d() {
            return this.f13199d;
        }

        public int e() {
            return this.f13197b;
        }

        public boolean f() {
            return this.f13198c;
        }
    }

    /* JADX INFO: renamed from: f0.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0164e implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m0.e f13202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m0.e f13203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f13205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f13206e;

        public C0164e(m0.e eVar, m0.e eVar2, int i10, int i11, String str) {
            this.f13202a = eVar;
            this.f13203b = eVar2;
            this.f13205d = i10;
            this.f13204c = i11;
            this.f13206e = str;
        }

        public m0.e a() {
            return this.f13203b;
        }

        public int b() {
            return this.f13205d;
        }

        public m0.e c() {
            return this.f13202a;
        }

        public String d() {
            return this.f13206e;
        }

        public int e() {
            return this.f13204c;
        }
    }

    private static int a(TypedArray typedArray, int i10) {
        return a.a(typedArray, i10);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List c(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), c0.c.f6341h);
        String string = typedArrayObtainAttributes.getString(c0.c.f6342i);
        String string2 = typedArrayObtainAttributes.getString(c0.c.f6347n);
        String string3 = typedArrayObtainAttributes.getString(c0.c.f6348o);
        String string4 = typedArrayObtainAttributes.getString(c0.c.f6344k);
        int resourceId = typedArrayObtainAttributes.getResourceId(c0.c.f6343j, 0);
        int integer = typedArrayObtainAttributes.getInteger(c0.c.f6345l, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(c0.c.f6346m, 500);
        String string5 = typedArrayObtainAttributes.getString(c0.c.f6349p);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            List listC = c(resources, resourceId);
            return new C0164e(new m0.e(string, string2, string3, listC), string4 != null ? new m0.e(string, string2, string4, listC) : null, integer, integer2, string5);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    private static d f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), c0.c.f6350q);
        int i10 = c0.c.f6359z;
        if (!typedArrayObtainAttributes.hasValue(i10)) {
            i10 = c0.c.f6352s;
        }
        int i11 = typedArrayObtainAttributes.getInt(i10, 400);
        int i12 = c0.c.f6357x;
        if (!typedArrayObtainAttributes.hasValue(i12)) {
            i12 = c0.c.f6353t;
        }
        boolean z10 = 1 == typedArrayObtainAttributes.getInt(i12, 0);
        int i13 = c0.c.A;
        if (!typedArrayObtainAttributes.hasValue(i13)) {
            i13 = c0.c.f6354u;
        }
        int i14 = c0.c.f6358y;
        if (!typedArrayObtainAttributes.hasValue(i14)) {
            i14 = c0.c.f6355v;
        }
        String string = typedArrayObtainAttributes.getString(i14);
        int i15 = typedArrayObtainAttributes.getInt(i13, 0);
        int i16 = c0.c.f6356w;
        if (!typedArrayObtainAttributes.hasValue(i16)) {
            i16 = c0.c.f6351r;
        }
        int resourceId = typedArrayObtainAttributes.getResourceId(i16, 0);
        String string2 = typedArrayObtainAttributes.getString(i16);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new d(string2, i11, z10, string, i15, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    private static List h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
