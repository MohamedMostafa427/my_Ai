package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.common.api.Api;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.o implements RecyclerView.y.b {
    int A;
    int B;
    private boolean C;
    SavedState D;
    final a E;
    private final b F;
    private int G;
    private int[] H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f4106s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f4107t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    i f4108u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f4109v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f4110w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f4111x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f4112y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f4113z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4114a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f4115c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f4116e;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState() {
        }

        boolean a() {
            return this.f4114a >= 0;
        }

        void b() {
            this.f4114a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f4114a);
            parcel.writeInt(this.f4115c);
            parcel.writeInt(this.f4116e ? 1 : 0);
        }

        SavedState(Parcel parcel) {
            this.f4114a = parcel.readInt();
            this.f4115c = parcel.readInt();
            this.f4116e = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.f4114a = savedState.f4114a;
            this.f4115c = savedState.f4115c;
            this.f4116e = savedState.f4116e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f4117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f4119c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f4120d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f4121e;

        a() {
            e();
        }

        void a() {
            this.f4119c = this.f4120d ? this.f4117a.i() : this.f4117a.m();
        }

        public void b(View view, int i10) {
            if (this.f4120d) {
                this.f4119c = this.f4117a.d(view) + this.f4117a.o();
            } else {
                this.f4119c = this.f4117a.g(view);
            }
            this.f4118b = i10;
        }

        public void c(View view, int i10) {
            int iO = this.f4117a.o();
            if (iO >= 0) {
                b(view, i10);
                return;
            }
            this.f4118b = i10;
            if (this.f4120d) {
                int i11 = (this.f4117a.i() - iO) - this.f4117a.d(view);
                this.f4119c = this.f4117a.i() - i11;
                if (i11 > 0) {
                    int iE = this.f4119c - this.f4117a.e(view);
                    int iM = this.f4117a.m();
                    int iMin = iE - (iM + Math.min(this.f4117a.g(view) - iM, 0));
                    if (iMin < 0) {
                        this.f4119c += Math.min(i11, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG = this.f4117a.g(view);
            int iM2 = iG - this.f4117a.m();
            this.f4119c = iG;
            if (iM2 > 0) {
                int i12 = (this.f4117a.i() - Math.min(0, (this.f4117a.i() - iO) - this.f4117a.d(view))) - (iG + this.f4117a.e(view));
                if (i12 < 0) {
                    this.f4119c -= Math.min(iM2, -i12);
                }
            }
        }

        boolean d(View view, RecyclerView.z zVar) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return !pVar.c() && pVar.a() >= 0 && pVar.a() < zVar.b();
        }

        void e() {
            this.f4118b = -1;
            this.f4119c = RecyclerView.UNDEFINED_DURATION;
            this.f4120d = false;
            this.f4121e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f4118b + ", mCoordinate=" + this.f4119c + ", mLayoutFromEnd=" + this.f4120d + ", mValid=" + this.f4121e + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f4123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4124c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4125d;

        protected b() {
        }

        void a() {
            this.f4122a = 0;
            this.f4123b = false;
            this.f4124c = false;
            this.f4125d = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f4128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f4129d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f4130e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f4131f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f4132g;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f4136k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f4138m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f4126a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f4133h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f4134i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f4135j = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List f4137l = null;

        c() {
        }

        private View e() {
            int size = this.f4137l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = ((RecyclerView.c0) this.f4137l.get(i10)).f4157a;
                RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
                if (!pVar.c() && this.f4129d == pVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View viewF = f(view);
            if (viewF == null) {
                this.f4129d = -1;
            } else {
                this.f4129d = ((RecyclerView.p) viewF.getLayoutParams()).a();
            }
        }

        boolean c(RecyclerView.z zVar) {
            int i10 = this.f4129d;
            return i10 >= 0 && i10 < zVar.b();
        }

        View d(RecyclerView.v vVar) {
            if (this.f4137l != null) {
                return e();
            }
            View viewO = vVar.o(this.f4129d);
            this.f4129d += this.f4130e;
            return viewO;
        }

        public View f(View view) {
            int iA;
            int size = this.f4137l.size();
            View view2 = null;
            int i10 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = ((RecyclerView.c0) this.f4137l.get(i11)).f4157a;
                RecyclerView.p pVar = (RecyclerView.p) view3.getLayoutParams();
                if (view3 != view && !pVar.c() && (iA = (pVar.a() - this.f4129d) * this.f4130e) >= 0 && iA < i10) {
                    if (iA == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i10 = iA;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    private void A2() {
        if (this.f4106s == 1 || !q2()) {
            this.f4111x = this.f4110w;
        } else {
            this.f4111x = !this.f4110w;
        }
    }

    private boolean F2(RecyclerView.v vVar, RecyclerView.z zVar, a aVar) {
        View viewJ2;
        boolean z10 = false;
        if (O() == 0) {
            return false;
        }
        View viewA0 = a0();
        if (viewA0 != null && aVar.d(viewA0, zVar)) {
            aVar.c(viewA0, l0(viewA0));
            return true;
        }
        boolean z11 = this.f4109v;
        boolean z12 = this.f4112y;
        if (z11 != z12 || (viewJ2 = j2(vVar, zVar, aVar.f4120d, z12)) == null) {
            return false;
        }
        aVar.b(viewJ2, l0(viewJ2));
        if (!zVar.e() && P1()) {
            int iG = this.f4108u.g(viewJ2);
            int iD = this.f4108u.d(viewJ2);
            int iM = this.f4108u.m();
            int i10 = this.f4108u.i();
            boolean z13 = iD <= iM && iG < iM;
            if (iG >= i10 && iD > i10) {
                z10 = true;
            }
            if (z13 || z10) {
                if (aVar.f4120d) {
                    iM = i10;
                }
                aVar.f4119c = iM;
            }
        }
        return true;
    }

    private boolean G2(RecyclerView.z zVar, a aVar) {
        int i10;
        if (!zVar.e() && (i10 = this.A) != -1) {
            if (i10 >= 0 && i10 < zVar.b()) {
                aVar.f4118b = this.A;
                SavedState savedState = this.D;
                if (savedState != null && savedState.a()) {
                    boolean z10 = this.D.f4116e;
                    aVar.f4120d = z10;
                    if (z10) {
                        aVar.f4119c = this.f4108u.i() - this.D.f4115c;
                    } else {
                        aVar.f4119c = this.f4108u.m() + this.D.f4115c;
                    }
                    return true;
                }
                if (this.B != Integer.MIN_VALUE) {
                    boolean z11 = this.f4111x;
                    aVar.f4120d = z11;
                    if (z11) {
                        aVar.f4119c = this.f4108u.i() - this.B;
                    } else {
                        aVar.f4119c = this.f4108u.m() + this.B;
                    }
                    return true;
                }
                View viewH = H(this.A);
                if (viewH == null) {
                    if (O() > 0) {
                        aVar.f4120d = (this.A < l0(N(0))) == this.f4111x;
                    }
                    aVar.a();
                } else {
                    if (this.f4108u.e(viewH) > this.f4108u.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.f4108u.g(viewH) - this.f4108u.m() < 0) {
                        aVar.f4119c = this.f4108u.m();
                        aVar.f4120d = false;
                        return true;
                    }
                    if (this.f4108u.i() - this.f4108u.d(viewH) < 0) {
                        aVar.f4119c = this.f4108u.i();
                        aVar.f4120d = true;
                        return true;
                    }
                    aVar.f4119c = aVar.f4120d ? this.f4108u.d(viewH) + this.f4108u.o() : this.f4108u.g(viewH);
                }
                return true;
            }
            this.A = -1;
            this.B = RecyclerView.UNDEFINED_DURATION;
        }
        return false;
    }

    private void H2(RecyclerView.v vVar, RecyclerView.z zVar, a aVar) {
        if (G2(zVar, aVar) || F2(vVar, zVar, aVar)) {
            return;
        }
        aVar.a();
        aVar.f4118b = this.f4112y ? zVar.b() - 1 : 0;
    }

    private void I2(int i10, int i11, boolean z10, RecyclerView.z zVar) {
        int iM;
        this.f4107t.f4138m = z2();
        this.f4107t.f4131f = i10;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(zVar, iArr);
        int iMax = Math.max(0, this.H[0]);
        int iMax2 = Math.max(0, this.H[1]);
        boolean z11 = i10 == 1;
        c cVar = this.f4107t;
        int i12 = z11 ? iMax2 : iMax;
        cVar.f4133h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        cVar.f4134i = iMax;
        if (z11) {
            cVar.f4133h = i12 + this.f4108u.j();
            View viewM2 = m2();
            c cVar2 = this.f4107t;
            cVar2.f4130e = this.f4111x ? -1 : 1;
            int iL0 = l0(viewM2);
            c cVar3 = this.f4107t;
            cVar2.f4129d = iL0 + cVar3.f4130e;
            cVar3.f4127b = this.f4108u.d(viewM2);
            iM = this.f4108u.d(viewM2) - this.f4108u.i();
        } else {
            View viewN2 = n2();
            this.f4107t.f4133h += this.f4108u.m();
            c cVar4 = this.f4107t;
            cVar4.f4130e = this.f4111x ? 1 : -1;
            int iL1 = l0(viewN2);
            c cVar5 = this.f4107t;
            cVar4.f4129d = iL1 + cVar5.f4130e;
            cVar5.f4127b = this.f4108u.g(viewN2);
            iM = (-this.f4108u.g(viewN2)) + this.f4108u.m();
        }
        c cVar6 = this.f4107t;
        cVar6.f4128c = i11;
        if (z10) {
            cVar6.f4128c = i11 - iM;
        }
        cVar6.f4132g = iM;
    }

    private void J2(int i10, int i11) {
        this.f4107t.f4128c = this.f4108u.i() - i11;
        c cVar = this.f4107t;
        cVar.f4130e = this.f4111x ? -1 : 1;
        cVar.f4129d = i10;
        cVar.f4131f = 1;
        cVar.f4127b = i11;
        cVar.f4132g = RecyclerView.UNDEFINED_DURATION;
    }

    private void K2(a aVar) {
        J2(aVar.f4118b, aVar.f4119c);
    }

    private void L2(int i10, int i11) {
        this.f4107t.f4128c = i11 - this.f4108u.m();
        c cVar = this.f4107t;
        cVar.f4129d = i10;
        cVar.f4130e = this.f4111x ? 1 : -1;
        cVar.f4131f = -1;
        cVar.f4127b = i11;
        cVar.f4132g = RecyclerView.UNDEFINED_DURATION;
    }

    private void M2(a aVar) {
        L2(aVar.f4118b, aVar.f4119c);
    }

    private int S1(RecyclerView.z zVar) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.a(zVar, this.f4108u, b2(!this.f4113z, true), a2(!this.f4113z, true), this, this.f4113z);
    }

    private int T1(RecyclerView.z zVar) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.b(zVar, this.f4108u, b2(!this.f4113z, true), a2(!this.f4113z, true), this, this.f4113z, this.f4111x);
    }

    private int U1(RecyclerView.z zVar) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.c(zVar, this.f4108u, b2(!this.f4113z, true), a2(!this.f4113z, true), this, this.f4113z);
    }

    private View Z1() {
        return f2(0, O());
    }

    private View d2() {
        return f2(O() - 1, -1);
    }

    private View h2() {
        return this.f4111x ? Z1() : d2();
    }

    private View i2() {
        return this.f4111x ? d2() : Z1();
    }

    private int k2(int i10, RecyclerView.v vVar, RecyclerView.z zVar, boolean z10) {
        int i11;
        int i12 = this.f4108u.i() - i10;
        if (i12 <= 0) {
            return 0;
        }
        int i13 = -B2(-i12, vVar, zVar);
        int i14 = i10 + i13;
        if (!z10 || (i11 = this.f4108u.i() - i14) <= 0) {
            return i13;
        }
        this.f4108u.r(i11);
        return i11 + i13;
    }

    private int l2(int i10, RecyclerView.v vVar, RecyclerView.z zVar, boolean z10) {
        int iM;
        int iM2 = i10 - this.f4108u.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i11 = -B2(iM2, vVar, zVar);
        int i12 = i10 + i11;
        if (!z10 || (iM = i12 - this.f4108u.m()) <= 0) {
            return i11;
        }
        this.f4108u.r(-iM);
        return i11 - iM;
    }

    private View m2() {
        return N(this.f4111x ? 0 : O() - 1);
    }

    private View n2() {
        return N(this.f4111x ? O() - 1 : 0);
    }

    private void t2(RecyclerView.v vVar, RecyclerView.z zVar, int i10, int i11) {
        if (!zVar.g() || O() == 0 || zVar.e() || !P1()) {
            return;
        }
        List listK = vVar.k();
        int size = listK.size();
        int iL0 = l0(N(0));
        int iE = 0;
        int iE2 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.c0 c0Var = (RecyclerView.c0) listK.get(i12);
            if (!c0Var.v()) {
                if ((c0Var.m() < iL0) != this.f4111x) {
                    iE += this.f4108u.e(c0Var.f4157a);
                } else {
                    iE2 += this.f4108u.e(c0Var.f4157a);
                }
            }
        }
        this.f4107t.f4137l = listK;
        if (iE > 0) {
            L2(l0(n2()), i10);
            c cVar = this.f4107t;
            cVar.f4133h = iE;
            cVar.f4128c = 0;
            cVar.a();
            Y1(vVar, this.f4107t, zVar, false);
        }
        if (iE2 > 0) {
            J2(l0(m2()), i11);
            c cVar2 = this.f4107t;
            cVar2.f4133h = iE2;
            cVar2.f4128c = 0;
            cVar2.a();
            Y1(vVar, this.f4107t, zVar, false);
        }
        this.f4107t.f4137l = null;
    }

    private void v2(RecyclerView.v vVar, c cVar) {
        if (!cVar.f4126a || cVar.f4138m) {
            return;
        }
        int i10 = cVar.f4132g;
        int i11 = cVar.f4134i;
        if (cVar.f4131f == -1) {
            x2(vVar, i10, i11);
        } else {
            y2(vVar, i10, i11);
        }
    }

    private void w2(RecyclerView.v vVar, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                r1(i10, vVar);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                r1(i12, vVar);
            }
        }
    }

    private void x2(RecyclerView.v vVar, int i10, int i11) {
        int iO = O();
        if (i10 < 0) {
            return;
        }
        int iH = (this.f4108u.h() - i10) + i11;
        if (this.f4111x) {
            for (int i12 = 0; i12 < iO; i12++) {
                View viewN = N(i12);
                if (this.f4108u.g(viewN) < iH || this.f4108u.q(viewN) < iH) {
                    w2(vVar, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = iO - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View viewN2 = N(i14);
            if (this.f4108u.g(viewN2) < iH || this.f4108u.q(viewN2) < iH) {
                w2(vVar, i13, i14);
                return;
            }
        }
    }

    private void y2(RecyclerView.v vVar, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int iO = O();
        if (!this.f4111x) {
            for (int i13 = 0; i13 < iO; i13++) {
                View viewN = N(i13);
                if (this.f4108u.d(viewN) > i12 || this.f4108u.p(viewN) > i12) {
                    w2(vVar, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iO - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewN2 = N(i15);
            if (this.f4108u.d(viewN2) > i12 || this.f4108u.p(viewN2) > i12) {
                w2(vVar, i14, i15);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A(RecyclerView.z zVar) {
        return U1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A1(int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        if (this.f4106s == 1) {
            return 0;
        }
        return B2(i10, vVar, zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void B1(int i10) {
        this.A = i10;
        this.B = RecyclerView.UNDEFINED_DURATION;
        SavedState savedState = this.D;
        if (savedState != null) {
            savedState.b();
        }
        x1();
    }

    int B2(int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        if (O() == 0 || i10 == 0) {
            return 0;
        }
        X1();
        this.f4107t.f4126a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int iAbs = Math.abs(i10);
        I2(i11, iAbs, true, zVar);
        c cVar = this.f4107t;
        int iY1 = cVar.f4132g + Y1(vVar, cVar, zVar, false);
        if (iY1 < 0) {
            return 0;
        }
        if (iAbs > iY1) {
            i10 = i11 * iY1;
        }
        this.f4108u.r(-i10);
        this.f4107t.f4136k = i10;
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int C1(int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        if (this.f4106s == 0) {
            return 0;
        }
        return B2(i10, vVar, zVar);
    }

    public void C2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        l(null);
        if (i10 != this.f4106s || this.f4108u == null) {
            i iVarB = i.b(this, i10);
            this.f4108u = iVarB;
            this.E.f4117a = iVarB;
            this.f4106s = i10;
            x1();
        }
    }

    public void D2(boolean z10) {
        l(null);
        if (z10 == this.f4110w) {
            return;
        }
        this.f4110w = z10;
        x1();
    }

    public void E2(boolean z10) {
        l(null);
        if (this.f4112y == z10) {
            return;
        }
        this.f4112y = z10;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View H(int i10) {
        int iO = O();
        if (iO == 0) {
            return null;
        }
        int iL0 = i10 - l0(N(0));
        if (iL0 >= 0 && iL0 < iO) {
            View viewN = N(iL0);
            if (l0(viewN) == i10) {
                return viewN;
            }
        }
        return super.H(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p I() {
        return new RecyclerView.p(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    boolean K1() {
        return (c0() == 1073741824 || t0() == 1073741824 || !u0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.M0(recyclerView, vVar);
        if (this.C) {
            o1(vVar);
            vVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M1(RecyclerView recyclerView, RecyclerView.z zVar, int i10) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i10);
        N1(gVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View N0(View view, int i10, RecyclerView.v vVar, RecyclerView.z zVar) {
        int iV1;
        A2();
        if (O() == 0 || (iV1 = V1(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        X1();
        I2(iV1, (int) (this.f4108u.n() * 0.33333334f), false, zVar);
        c cVar = this.f4107t;
        cVar.f4132g = RecyclerView.UNDEFINED_DURATION;
        cVar.f4126a = false;
        Y1(vVar, cVar, zVar, true);
        View viewI2 = iV1 == -1 ? i2() : h2();
        View viewN2 = iV1 == -1 ? n2() : m2();
        if (!viewN2.hasFocusable()) {
            return viewI2;
        }
        if (viewI2 == null) {
            return null;
        }
        return viewN2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            accessibilityEvent.setFromIndex(c2());
            accessibilityEvent.setToIndex(e2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean P1() {
        return this.D == null && this.f4109v == this.f4112y;
    }

    protected void Q1(RecyclerView.z zVar, int[] iArr) {
        int i10;
        int iO2 = o2(zVar);
        if (this.f4107t.f4131f == -1) {
            i10 = 0;
        } else {
            i10 = iO2;
            iO2 = 0;
        }
        iArr[0] = iO2;
        iArr[1] = i10;
    }

    void R1(RecyclerView.z zVar, c cVar, RecyclerView.o.c cVar2) {
        int i10 = cVar.f4129d;
        if (i10 < 0 || i10 >= zVar.b()) {
            return;
        }
        cVar2.a(i10, Math.max(0, cVar.f4132g));
    }

    int V1(int i10) {
        if (i10 == 1) {
            return (this.f4106s != 1 && q2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f4106s != 1 && q2()) ? -1 : 1;
        }
        if (i10 == 17) {
            if (this.f4106s == 0) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i10 == 33) {
            if (this.f4106s == 1) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i10 == 66) {
            if (this.f4106s == 0) {
                return 1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i10 == 130 && this.f4106s == 1) {
            return 1;
        }
        return RecyclerView.UNDEFINED_DURATION;
    }

    c W1() {
        return new c();
    }

    void X1() {
        if (this.f4107t == null) {
            this.f4107t = W1();
        }
    }

    int Y1(RecyclerView.v vVar, c cVar, RecyclerView.z zVar, boolean z10) {
        int i10 = cVar.f4128c;
        int i11 = cVar.f4132g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                cVar.f4132g = i11 + i10;
            }
            v2(vVar, cVar);
        }
        int i12 = cVar.f4128c + cVar.f4133h;
        b bVar = this.F;
        while (true) {
            if ((!cVar.f4138m && i12 <= 0) || !cVar.c(zVar)) {
                break;
            }
            bVar.a();
            s2(vVar, zVar, cVar, bVar);
            if (!bVar.f4123b) {
                cVar.f4127b += bVar.f4122a * cVar.f4131f;
                if (!bVar.f4124c || cVar.f4137l != null || !zVar.e()) {
                    int i13 = cVar.f4128c;
                    int i14 = bVar.f4122a;
                    cVar.f4128c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = cVar.f4132g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + bVar.f4122a;
                    cVar.f4132g = i16;
                    int i17 = cVar.f4128c;
                    if (i17 < 0) {
                        cVar.f4132g = i16 + i17;
                    }
                    v2(vVar, cVar);
                }
                if (z10 && bVar.f4125d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - cVar.f4128c;
    }

    View a2(boolean z10, boolean z11) {
        return this.f4111x ? g2(0, O(), z10, z11) : g2(O() - 1, -1, z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView.v vVar, RecyclerView.z zVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iK2;
        int i14;
        View viewH;
        int iG;
        int i15;
        int i16 = -1;
        if (!(this.D == null && this.A == -1) && zVar.b() == 0) {
            o1(vVar);
            return;
        }
        SavedState savedState = this.D;
        if (savedState != null && savedState.a()) {
            this.A = this.D.f4114a;
        }
        X1();
        this.f4107t.f4126a = false;
        A2();
        View viewA0 = a0();
        a aVar = this.E;
        if (!aVar.f4121e || this.A != -1 || this.D != null) {
            aVar.e();
            a aVar2 = this.E;
            aVar2.f4120d = this.f4111x ^ this.f4112y;
            H2(vVar, zVar, aVar2);
            this.E.f4121e = true;
        } else if (viewA0 != null && (this.f4108u.g(viewA0) >= this.f4108u.i() || this.f4108u.d(viewA0) <= this.f4108u.m())) {
            this.E.c(viewA0, l0(viewA0));
        }
        c cVar = this.f4107t;
        cVar.f4131f = cVar.f4136k >= 0 ? 1 : -1;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(zVar, iArr);
        int iMax = Math.max(0, this.H[0]) + this.f4108u.m();
        int iMax2 = Math.max(0, this.H[1]) + this.f4108u.j();
        if (zVar.e() && (i14 = this.A) != -1 && this.B != Integer.MIN_VALUE && (viewH = H(i14)) != null) {
            if (this.f4111x) {
                i15 = this.f4108u.i() - this.f4108u.d(viewH);
                iG = this.B;
            } else {
                iG = this.f4108u.g(viewH) - this.f4108u.m();
                i15 = this.B;
            }
            int i17 = i15 - iG;
            if (i17 > 0) {
                iMax += i17;
            } else {
                iMax2 -= i17;
            }
        }
        a aVar3 = this.E;
        if (!aVar3.f4120d ? !this.f4111x : this.f4111x) {
            i16 = 1;
        }
        u2(vVar, zVar, aVar3, i16);
        B(vVar);
        this.f4107t.f4138m = z2();
        this.f4107t.f4135j = zVar.e();
        this.f4107t.f4134i = 0;
        a aVar4 = this.E;
        if (aVar4.f4120d) {
            M2(aVar4);
            c cVar2 = this.f4107t;
            cVar2.f4133h = iMax;
            Y1(vVar, cVar2, zVar, false);
            c cVar3 = this.f4107t;
            i11 = cVar3.f4127b;
            int i18 = cVar3.f4129d;
            int i19 = cVar3.f4128c;
            if (i19 > 0) {
                iMax2 += i19;
            }
            K2(this.E);
            c cVar4 = this.f4107t;
            cVar4.f4133h = iMax2;
            cVar4.f4129d += cVar4.f4130e;
            Y1(vVar, cVar4, zVar, false);
            c cVar5 = this.f4107t;
            i10 = cVar5.f4127b;
            int i20 = cVar5.f4128c;
            if (i20 > 0) {
                L2(i18, i11);
                c cVar6 = this.f4107t;
                cVar6.f4133h = i20;
                Y1(vVar, cVar6, zVar, false);
                i11 = this.f4107t.f4127b;
            }
        } else {
            K2(aVar4);
            c cVar7 = this.f4107t;
            cVar7.f4133h = iMax2;
            Y1(vVar, cVar7, zVar, false);
            c cVar8 = this.f4107t;
            i10 = cVar8.f4127b;
            int i21 = cVar8.f4129d;
            int i22 = cVar8.f4128c;
            if (i22 > 0) {
                iMax += i22;
            }
            M2(this.E);
            c cVar9 = this.f4107t;
            cVar9.f4133h = iMax;
            cVar9.f4129d += cVar9.f4130e;
            Y1(vVar, cVar9, zVar, false);
            c cVar10 = this.f4107t;
            i11 = cVar10.f4127b;
            int i23 = cVar10.f4128c;
            if (i23 > 0) {
                J2(i21, i10);
                c cVar11 = this.f4107t;
                cVar11.f4133h = i23;
                Y1(vVar, cVar11, zVar, false);
                i10 = this.f4107t.f4127b;
            }
        }
        if (O() > 0) {
            if (this.f4111x ^ this.f4112y) {
                int iK3 = k2(i10, vVar, zVar, true);
                i12 = i11 + iK3;
                i13 = i10 + iK3;
                iK2 = l2(i12, vVar, zVar, false);
            } else {
                int iL2 = l2(i11, vVar, zVar, true);
                i12 = i11 + iL2;
                i13 = i10 + iL2;
                iK2 = k2(i13, vVar, zVar, false);
            }
            i11 = i12 + iK2;
            i10 = i13 + iK2;
        }
        t2(vVar, zVar, i11, i10);
        if (zVar.e()) {
            this.E.e();
        } else {
            this.f4108u.s();
        }
        this.f4109v = this.f4112y;
    }

    View b2(boolean z10, boolean z11) {
        return this.f4111x ? g2(O() - 1, -1, z10, z11) : g2(0, O(), z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y.b
    public PointF c(int i10) {
        if (O() == 0) {
            return null;
        }
        int i11 = (i10 < l0(N(0))) != this.f4111x ? -1 : 1;
        return this.f4106s == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(RecyclerView.z zVar) {
        super.c1(zVar);
        this.D = null;
        this.A = -1;
        this.B = RecyclerView.UNDEFINED_DURATION;
        this.E.e();
    }

    public int c2() {
        View viewG2 = g2(0, O(), false, true);
        if (viewG2 == null) {
            return -1;
        }
        return l0(viewG2);
    }

    public int e2() {
        View viewG2 = g2(O() - 1, -1, false, true);
        if (viewG2 == null) {
            return -1;
        }
        return l0(viewG2);
    }

    View f2(int i10, int i11) {
        int i12;
        int i13;
        X1();
        if (i11 <= i10 && i11 >= i10) {
            return N(i10);
        }
        if (this.f4108u.g(N(i10)) < this.f4108u.m()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f4106s == 0 ? this.f4195e.a(i10, i11, i12, i13) : this.f4196f.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.D = savedState;
            if (this.A != -1) {
                savedState.b();
            }
            x1();
        }
    }

    View g2(int i10, int i11, boolean z10, boolean z11) {
        X1();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.f4106s == 0 ? this.f4195e.a(i10, i11, i12, i13) : this.f4196f.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable h1() {
        if (this.D != null) {
            return new SavedState(this.D);
        }
        SavedState savedState = new SavedState();
        if (O() <= 0) {
            savedState.b();
            return savedState;
        }
        X1();
        boolean z10 = this.f4109v ^ this.f4111x;
        savedState.f4116e = z10;
        if (z10) {
            View viewM2 = m2();
            savedState.f4115c = this.f4108u.i() - this.f4108u.d(viewM2);
            savedState.f4114a = l0(viewM2);
            return savedState;
        }
        View viewN2 = n2();
        savedState.f4114a = l0(viewN2);
        savedState.f4115c = this.f4108u.g(viewN2) - this.f4108u.m();
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    View j2(RecyclerView.v vVar, RecyclerView.z zVar, boolean z10, boolean z11) {
        int i10;
        int iO;
        int i11;
        X1();
        int iO2 = O();
        if (z11) {
            iO = O() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iO2;
            iO = 0;
            i11 = 1;
        }
        int iB = zVar.b();
        int iM = this.f4108u.m();
        int i12 = this.f4108u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iO != i10) {
            View viewN = N(iO);
            int iL0 = l0(viewN);
            int iG = this.f4108u.g(viewN);
            int iD = this.f4108u.d(viewN);
            if (iL0 >= 0 && iL0 < iB) {
                if (!((RecyclerView.p) viewN.getLayoutParams()).c()) {
                    boolean z12 = iD <= iM && iG < iM;
                    boolean z13 = iG >= i12 && iD > i12;
                    if (!z12 && !z13) {
                        return viewN;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewN;
                        } else if (view == null) {
                            view = viewN;
                        }
                    } else if (z12) {
                        view2 = viewN;
                    } else if (view == null) {
                        view = viewN;
                    }
                } else if (view3 == null) {
                    view3 = viewN;
                }
            }
            iO += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void l(String str) {
        if (this.D == null) {
            super.l(str);
        }
    }

    protected int o2(RecyclerView.z zVar) {
        if (zVar.d()) {
            return this.f4108u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean p() {
        return this.f4106s == 0;
    }

    public int p2() {
        return this.f4106s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean q() {
        return this.f4106s == 1;
    }

    protected boolean q2() {
        return d0() == 1;
    }

    public boolean r2() {
        return this.f4113z;
    }

    void s2(RecyclerView.v vVar, RecyclerView.z zVar, c cVar, b bVar) {
        int iF;
        int i10;
        int i11;
        int i12;
        int iI0;
        int iF2;
        int i13;
        int i14;
        View viewD = cVar.d(vVar);
        if (viewD == null) {
            bVar.f4123b = true;
            return;
        }
        RecyclerView.p pVar = (RecyclerView.p) viewD.getLayoutParams();
        if (cVar.f4137l == null) {
            if (this.f4111x == (cVar.f4131f == -1)) {
                i(viewD);
            } else {
                j(viewD, 0);
            }
        } else {
            if (this.f4111x == (cVar.f4131f == -1)) {
                g(viewD);
            } else {
                h(viewD, 0);
            }
        }
        E0(viewD, 0, 0);
        bVar.f4122a = this.f4108u.e(viewD);
        if (this.f4106s == 1) {
            if (q2()) {
                iF2 = s0() - j0();
                iI0 = iF2 - this.f4108u.f(viewD);
            } else {
                iI0 = i0();
                iF2 = this.f4108u.f(viewD) + iI0;
            }
            if (cVar.f4131f == -1) {
                i14 = cVar.f4127b;
                i13 = i14 - bVar.f4122a;
            } else {
                i13 = cVar.f4127b;
                i14 = bVar.f4122a + i13;
            }
            int i15 = iI0;
            i12 = i13;
            i11 = i15;
            iF = i14;
            i10 = iF2;
        } else {
            int iK0 = k0();
            iF = this.f4108u.f(viewD) + iK0;
            if (cVar.f4131f == -1) {
                int i16 = cVar.f4127b;
                i11 = i16 - bVar.f4122a;
                i10 = i16;
            } else {
                int i17 = cVar.f4127b;
                i10 = bVar.f4122a + i17;
                i11 = i17;
            }
            i12 = iK0;
        }
        D0(viewD, i11, i12, i10, iF);
        if (pVar.c() || pVar.b()) {
            bVar.f4124c = true;
        }
        bVar.f4125d = viewD.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void t(int i10, int i11, RecyclerView.z zVar, RecyclerView.o.c cVar) {
        if (this.f4106s != 0) {
            i10 = i11;
        }
        if (O() == 0 || i10 == 0) {
            return;
        }
        X1();
        I2(i10 > 0 ? 1 : -1, Math.abs(i10), true, zVar);
        R1(zVar, this.f4107t, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void u(int i10, RecyclerView.o.c cVar) {
        boolean z10;
        int i11;
        SavedState savedState = this.D;
        if (savedState == null || !savedState.a()) {
            A2();
            z10 = this.f4111x;
            i11 = this.A;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.D;
            z10 = savedState2.f4116e;
            i11 = savedState2.f4114a;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.G && i11 >= 0 && i11 < i10; i13++) {
            cVar.a(i11, 0);
            i11 += i12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.z zVar) {
        return S1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.z zVar) {
        return T1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean w0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int x(RecyclerView.z zVar) {
        return U1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int y(RecyclerView.z zVar) {
        return S1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z(RecyclerView.z zVar) {
        return T1(zVar);
    }

    boolean z2() {
        return this.f4108u.k() == 0 && this.f4108u.h() == 0;
    }

    public LinearLayoutManager(Context context, int i10, boolean z10) {
        this.f4106s = 1;
        this.f4110w = false;
        this.f4111x = false;
        this.f4112y = false;
        this.f4113z = true;
        this.A = -1;
        this.B = RecyclerView.UNDEFINED_DURATION;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        C2(i10);
        D2(z10);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f4106s = 1;
        this.f4110w = false;
        this.f4111x = false;
        this.f4112y = false;
        this.f4113z = true;
        this.A = -1;
        this.B = RecyclerView.UNDEFINED_DURATION;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        RecyclerView.o.d dVarM0 = RecyclerView.o.m0(context, attributeSet, i10, i11);
        C2(dVarM0.f4211a);
        D2(dVarM0.f4213c);
        E2(dVarM0.f4214d);
    }

    void u2(RecyclerView.v vVar, RecyclerView.z zVar, a aVar, int i10) {
    }
}
