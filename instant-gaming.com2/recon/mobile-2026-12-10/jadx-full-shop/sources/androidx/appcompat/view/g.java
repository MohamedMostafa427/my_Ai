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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class[] f782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class[] f783f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f787d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class[] f788c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f790b;

        public a(Object obj, String str) {
            this.f789a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f790b = cls.getMethod(str, f788c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f790b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f790b.invoke(this.f789a, menuItem)).booleanValue();
                }
                this.f790b.invoke(this.f789a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class b {
        q0.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f796f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f797g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f798h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f799i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f800j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f801k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f802l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f803m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f804n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f805o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f806p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f807q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f808r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f809s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f810t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f811u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f812v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f813w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f814x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f815y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f816z;

        public b(Menu menu) {
            this.f791a = menu;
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
                Constructor<?> constructor = Class.forName(str, false, g.this.f786c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception unused) {
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f809s).setVisible(this.f810t).setEnabled(this.f811u).setCheckable(this.f808r >= 1).setTitleCondensed(this.f802l).setIcon(this.f803m);
            int i10 = this.f812v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f816z != null) {
                if (g.this.f786c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f816z));
            }
            if (this.f808r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof androidx.appcompat.view.menu.h) {
                    ((androidx.appcompat.view.menu.h) menuItem).h(true);
                }
            }
            String str = this.f814x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f782e, g.this.f784a));
                z10 = true;
            }
            int i11 = this.f813w;
            if (i11 > 0 && !z10) {
                menuItem.setActionView(i11);
            }
            q0.b bVar = this.A;
            if (bVar != null) {
                z.a(menuItem, bVar);
            }
            z.c(menuItem, this.B);
            z.g(menuItem, this.C);
            z.b(menuItem, this.f804n, this.f805o);
            z.f(menuItem, this.f806p, this.f807q);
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
            this.f798h = true;
            i(this.f791a.add(this.f792b, this.f799i, this.f800j, this.f801k));
        }

        public SubMenu b() {
            this.f798h = true;
            SubMenu subMenuAddSubMenu = this.f791a.addSubMenu(this.f792b, this.f799i, this.f800j, this.f801k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f798h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f786c.obtainStyledAttributes(attributeSet, j.f14105y1);
            this.f792b = typedArrayObtainStyledAttributes.getResourceId(j.A1, 0);
            this.f793c = typedArrayObtainStyledAttributes.getInt(j.C1, 0);
            this.f794d = typedArrayObtainStyledAttributes.getInt(j.D1, 0);
            this.f795e = typedArrayObtainStyledAttributes.getInt(j.E1, 0);
            this.f796f = typedArrayObtainStyledAttributes.getBoolean(j.B1, true);
            this.f797g = typedArrayObtainStyledAttributes.getBoolean(j.f14110z1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            o0 o0VarU = o0.u(g.this.f786c, attributeSet, j.F1);
            this.f799i = o0VarU.n(j.I1, 0);
            this.f800j = (o0VarU.k(j.L1, this.f793c) & (-65536)) | (o0VarU.k(j.M1, this.f794d) & 65535);
            this.f801k = o0VarU.p(j.N1);
            this.f802l = o0VarU.p(j.O1);
            this.f803m = o0VarU.n(j.G1, 0);
            this.f804n = c(o0VarU.o(j.P1));
            this.f805o = o0VarU.k(j.W1, BlockstoreClient.MAX_SIZE);
            this.f806p = c(o0VarU.o(j.Q1));
            this.f807q = o0VarU.k(j.f13978a2, BlockstoreClient.MAX_SIZE);
            int i10 = j.R1;
            if (o0VarU.s(i10)) {
                this.f808r = o0VarU.a(i10, false) ? 1 : 0;
            } else {
                this.f808r = this.f795e;
            }
            this.f809s = o0VarU.a(j.J1, false);
            this.f810t = o0VarU.a(j.K1, this.f796f);
            this.f811u = o0VarU.a(j.H1, this.f797g);
            this.f812v = o0VarU.k(j.f13984b2, -1);
            this.f816z = o0VarU.o(j.S1);
            this.f813w = o0VarU.n(j.T1, 0);
            this.f814x = o0VarU.o(j.V1);
            String strO = o0VarU.o(j.U1);
            this.f815y = strO;
            if (strO != null && this.f813w == 0 && this.f814x == null) {
                this.A = (q0.b) e(strO, g.f783f, g.this.f785b);
            } else {
                this.A = null;
            }
            this.B = o0VarU.p(j.X1);
            this.C = o0VarU.p(j.f13990c2);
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
            this.f798h = false;
        }

        public void h() {
            this.f792b = 0;
            this.f793c = 0;
            this.f794d = 0;
            this.f795e = 0;
            this.f796f = true;
            this.f797g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f782e = clsArr;
        f783f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f786c = context;
        Object[] objArr = {context};
        this.f784a = objArr;
        this.f785b = objArr;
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
        if (this.f787d == null) {
            this.f787d = a(this.f786c);
        }
        return this.f787d;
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
                layout = this.f786c.getResources().getLayout(i10);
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
