package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class i extends BaseAdapter {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f9698h = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f9699a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9700c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9701e;

    public i() {
        Calendar calendarM = u.m();
        this.f9699a = calendarM;
        this.f9700c = calendarM.getMaximum(7);
        this.f9701e = calendarM.getFirstDayOfWeek();
    }

    private int b(int i10) {
        int i11 = i10 + this.f9701e;
        int i12 = this.f9700c;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i10) {
        if (i10 >= this.f9700c) {
            return null;
        }
        return Integer.valueOf(b(i10));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f9700c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(k5.i.f14580x, viewGroup, false);
        }
        this.f9699a.set(7, b(i10));
        textView.setText(this.f9699a.getDisplayName(7, f9698h, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(k5.k.C), this.f9699a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public i(int i10) {
        Calendar calendarM = u.m();
        this.f9699a = calendarM;
        this.f9700c = calendarM.getMaximum(7);
        this.f9701e = i10;
    }
}
