package z;

import androidx.constraintlayout.core.d;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static int f18743g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f18745b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f18747d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f18744a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f18746c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f18748e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18749f = -1;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference f18750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f18751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f18752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f18753d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f18754e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f18755f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f18756g;

        a(ConstraintWidget constraintWidget, d dVar, int i10) {
            this.f18750a = new WeakReference(constraintWidget);
            this.f18751b = dVar.y(constraintWidget.Q);
            this.f18752c = dVar.y(constraintWidget.R);
            this.f18753d = dVar.y(constraintWidget.S);
            this.f18754e = dVar.y(constraintWidget.T);
            this.f18755f = dVar.y(constraintWidget.U);
            this.f18756g = i10;
        }
    }

    public b(int i10) {
        int i11 = f18743g;
        f18743g = i11 + 1;
        this.f18745b = i11;
        this.f18747d = i10;
    }

    private String e() {
        int i10 = this.f18747d;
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
        if (i10 == 0 && dVar2.f1722g1 > 0) {
            androidx.constraintlayout.core.widgets.b.b(dVar2, dVar, arrayList, 0);
        }
        if (i10 == 1 && dVar2.f1723h1 > 0) {
            androidx.constraintlayout.core.widgets.b.b(dVar2, dVar, arrayList, 1);
        }
        try {
            dVar.A();
        } catch (Exception e10) {
            System.err.println(e10.toString() + "\n" + Arrays.toString(e10.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f18748e = new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f18748e.add(new a((ConstraintWidget) arrayList.get(i12), dVar, i10));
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
        if (this.f18744a.contains(constraintWidget)) {
            return false;
        }
        this.f18744a.add(constraintWidget);
        return true;
    }

    public void b(ArrayList arrayList) {
        int size = this.f18744a.size();
        if (this.f18749f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                b bVar = (b) arrayList.get(i10);
                if (this.f18749f == bVar.f18745b) {
                    g(this.f18747d, bVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f18745b;
    }

    public int d() {
        return this.f18747d;
    }

    public int f(d dVar, int i10) {
        if (this.f18744a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f18744a, i10);
    }

    public void g(int i10, b bVar) {
        ArrayList arrayList = this.f18744a;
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
        this.f18749f = bVar.f18745b;
    }

    public void h(boolean z10) {
        this.f18746c = z10;
    }

    public void i(int i10) {
        this.f18747d = i10;
    }

    public String toString() {
        String str = e() + " [" + this.f18745b + "] <";
        ArrayList arrayList = this.f18744a;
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
