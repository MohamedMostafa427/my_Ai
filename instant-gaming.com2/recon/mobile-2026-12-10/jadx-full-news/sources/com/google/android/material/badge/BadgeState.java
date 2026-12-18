package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.internal.z;
import com.google.firebase.perf.util.Constants;
import java.util.Locale;
import k5.e;
import k5.j;
import k5.k;
import k5.l;
import k5.m;
import u5.c;
import u5.d;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class BadgeState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final State f9183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final State f9184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final float f9185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f9186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final float f9187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final float f9188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final float f9189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f9190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f9191i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f9192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f9193k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f9194l;

    BadgeState(Context context, int i10, int i11, int i12, State state) {
        State state2 = new State();
        this.f9184b = state2;
        state = state == null ? new State() : state;
        if (i10 != 0) {
            state.f9195a = i10;
        }
        TypedArray typedArrayA = a(context, state.f9195a, i11, i12);
        Resources resources = context.getResources();
        this.f9185c = typedArrayA.getDimensionPixelSize(m.f14860v, -1);
        this.f9191i = context.getResources().getDimensionPixelSize(e.f14459s0);
        this.f9192j = context.getResources().getDimensionPixelSize(e.f14463u0);
        this.f9186d = typedArrayA.getDimensionPixelSize(m.F, -1);
        int i13 = m.D;
        int i14 = e.f14472z;
        this.f9187e = typedArrayA.getDimension(i13, resources.getDimension(i14));
        int i15 = m.I;
        int i16 = e.A;
        this.f9189g = typedArrayA.getDimension(i15, resources.getDimension(i16));
        this.f9188f = typedArrayA.getDimension(m.f14849u, resources.getDimension(i14));
        this.f9190h = typedArrayA.getDimension(m.E, resources.getDimension(i16));
        boolean z10 = true;
        this.f9193k = typedArrayA.getInt(m.P, 1);
        this.f9194l = typedArrayA.getInt(m.f14827s, 0);
        state2.f9203m = state.f9203m == -2 ? Constants.MAX_HOST_LENGTH : state.f9203m;
        if (state.f9205o != -2) {
            state2.f9205o = state.f9205o;
        } else {
            int i17 = m.O;
            if (typedArrayA.hasValue(i17)) {
                state2.f9205o = typedArrayA.getInt(i17, 0);
            } else {
                state2.f9205o = -1;
            }
        }
        if (state.f9204n != null) {
            state2.f9204n = state.f9204n;
        } else {
            int i18 = m.f14893y;
            if (typedArrayA.hasValue(i18)) {
                state2.f9204n = typedArrayA.getString(i18);
            }
        }
        state2.f9209s = state.f9209s;
        state2.f9210t = state.f9210t == null ? context.getString(k.f14585o) : state.f9210t;
        state2.f9211u = state.f9211u == 0 ? j.f14566a : state.f9211u;
        state2.f9212v = state.f9212v == 0 ? k.f14592v : state.f9212v;
        if (state.f9214x != null && !state.f9214x.booleanValue()) {
            z10 = false;
        }
        state2.f9214x = Boolean.valueOf(z10);
        state2.f9206p = state.f9206p == -2 ? typedArrayA.getInt(m.M, -2) : state.f9206p;
        state2.f9207q = state.f9207q == -2 ? typedArrayA.getInt(m.N, -2) : state.f9207q;
        state2.f9199i = Integer.valueOf(state.f9199i == null ? typedArrayA.getResourceId(m.f14871w, l.f14600d) : state.f9199i.intValue());
        state2.f9200j = Integer.valueOf(state.f9200j == null ? typedArrayA.getResourceId(m.f14882x, 0) : state.f9200j.intValue());
        state2.f9201k = Integer.valueOf(state.f9201k == null ? typedArrayA.getResourceId(m.G, l.f14600d) : state.f9201k.intValue());
        state2.f9202l = Integer.valueOf(state.f9202l == null ? typedArrayA.getResourceId(m.H, 0) : state.f9202l.intValue());
        state2.f9196c = Integer.valueOf(state.f9196c == null ? H(context, typedArrayA, m.f14816r) : state.f9196c.intValue());
        state2.f9198h = Integer.valueOf(state.f9198h == null ? typedArrayA.getResourceId(m.f14904z, l.f14603g) : state.f9198h.intValue());
        if (state.f9197e != null) {
            state2.f9197e = state.f9197e;
        } else {
            int i19 = m.A;
            if (typedArrayA.hasValue(i19)) {
                state2.f9197e = Integer.valueOf(H(context, typedArrayA, i19));
            } else {
                state2.f9197e = Integer.valueOf(new d(context, state2.f9198h.intValue()).j().getDefaultColor());
            }
        }
        state2.f9213w = Integer.valueOf(state.f9213w == null ? typedArrayA.getInt(m.f14838t, MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END) : state.f9213w.intValue());
        state2.f9215y = Integer.valueOf(state.f9215y == null ? typedArrayA.getDimensionPixelSize(m.C, resources.getDimensionPixelSize(e.f14461t0)) : state.f9215y.intValue());
        state2.f9216z = Integer.valueOf(state.f9216z == null ? typedArrayA.getDimensionPixelSize(m.B, resources.getDimensionPixelSize(e.B)) : state.f9216z.intValue());
        state2.A = Integer.valueOf(state.A == null ? typedArrayA.getDimensionPixelOffset(m.J, 0) : state.A.intValue());
        state2.B = Integer.valueOf(state.B == null ? typedArrayA.getDimensionPixelOffset(m.Q, 0) : state.B.intValue());
        state2.C = Integer.valueOf(state.C == null ? typedArrayA.getDimensionPixelOffset(m.K, state2.A.intValue()) : state.C.intValue());
        state2.D = Integer.valueOf(state.D == null ? typedArrayA.getDimensionPixelOffset(m.R, state2.B.intValue()) : state.D.intValue());
        state2.G = Integer.valueOf(state.G == null ? typedArrayA.getDimensionPixelOffset(m.L, 0) : state.G.intValue());
        state2.E = Integer.valueOf(state.E == null ? 0 : state.E.intValue());
        state2.F = Integer.valueOf(state.F == null ? 0 : state.F.intValue());
        state2.H = Boolean.valueOf(state.H == null ? typedArrayA.getBoolean(m.f14805q, false) : state.H.booleanValue());
        typedArrayA.recycle();
        if (state.f9208r == null) {
            state2.f9208r = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            state2.f9208r = state.f9208r;
        }
        this.f9183a = state;
    }

    private static int H(Context context, TypedArray typedArray, int i10) {
        return c.a(context, typedArray, i10).getDefaultColor();
    }

    private TypedArray a(Context context, int i10, int i11, int i12) {
        AttributeSet attributeSetK;
        int styleAttribute;
        if (i10 != 0) {
            attributeSetK = com.google.android.material.drawable.d.k(context, i10, "badge");
            styleAttribute = attributeSetK.getStyleAttribute();
        } else {
            attributeSetK = null;
            styleAttribute = 0;
        }
        return z.i(context, attributeSetK, m.f14794p, i11, styleAttribute == 0 ? i12 : styleAttribute, new int[0]);
    }

    int A() {
        return this.f9184b.f9198h.intValue();
    }

    int B() {
        return this.f9184b.D.intValue();
    }

    int C() {
        return this.f9184b.B.intValue();
    }

    boolean D() {
        return this.f9184b.f9205o != -1;
    }

    boolean E() {
        return this.f9184b.f9204n != null;
    }

    boolean F() {
        return this.f9184b.H.booleanValue();
    }

    boolean G() {
        return this.f9184b.f9214x.booleanValue();
    }

    void I(int i10) {
        this.f9183a.f9203m = i10;
        this.f9184b.f9203m = i10;
    }

    int b() {
        return this.f9184b.E.intValue();
    }

    int c() {
        return this.f9184b.F.intValue();
    }

    int d() {
        return this.f9184b.f9203m;
    }

    int e() {
        return this.f9184b.f9196c.intValue();
    }

    int f() {
        return this.f9184b.f9213w.intValue();
    }

    int g() {
        return this.f9184b.f9215y.intValue();
    }

    int h() {
        return this.f9184b.f9200j.intValue();
    }

    int i() {
        return this.f9184b.f9199i.intValue();
    }

    int j() {
        return this.f9184b.f9197e.intValue();
    }

    int k() {
        return this.f9184b.f9216z.intValue();
    }

    int l() {
        return this.f9184b.f9202l.intValue();
    }

    int m() {
        return this.f9184b.f9201k.intValue();
    }

    int n() {
        return this.f9184b.f9212v;
    }

    CharSequence o() {
        return this.f9184b.f9209s;
    }

    CharSequence p() {
        return this.f9184b.f9210t;
    }

    int q() {
        return this.f9184b.f9211u;
    }

    int r() {
        return this.f9184b.C.intValue();
    }

    int s() {
        return this.f9184b.A.intValue();
    }

    int t() {
        return this.f9184b.G.intValue();
    }

    int u() {
        return this.f9184b.f9206p;
    }

    int v() {
        return this.f9184b.f9207q;
    }

    int w() {
        return this.f9184b.f9205o;
    }

    Locale x() {
        return this.f9184b.f9208r;
    }

    State y() {
        return this.f9183a;
    }

    String z() {
        return this.f9184b.f9204n;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new a();
        private Integer A;
        private Integer B;
        private Integer C;
        private Integer D;
        private Integer E;
        private Integer F;
        private Integer G;
        private Boolean H;
        private Integer I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9195a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f9196c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f9197e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f9198h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Integer f9199i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Integer f9200j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Integer f9201k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Integer f9202l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f9203m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f9204n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f9205o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f9206p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f9207q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Locale f9208r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private CharSequence f9209s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private CharSequence f9210t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f9211u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f9212v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Integer f9213w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Boolean f9214x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private Integer f9215y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private Integer f9216z;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public State createFromParcel(Parcel parcel) {
                return new State(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public State[] newArray(int i10) {
                return new State[i10];
            }
        }

        public State() {
            this.f9203m = Constants.MAX_HOST_LENGTH;
            this.f9205o = -2;
            this.f9206p = -2;
            this.f9207q = -2;
            this.f9214x = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f9195a);
            parcel.writeSerializable(this.f9196c);
            parcel.writeSerializable(this.f9197e);
            parcel.writeSerializable(this.f9198h);
            parcel.writeSerializable(this.f9199i);
            parcel.writeSerializable(this.f9200j);
            parcel.writeSerializable(this.f9201k);
            parcel.writeSerializable(this.f9202l);
            parcel.writeInt(this.f9203m);
            parcel.writeString(this.f9204n);
            parcel.writeInt(this.f9205o);
            parcel.writeInt(this.f9206p);
            parcel.writeInt(this.f9207q);
            CharSequence charSequence = this.f9209s;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.f9210t;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.f9211u);
            parcel.writeSerializable(this.f9213w);
            parcel.writeSerializable(this.f9215y);
            parcel.writeSerializable(this.f9216z);
            parcel.writeSerializable(this.A);
            parcel.writeSerializable(this.B);
            parcel.writeSerializable(this.C);
            parcel.writeSerializable(this.D);
            parcel.writeSerializable(this.G);
            parcel.writeSerializable(this.E);
            parcel.writeSerializable(this.F);
            parcel.writeSerializable(this.f9214x);
            parcel.writeSerializable(this.f9208r);
            parcel.writeSerializable(this.H);
            parcel.writeSerializable(this.I);
        }

        State(Parcel parcel) {
            this.f9203m = Constants.MAX_HOST_LENGTH;
            this.f9205o = -2;
            this.f9206p = -2;
            this.f9207q = -2;
            this.f9214x = Boolean.TRUE;
            this.f9195a = parcel.readInt();
            this.f9196c = (Integer) parcel.readSerializable();
            this.f9197e = (Integer) parcel.readSerializable();
            this.f9198h = (Integer) parcel.readSerializable();
            this.f9199i = (Integer) parcel.readSerializable();
            this.f9200j = (Integer) parcel.readSerializable();
            this.f9201k = (Integer) parcel.readSerializable();
            this.f9202l = (Integer) parcel.readSerializable();
            this.f9203m = parcel.readInt();
            this.f9204n = parcel.readString();
            this.f9205o = parcel.readInt();
            this.f9206p = parcel.readInt();
            this.f9207q = parcel.readInt();
            this.f9209s = parcel.readString();
            this.f9210t = parcel.readString();
            this.f9211u = parcel.readInt();
            this.f9213w = (Integer) parcel.readSerializable();
            this.f9215y = (Integer) parcel.readSerializable();
            this.f9216z = (Integer) parcel.readSerializable();
            this.A = (Integer) parcel.readSerializable();
            this.B = (Integer) parcel.readSerializable();
            this.C = (Integer) parcel.readSerializable();
            this.D = (Integer) parcel.readSerializable();
            this.G = (Integer) parcel.readSerializable();
            this.E = (Integer) parcel.readSerializable();
            this.F = (Integer) parcel.readSerializable();
            this.f9214x = (Boolean) parcel.readSerializable();
            this.f9208r = (Locale) parcel.readSerializable();
            this.H = (Boolean) parcel.readSerializable();
            this.I = (Integer) parcel.readSerializable();
        }
    }
}
