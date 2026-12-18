package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.o0;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import j.j;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import q0.z;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class[] f787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class[] f788f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f792d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class[] f793c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f795b;

        public a(Object obj, String str) {
            this.f794a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f795b = cls.getMethod(str, f793c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f795b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f795b.invoke(this.f794a, menuItem)).booleanValue();
                }
                this.f795b.invoke(this.f794a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class b {
        q0.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f799d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f800e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f801f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f802g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f803h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f804i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f805j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f806k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f807l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f808m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f809n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f810o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f811p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f812q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f813r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f814s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f815t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f816u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f817v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f818w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f819x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f820y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f821z;

        public b(Menu menu) {
            this.f796a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private Object e(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f791c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception unused) {
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f814s).setVisible(this.f815t).setEnabled(this.f816u).setCheckable(this.f813r >= 1).setTitleCondensed(this.f807l).setIcon(this.f808m);
            int i10 = this.f817v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f821z != null) {
                if (g.this.f791c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f821z));
            }
            if (this.f813r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof androidx.appcompat.view.menu.h) {
                    ((androidx.appcompat.view.menu.h) menuItem).h(true);
                }
            }
            String str = this.f819x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f787e, g.this.f789a));
                z10 = true;
            }
            int i11 = this.f818w;
            if (i11 > 0 && !z10) {
                menuItem.setActionView(i11);
            }
            q0.b bVar = this.A;
            if (bVar != null) {
                z.a(menuItem, bVar);
            }
            z.c(menuItem, this.B);
            z.g(menuItem, this.C);
            z.b(menuItem, this.f809n, this.f810o);
            z.f(menuItem, this.f811p, this.f812q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                z.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                z.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f803h = true;
            i(this.f796a.add(this.f797b, this.f804i, this.f805j, this.f806k));
        }

        public SubMenu b() {
            this.f803h = true;
            SubMenu subMenuAddSubMenu = this.f796a.addSubMenu(this.f797b, this.f804i, this.f805j, this.f806k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f803h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f791c.obtainStyledAttributes(attributeSet, j.f14088y1);
            this.f797b = typedArrayObtainStyledAttributes.getResourceId(j.A1, 0);
            this.f798c = typedArrayObtainStyledAttributes.getInt(j.C1, 0);
            this.f799d = typedArrayObtainStyledAttributes.getInt(j.D1, 0);
            this.f800e = typedArrayObtainStyledAttributes.getInt(j.E1, 0);
            this.f801f = typedArrayObtainStyledAttributes.getBoolean(j.B1, true);
            this.f802g = typedArrayObtainStyledAttributes.getBoolean(j.f14093z1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            o0 o0VarU = o0.u(g.this.f791c, attributeSet, j.F1);
            this.f804i = o0VarU.n(j.I1, 0);
            this.f805j = (o0VarU.k(j.L1, this.f798c) & (-65536)) | (o0VarU.k(j.M1, this.f799d) & 65535);
            this.f806k = o0VarU.p(j.N1);
            this.f807l = o0VarU.p(j.O1);
            this.f808m = o0VarU.n(j.G1, 0);
            this.f809n = c(o0VarU.o(j.P1));
            this.f810o = o0VarU.k(j.W1, BlockstoreClient.MAX_SIZE);
            this.f811p = c(o0VarU.o(j.Q1));
            this.f812q = o0VarU.k(j.f13961a2, BlockstoreClient.MAX_SIZE);
            int i10 = j.R1;
            if (o0VarU.s(i10)) {
                this.f813r = o0VarU.a(i10, false) ? 1 : 0;
            } else {
                this.f813r = this.f800e;
            }
            this.f814s = o0VarU.a(j.J1, false);
            this.f815t = o0VarU.a(j.K1, this.f801f);
            this.f816u = o0VarU.a(j.H1, this.f802g);
            this.f817v = o0VarU.k(j.f13967b2, -1);
            this.f821z = o0VarU.o(j.S1);
            this.f818w = o0VarU.n(j.T1, 0);
            this.f819x = o0VarU.o(j.V1);
            String strO = o0VarU.o(j.U1);
            this.f820y = strO;
            if (strO != null && this.f818w == 0 && this.f819x == null) {
                this.A = (q0.b) e(strO, g.f788f, g.this.f790b);
            } else {
                this.A = null;
            }
            this.B = o0VarU.p(j.X1);
            this.C = o0VarU.p(j.f13973c2);
            int i11 = j.Z1;
            if (o0VarU.s(i11)) {
                this.E = a0.e(o0VarU.k(i11, -1), this.E);
            } else {
                this.E = null;
            }
            int i12 = j.Y1;
            if (o0VarU.s(i12)) {
                this.D = o0VarU.c(i12);
            } else {
                this.D = null;
            }
            o0VarU.x();
            this.f803h = false;
        }

        public void h() {
            this.f797b = 0;
            this.f798c = 0;
            this.f799d = 0;
            this.f800e = 0;
            this.f801f = true;
            this.f802g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f787e = clsArr;
        f788f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f791c = context;
        Object[] objArr = {context};
        this.f789a = objArr;
        this.f790b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            q0.b bVar2 = bVar.A;
                            if (bVar2 == null || !bVar2.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f792d == null) {
            this.f792d = a(this.f791c);
        }
        return this.f792d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof i0.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f791c.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.e) {
                    androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) menu;
                    if (eVar.H()) {
                        eVar.i0();
                        z10 = true;
                    }
                }
                c(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((androidx.appcompat.view.menu.e) menu).h0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th) {
            if (z10) {
                ((androidx.appcompat.view.menu.e) menu).h0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
