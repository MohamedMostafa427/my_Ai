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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class BadgeState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final State f9197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final State f9198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final float f9199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f9200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final float f9201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final float f9202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final float f9203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f9204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f9205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f9206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f9207k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f9208l;

    BadgeState(Context context, int i10, int i11, int i12, State state) {
        State state2 = new State();
        this.f9198b = state2;
        state = state == null ? new State() : state;
        if (i10 != 0) {
            state.f9209a = i10;
        }
        TypedArray typedArrayA = a(context, state.f9209a, i11, i12);
        Resources resources = context.getResources();
        this.f9199c = typedArrayA.getDimensionPixelSize(m.f14877v, -1);
        this.f9205i = context.getResources().getDimensionPixelSize(e.f14476s0);
        this.f9206j = context.getResources().getDimensionPixelSize(e.f14480u0);
        this.f9200d = typedArrayA.getDimensionPixelSize(m.F, -1);
        int i13 = m.D;
        int i14 = e.f14489z;
        this.f9201e = typedArrayA.getDimension(i13, resources.getDimension(i14));
        int i15 = m.I;
        int i16 = e.A;
        this.f9203g = typedArrayA.getDimension(i15, resources.getDimension(i16));
        this.f9202f = typedArrayA.getDimension(m.f14866u, resources.getDimension(i14));
        this.f9204h = typedArrayA.getDimension(m.E, resources.getDimension(i16));
        boolean z10 = true;
        this.f9207k = typedArrayA.getInt(m.P, 1);
        this.f9208l = typedArrayA.getInt(m.f14844s, 0);
        state2.f9217m = state.f9217m == -2 ? Constants.MAX_HOST_LENGTH : state.f9217m;
        if (state.f9219o != -2) {
            state2.f9219o = state.f9219o;
        } else {
            int i17 = m.O;
            if (typedArrayA.hasValue(i17)) {
                state2.f9219o = typedArrayA.getInt(i17, 0);
            } else {
                state2.f9219o = -1;
            }
        }
        if (state.f9218n != null) {
            state2.f9218n = state.f9218n;
        } else {
            int i18 = m.f14910y;
            if (typedArrayA.hasValue(i18)) {
                state2.f9218n = typedArrayA.getString(i18);
            }
        }
        state2.f9223s = state.f9223s;
        state2.f9224t = state.f9224t == null ? context.getString(k.f14602o) : state.f9224t;
        state2.f9225u = state.f9225u == 0 ? j.f14583a : state.f9225u;
        state2.f9226v = state.f9226v == 0 ? k.f14609v : state.f9226v;
        if (state.f9228x != null && !state.f9228x.booleanValue()) {
            z10 = false;
        }
        state2.f9228x = Boolean.valueOf(z10);
        state2.f9220p = state.f9220p == -2 ? typedArrayA.getInt(m.M, -2) : state.f9220p;
        state2.f9221q = state.f9221q == -2 ? typedArrayA.getInt(m.N, -2) : state.f9221q;
        state2.f9213i = Integer.valueOf(state.f9213i == null ? typedArrayA.getResourceId(m.f14888w, l.f14617d) : state.f9213i.intValue());
        state2.f9214j = Integer.valueOf(state.f9214j == null ? typedArrayA.getResourceId(m.f14899x, 0) : state.f9214j.intValue());
        state2.f9215k = Integer.valueOf(state.f9215k == null ? typedArrayA.getResourceId(m.G, l.f14617d) : state.f9215k.intValue());
        state2.f9216l = Integer.valueOf(state.f9216l == null ? typedArrayA.getResourceId(m.H, 0) : state.f9216l.intValue());
        state2.f9210c = Integer.valueOf(state.f9210c == null ? H(context, typedArrayA, m.f14833r) : state.f9210c.intValue());
        state2.f9212h = Integer.valueOf(state.f9212h == null ? typedArrayA.getResourceId(m.f14921z, l.f14620g) : state.f9212h.intValue());
        if (state.f9211e != null) {
            state2.f9211e = state.f9211e;
        } else {
            int i19 = m.A;
            if (typedArrayA.hasValue(i19)) {
                state2.f9211e = Integer.valueOf(H(context, typedArrayA, i19));
            } else {
                state2.f9211e = Integer.valueOf(new d(context, state2.f9212h.intValue()).j().getDefaultColor());
            }
        }
        state2.f9227w = Integer.valueOf(state.f9227w == null ? typedArrayA.getInt(m.f14855t, MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END) : state.f9227w.intValue());
        state2.f9229y = Integer.valueOf(state.f9229y == null ? typedArrayA.getDimensionPixelSize(m.C, resources.getDimensionPixelSize(e.f14478t0)) : state.f9229y.intValue());
        state2.f9230z = Integer.valueOf(state.f9230z == null ? typedArrayA.getDimensionPixelSize(m.B, resources.getDimensionPixelSize(e.B)) : state.f9230z.intValue());
        state2.A = Integer.valueOf(state.A == null ? typedArrayA.getDimensionPixelOffset(m.J, 0) : state.A.intValue());
        state2.B = Integer.valueOf(state.B == null ? typedArrayA.getDimensionPixelOffset(m.Q, 0) : state.B.intValue());
        state2.C = Integer.valueOf(state.C == null ? typedArrayA.getDimensionPixelOffset(m.K, state2.A.intValue()) : state.C.intValue());
        state2.D = Integer.valueOf(state.D == null ? typedArrayA.getDimensionPixelOffset(m.R, state2.B.intValue()) : state.D.intValue());
        state2.G = Integer.valueOf(state.G == null ? typedArrayA.getDimensionPixelOffset(m.L, 0) : state.G.intValue());
        state2.E = Integer.valueOf(state.E == null ? 0 : state.E.intValue());
        state2.F = Integer.valueOf(state.F == null ? 0 : state.F.intValue());
        state2.H = Boolean.valueOf(state.H == null ? typedArrayA.getBoolean(m.f14822q, false) : state.H.booleanValue());
        typedArrayA.recycle();
        if (state.f9222r == null) {
            state2.f9222r = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            state2.f9222r = state.f9222r;
        }
        this.f9197a = state;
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
        return z.i(context, attributeSetK, m.f14811p, i11, styleAttribute == 0 ? i12 : styleAttribute, new int[0]);
    }

    int A() {
        return this.f9198b.f9212h.intValue();
    }

    int B() {
        return this.f9198b.D.intValue();
    }

    int C() {
        return this.f9198b.B.intValue();
    }

    boolean D() {
        return this.f9198b.f9219o != -1;
    }

    boolean E() {
        return this.f9198b.f9218n != null;
    }

    boolean F() {
        return this.f9198b.H.booleanValue();
    }

    boolean G() {
        return this.f9198b.f9228x.booleanValue();
    }

    void I(int i10) {
        this.f9197a.f9217m = i10;
        this.f9198b.f9217m = i10;
    }

    int b() {
        return this.f9198b.E.intValue();
    }

    int c() {
        return this.f9198b.F.intValue();
    }

    int d() {
        return this.f9198b.f9217m;
    }

    int e() {
        return this.f9198b.f9210c.intValue();
    }

    int f() {
        return this.f9198b.f9227w.intValue();
    }

    int g() {
        return this.f9198b.f9229y.intValue();
    }

    int h() {
        return this.f9198b.f9214j.intValue();
    }

    int i() {
        return this.f9198b.f9213i.intValue();
    }

    int j() {
        return this.f9198b.f9211e.intValue();
    }

    int k() {
        return this.f9198b.f9230z.intValue();
    }

    int l() {
        return this.f9198b.f9216l.intValue();
    }

    int m() {
        return this.f9198b.f9215k.intValue();
    }

    int n() {
        return this.f9198b.f9226v;
    }

    CharSequence o() {
        return this.f9198b.f9223s;
    }

    CharSequence p() {
        return this.f9198b.f9224t;
    }

    int q() {
        return this.f9198b.f9225u;
    }

    int r() {
        return this.f9198b.C.intValue();
    }

    int s() {
        return this.f9198b.A.intValue();
    }

    int t() {
        return this.f9198b.G.intValue();
    }

    int u() {
        return this.f9198b.f9220p;
    }

    int v() {
        return this.f9198b.f9221q;
    }

    int w() {
        return this.f9198b.f9219o;
    }

    Locale x() {
        return this.f9198b.f9222r;
    }

    State y() {
        return this.f9197a;
    }

    String z() {
        return this.f9198b.f9218n;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        private int f9209a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f9210c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f9211e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f9212h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Integer f9213i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Integer f9214j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Integer f9215k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Integer f9216l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f9217m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f9218n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f9219o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f9220p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f9221q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Locale f9222r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private CharSequence f9223s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private CharSequence f9224t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f9225u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f9226v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Integer f9227w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Boolean f9228x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private Integer f9229y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private Integer f9230z;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
            this.f9217m = Constants.MAX_HOST_LENGTH;
            this.f9219o = -2;
            this.f9220p = -2;
            this.f9221q = -2;
            this.f9228x = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f9209a);
            parcel.writeSerializable(this.f9210c);
            parcel.writeSerializable(this.f9211e);
            parcel.writeSerializable(this.f9212h);
            parcel.writeSerializable(this.f9213i);
            parcel.writeSerializable(this.f9214j);
            parcel.writeSerializable(this.f9215k);
            parcel.writeSerializable(this.f9216l);
            parcel.writeInt(this.f9217m);
            parcel.writeString(this.f9218n);
            parcel.writeInt(this.f9219o);
            parcel.writeInt(this.f9220p);
            parcel.writeInt(this.f9221q);
            CharSequence charSequence = this.f9223s;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.f9224t;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.f9225u);
            parcel.writeSerializable(this.f9227w);
            parcel.writeSerializable(this.f9229y);
            parcel.writeSerializable(this.f9230z);
            parcel.writeSerializable(this.A);
            parcel.writeSerializable(this.B);
            parcel.writeSerializable(this.C);
            parcel.writeSerializable(this.D);
            parcel.writeSerializable(this.G);
            parcel.writeSerializable(this.E);
            parcel.writeSerializable(this.F);
            parcel.writeSerializable(this.f9228x);
            parcel.writeSerializable(this.f9222r);
            parcel.writeSerializable(this.H);
            parcel.writeSerializable(this.I);
        }

        State(Parcel parcel) {
            this.f9217m = Constants.MAX_HOST_LENGTH;
            this.f9219o = -2;
            this.f9220p = -2;
            this.f9221q = -2;
            this.f9228x = Boolean.TRUE;
            this.f9209a = parcel.readInt();
            this.f9210c = (Integer) parcel.readSerializable();
            this.f9211e = (Integer) parcel.readSerializable();
            this.f9212h = (Integer) parcel.readSerializable();
            this.f9213i = (Integer) parcel.readSerializable();
            this.f9214j = (Integer) parcel.readSerializable();
            this.f9215k = (Integer) parcel.readSerializable();
            this.f9216l = (Integer) parcel.readSerializable();
            this.f9217m = parcel.readInt();
            this.f9218n = parcel.readString();
            this.f9219o = parcel.readInt();
            this.f9220p = parcel.readInt();
            this.f9221q = parcel.readInt();
            this.f9223s = parcel.readString();
            this.f9224t = parcel.readString();
            this.f9225u = parcel.readInt();
            this.f9227w = (Integer) parcel.readSerializable();
            this.f9229y = (Integer) parcel.readSerializable();
            this.f9230z = (Integer) parcel.readSerializable();
            this.A = (Integer) parcel.readSerializable();
            this.B = (Integer) parcel.readSerializable();
            this.C = (Integer) parcel.readSerializable();
            this.D = (Integer) parcel.readSerializable();
            this.G = (Integer) parcel.readSerializable();
            this.E = (Integer) parcel.readSerializable();
            this.F = (Integer) parcel.readSerializable();
            this.f9228x = (Boolean) parcel.readSerializable();
            this.f9222r = (Locale) parcel.readSerializable();
            this.H = (Boolean) parcel.readSerializable();
            this.I = (Integer) parcel.readSerializable();
        }
    }
}
