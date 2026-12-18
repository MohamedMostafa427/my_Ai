package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionLayout f2134a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashSet f2136c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f2138e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f2135b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2137d = "ViewTransitionController";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList f2139f = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements androidx.constraintlayout.widget.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f2140a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f2141c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f2142e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f2143h;

        a(s sVar, int i10, boolean z10, int i11) {
            this.f2140a = sVar;
            this.f2141c = i10;
            this.f2142e = z10;
            this.f2143h = i11;
        }
    }

    public t(MotionLayout motionLayout) {
        this.f2134a = motionLayout;
    }

    private void h(s sVar, boolean z10) {
        ConstraintLayout.getSharedValues().a(sVar.h(), new a(sVar, sVar.h(), z10, sVar.g()));
    }

    private void l(s sVar, View... viewArr) {
        int currentState = this.f2134a.getCurrentState();
        if (sVar.f2099e == 2) {
            sVar.c(this, this.f2134a, currentState, null, viewArr);
            return;
        }
        if (currentState == -1) {
            this.f2134a.toString();
            return;
        }
        androidx.constraintlayout.widget.b constraintSet = this.f2134a.getConstraintSet(currentState);
        if (constraintSet == null) {
            return;
        }
        sVar.c(this, this.f2134a, currentState, constraintSet, viewArr);
    }

    public void a(s sVar) {
        this.f2135b.add(sVar);
        this.f2136c = null;
        if (sVar.i() == 4) {
            h(sVar, true);
        } else if (sVar.i() == 5) {
            h(sVar, false);
        }
    }

    void b(s.b bVar) {
        if (this.f2138e == null) {
            this.f2138e = new ArrayList();
        }
        this.f2138e.add(bVar);
    }

    void c() {
        ArrayList arrayList = this.f2138e;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((s.b) obj).a();
        }
        this.f2138e.removeAll(this.f2139f);
        this.f2139f.clear();
        if (this.f2138e.isEmpty()) {
            this.f2138e = null;
        }
    }

    boolean d(int i10, m mVar) {
        ArrayList arrayList = this.f2135b;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            s sVar = (s) obj;
            if (sVar.e() == i10) {
                sVar.f2100f.a(mVar);
                return true;
            }
        }
        return false;
    }

    void e(int i10, boolean z10) {
        ArrayList arrayList = this.f2135b;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            s sVar = (s) obj;
            if (sVar.e() == i10) {
                sVar.m(z10);
                return;
            }
        }
    }

    void f() {
        this.f2134a.invalidate();
    }

    boolean g(int i10) {
        ArrayList arrayList = this.f2135b;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            s sVar = (s) obj;
            if (sVar.e() == i10) {
                return sVar.j();
            }
        }
        return false;
    }

    void i(s.b bVar) {
        this.f2139f.add(bVar);
    }

    void j(MotionEvent motionEvent) {
        int currentState = this.f2134a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        int i10 = 0;
        if (this.f2136c == null) {
            this.f2136c = new HashSet();
            ArrayList arrayList = this.f2135b;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                s sVar = (s) obj;
                int childCount = this.f2134a.getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = this.f2134a.getChildAt(i12);
                    if (sVar.k(childAt)) {
                        childAt.getId();
                        this.f2136c.add(childAt);
                    }
                }
            }
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList arrayList2 = this.f2138e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            ArrayList arrayList3 = this.f2138e;
            int size2 = arrayList3.size();
            int i13 = 0;
            while (i13 < size2) {
                Object obj2 = arrayList3.get(i13);
                i13++;
                ((s.b) obj2).d(action, x10, y10);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.b constraintSet = this.f2134a.getConstraintSet(currentState);
            ArrayList arrayList4 = this.f2135b;
            int size3 = arrayList4.size();
            while (i10 < size3) {
                int i14 = i10 + 1;
                s sVar2 = (s) arrayList4.get(i10);
                if (sVar2.n(action)) {
                    for (View view : this.f2136c) {
                        if (sVar2.k(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x10, (int) y10)) {
                                sVar2.c(this, this.f2134a, currentState, constraintSet, view);
                            }
                        }
                    }
                }
                i10 = i14;
            }
        }
    }

    void k(int i10, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f2135b;
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            s sVar = (s) obj;
            if (sVar.e() == i10) {
                for (View view : viewArr) {
                    if (sVar.d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    l(sVar, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
            }
        }
    }
}
