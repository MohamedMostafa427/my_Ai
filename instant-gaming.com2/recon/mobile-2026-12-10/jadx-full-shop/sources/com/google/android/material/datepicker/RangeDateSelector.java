package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class RangeDateSelector implements DateSelector<p0.c> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f9648a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f9649c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f9650e = " ";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Long f9651h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Long f9652i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Long f9653j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Long f9654k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private SimpleDateFormat f9655l;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends e {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f9656m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f9657n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ q f9658o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, q qVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f9656m = textInputLayout2;
            this.f9657n = textInputLayout3;
            this.f9658o = qVar;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.f9653j = null;
            RangeDateSelector.this.k(this.f9656m, this.f9657n, this.f9658o);
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l10) {
            RangeDateSelector.this.f9653j = l10;
            RangeDateSelector.this.k(this.f9656m, this.f9657n, this.f9658o);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends e {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f9660m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f9661n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ q f9662o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, q qVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f9660m = textInputLayout2;
            this.f9661n = textInputLayout3;
            this.f9662o = qVar;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.f9654k = null;
            RangeDateSelector.this.k(this.f9660m, this.f9661n, this.f9662o);
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l10) {
            RangeDateSelector.this.f9654k = l10;
            RangeDateSelector.this.k(this.f9660m, this.f9661n, this.f9662o);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.f9651h = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.f9652i = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i10) {
            return new RangeDateSelector[i10];
        }
    }

    private void f(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.f9649c.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    private boolean h(long j10, long j11) {
        return j10 <= j11;
    }

    private void i(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.f9649c);
        textInputLayout2.setError(" ");
    }

    private void j(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            this.f9648a = textInputLayout.getError();
        } else if (TextUtils.isEmpty(textInputLayout2.getError())) {
            this.f9648a = null;
        } else {
            this.f9648a = textInputLayout2.getError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, q qVar) {
        Long l10 = this.f9653j;
        if (l10 == null || this.f9654k == null) {
            f(textInputLayout, textInputLayout2);
            qVar.a();
        } else if (h(l10.longValue(), this.f9654k.longValue())) {
            this.f9651h = this.f9653j;
            this.f9652i = this.f9654k;
            qVar.b(u0());
        } else {
            i(textInputLayout, textInputLayout2);
            qVar.a();
        }
        j(textInputLayout, textInputLayout2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View V(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, q qVar) {
        View viewInflate = layoutInflater.inflate(k5.i.I, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(k5.g.I);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(k5.g.H);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        Integer numF = o5.a.f(viewInflate.getContext(), k5.c.f14387m);
        if (numF != null) {
            editText.setHintTextColor(numF.intValue());
            editText2.setHintTextColor(numF.intValue());
        }
        if (com.google.android.material.internal.k.b()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f9649c = viewInflate.getResources().getString(k5.k.H);
        SimpleDateFormat simpleDateFormatF = this.f9655l;
        boolean z10 = simpleDateFormatF != null;
        if (!z10) {
            simpleDateFormatF = u.f();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatF;
        Long l10 = this.f9651h;
        if (l10 != null) {
            editText.setText(simpleDateFormat.format(l10));
            this.f9653j = this.f9651h;
        }
        Long l11 = this.f9652i;
        if (l11 != null) {
            editText2.setText(simpleDateFormat.format(l11));
            this.f9654k = this.f9652i;
        }
        String pattern = z10 ? simpleDateFormat.toPattern() : u.g(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        editText.addTextChangedListener(new a(pattern, simpleDateFormat, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, qVar));
        editText2.addTextChangedListener(new b(pattern, simpleDateFormat, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, qVar));
        if (!DateSelector.z0(viewInflate.getContext())) {
            DateSelector.U(editText, editText2);
        }
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String c0(Context context) {
        Resources resources = context.getResources();
        p0.c cVarA = h.a(this.f9651h, this.f9652i);
        Object obj = cVarA.f16564a;
        String string = obj == null ? resources.getString(k5.k.f14613z) : (String) obj;
        Object obj2 = cVarA.f16565b;
        return resources.getString(k5.k.f14611x, string, obj2 == null ? resources.getString(k5.k.f14613z) : (String) obj2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int f0(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return u5.b.f(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(k5.e.D0) ? k5.c.I : k5.c.G, m.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public p0.c u0() {
        return new p0.c(this.f9651h, this.f9652i);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean j0() {
        Long l10 = this.f9651h;
        return (l10 == null || this.f9652i == null || !h(l10.longValue(), this.f9652i.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection s0() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.f9651h;
        if (l10 != null) {
            arrayList.add(l10);
        }
        Long l11 = this.f9652i;
        if (l11 != null) {
            arrayList.add(l11);
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(this.f9651h);
        parcel.writeValue(this.f9652i);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String x(Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f9651h;
        if (l10 == null && this.f9652i == null) {
            return resources.getString(k5.k.O);
        }
        Long l11 = this.f9652i;
        if (l11 == null) {
            return resources.getString(k5.k.M, h.c(l10.longValue()));
        }
        if (l10 == null) {
            return resources.getString(k5.k.L, h.c(l11.longValue()));
        }
        p0.c cVarA = h.a(l10, l11);
        return resources.getString(k5.k.N, cVarA.f16564a, cVarA.f16565b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection y() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p0.c(this.f9651h, this.f9652i));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void y0(long j10) {
        Long l10 = this.f9651h;
        if (l10 == null) {
            this.f9651h = Long.valueOf(j10);
        } else if (this.f9652i == null && h(l10.longValue(), j10)) {
            this.f9652i = Long.valueOf(j10);
        } else {
            this.f9652i = null;
            this.f9651h = Long.valueOf(j10);
        }
    }
}
