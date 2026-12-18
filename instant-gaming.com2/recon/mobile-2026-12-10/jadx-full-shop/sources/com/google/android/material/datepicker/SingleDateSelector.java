package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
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
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f9664a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f9665c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SimpleDateFormat f9666e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends e {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ q f9667m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f9668n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, q qVar, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f9667m = qVar;
            this.f9668n = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            SingleDateSelector.this.f9664a = this.f9668n.getError();
            this.f9667m.a();
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l10) {
            if (l10 == null) {
                SingleDateSelector.this.d();
            } else {
                SingleDateSelector.this.y0(l10.longValue());
            }
            SingleDateSelector.this.f9664a = null;
            this.f9667m.b(SingleDateSelector.this.u0());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector createFromParcel(Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.f9665c = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector[] newArray(int i10) {
            return new SingleDateSelector[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f9665c = null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View V(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, q qVar) {
        View viewInflate = layoutInflater.inflate(k5.i.H, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(k5.g.G);
        EditText editText = textInputLayout.getEditText();
        Integer numF = o5.a.f(viewInflate.getContext(), k5.c.f14387m);
        if (numF != null) {
            editText.setHintTextColor(numF.intValue());
        }
        if (com.google.android.material.internal.k.b()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatF = this.f9666e;
        boolean z10 = simpleDateFormatF != null;
        if (!z10) {
            simpleDateFormatF = u.f();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatF;
        String pattern = z10 ? simpleDateFormat.toPattern() : u.g(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        Long l10 = this.f9665c;
        if (l10 != null) {
            editText.setText(simpleDateFormat.format(l10));
        }
        editText.addTextChangedListener(new a(pattern, simpleDateFormat, textInputLayout, calendarConstraints, qVar, textInputLayout));
        if (!DateSelector.z0(viewInflate.getContext())) {
            DateSelector.U(editText);
        }
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String c0(Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f9665c;
        return resources.getString(k5.k.f14612y, l10 == null ? resources.getString(k5.k.f14613z) : h.m(l10.longValue()));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Long u0() {
        return this.f9665c;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int f0(Context context) {
        return u5.b.f(context, k5.c.I, m.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean j0() {
        return this.f9665c != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection s0() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.f9665c;
        if (l10 != null) {
            arrayList.add(l10);
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(this.f9665c);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String x(Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f9665c;
        if (l10 == null) {
            return resources.getString(k5.k.B);
        }
        return resources.getString(k5.k.A, h.m(l10.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection y() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void y0(long j10) {
        this.f9665c = Long.valueOf(j10);
    }
}
