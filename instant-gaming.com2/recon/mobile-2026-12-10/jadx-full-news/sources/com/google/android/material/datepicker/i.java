package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class i extends BaseAdapter {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f9684h = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f9685a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9686c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9687e;

    public i() {
        Calendar calendarM = u.m();
        this.f9685a = calendarM;
        this.f9686c = calendarM.getMaximum(7);
        this.f9687e = calendarM.getFirstDayOfWeek();
    }

    private int b(int i10) {
        int i11 = i10 + this.f9687e;
        int i12 = this.f9686c;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i10) {
        if (i10 >= this.f9686c) {
            return null;
        }
        return Integer.valueOf(b(i10));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f9686c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(k5.i.f14563x, viewGroup, false);
        }
        this.f9685a.set(7, b(i10));
        textView.setText(this.f9685a.getDisplayName(7, f9684h, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(k5.k.C), this.f9685a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public i(int i10) {
        Calendar calendarM = u.m();
        this.f9685a = calendarM;
        this.f9686c = calendarM.getMaximum(7);
        this.f9687e = i10;
    }
}
