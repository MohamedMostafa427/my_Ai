package z;

import androidx.constraintlayout.core.d;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static int f18727g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f18729b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f18731d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f18728a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f18730c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f18732e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18733f = -1;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference f18734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f18735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f18736c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f18737d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f18738e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f18739f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f18740g;

        a(ConstraintWidget constraintWidget, d dVar, int i10) {
            this.f18734a = new WeakReference(constraintWidget);
            this.f18735b = dVar.y(constraintWidget.Q);
            this.f18736c = dVar.y(constraintWidget.R);
            this.f18737d = dVar.y(constraintWidget.S);
            this.f18738e = dVar.y(constraintWidget.T);
            this.f18739f = dVar.y(constraintWidget.U);
            this.f18740g = i10;
        }
    }

    public b(int i10) {
        int i11 = f18727g;
        f18727g = i11 + 1;
        this.f18729b = i11;
        this.f18731d = i10;
    }

    private String e() {
        int i10 = this.f18731d;
        if (i10 == 0) {
            return "Horizontal";
        }
        if (i10 == 1) {
            return "Vertical";
        }
        return i10 == 2 ? "Both" : "Unknown";
    }

    private int j(d dVar, ArrayList arrayList, int i10) {
        int iY;
        int iY2;
        androidx.constraintlayout.core.widgets.d dVar2 = (androidx.constraintlayout.core.widgets.d) ((ConstraintWidget) arrayList.get(0)).M();
        dVar.E();
        dVar2.g(dVar, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((ConstraintWidget) arrayList.get(i11)).g(dVar, false);
        }
        if (i10 == 0 && dVar2.f1727g1 > 0) {
            androidx.constraintlayout.core.widgets.b.b(dVar2, dVar, arrayList, 0);
        }
        if (i10 == 1 && dVar2.f1728h1 > 0) {
            androidx.constraintlayout.core.widgets.b.b(dVar2, dVar, arrayList, 1);
        }
        try {
            dVar.A();
        } catch (Exception e10) {
            System.err.println(e10.toString() + "\n" + Arrays.toString(e10.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f18732e = new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f18732e.add(new a((ConstraintWidget) arrayList.get(i12), dVar, i10));
        }
        if (i10 == 0) {
            iY = dVar.y(dVar2.Q);
            iY2 = dVar.y(dVar2.S);
            dVar.E();
        } else {
            iY = dVar.y(dVar2.R);
            iY2 = dVar.y(dVar2.T);
            dVar.E();
        }
        return iY2 - iY;
    }

    public boolean a(ConstraintWidget constraintWidget) {
        if (this.f18728a.contains(constraintWidget)) {
            return false;
        }
        this.f18728a.add(constraintWidget);
        return true;
    }

    public void b(ArrayList arrayList) {
        int size = this.f18728a.size();
        if (this.f18733f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                b bVar = (b) arrayList.get(i10);
                if (this.f18733f == bVar.f18729b) {
                    g(this.f18731d, bVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f18729b;
    }

    public int d() {
        return this.f18731d;
    }

    public int f(d dVar, int i10) {
        if (this.f18728a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f18728a, i10);
    }

    public void g(int i10, b bVar) {
        ArrayList arrayList = this.f18728a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ConstraintWidget constraintWidget = (ConstraintWidget) obj;
            bVar.a(constraintWidget);
            if (i10 == 0) {
                constraintWidget.S0 = bVar.c();
            } else {
                constraintWidget.T0 = bVar.c();
            }
        }
        this.f18733f = bVar.f18729b;
    }

    public void h(boolean z10) {
        this.f18730c = z10;
    }

    public void i(int i10) {
        this.f18731d = i10;
    }

    public String toString() {
        String str = e() + " [" + this.f18729b + "] <";
        ArrayList arrayList = this.f18728a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            str = str + " " + ((ConstraintWidget) obj).v();
        }
        return str + " >";
    }
}
