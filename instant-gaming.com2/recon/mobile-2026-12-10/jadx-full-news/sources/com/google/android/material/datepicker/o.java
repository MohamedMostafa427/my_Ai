package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class o extends BaseAdapter {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f9724k = u.m().getMaximum(4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f9725l = (u.m().getMaximum(5) + u.m().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Month f9726a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final DateSelector f9727c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Collection f9728e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    b f9729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final CalendarConstraints f9730i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final DayViewDecorator f9731j;

    o(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.f9726a = month;
        this.f9727c = dateSelector;
        this.f9730i = calendarConstraints;
        this.f9731j = dayViewDecorator;
        this.f9728e = dateSelector.s0();
    }

    private String c(Context context, long j10) {
        return h.e(context, j10, l(j10), k(j10), g(j10));
    }

    private void f(Context context) {
        if (this.f9729h == null) {
            this.f9729h = new b(context);
        }
    }

    private boolean j(long j10) {
        Iterator it = this.f9727c.s0().iterator();
        while (it.hasNext()) {
            if (u.a(j10) == u.a(((Long) it.next()).longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean l(long j10) {
        return u.k().getTimeInMillis() == j10;
    }

    private void o(TextView textView, long j10, int i10) {
        boolean zJ;
        a aVar;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strC = c(context, j10);
        textView.setContentDescription(strC);
        boolean zI0 = this.f9730i.g().i0(j10);
        if (zI0) {
            textView.setEnabled(true);
            zJ = j(j10);
            textView.setSelected(zJ);
            if (zJ) {
                aVar = this.f9729h.f9663b;
            } else {
                aVar = l(j10) ? this.f9729h.f9664c : this.f9729h.f9662a;
            }
        } else {
            zJ = false;
            textView.setEnabled(false);
            aVar = this.f9729h.f9668g;
        }
        boolean z10 = zJ;
        DayViewDecorator dayViewDecorator = this.f9731j;
        if (dayViewDecorator == null || i10 == -1) {
            aVar.d(textView);
            return;
        }
        Month month = this.f9726a;
        int i11 = month.f9629e;
        int i12 = month.f9628c;
        aVar.e(textView, dayViewDecorator.a(context, i11, i12, i10, zI0, z10), this.f9731j.g(context, i11, i12, i10, zI0, z10));
        textView.setCompoundDrawables(this.f9731j.c(context, i11, i12, i10, zI0, z10), this.f9731j.e(context, i11, i12, i10, zI0, z10), this.f9731j.d(context, i11, i12, i10, zI0, z10), this.f9731j.b(context, i11, i12, i10, zI0, z10));
        textView.setContentDescription(this.f9731j.f(context, i11, i12, i10, zI0, z10, strC));
    }

    private void p(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (Month.c(j10).equals(this.f9726a)) {
            int i10 = this.f9726a.i(j10);
            o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(i10) - materialCalendarGridView.getFirstVisiblePosition()), j10, i10);
        }
    }

    int a(int i10) {
        return b() + (i10 - 1);
    }

    int b() {
        return this.f9726a.g(this.f9730i.i());
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < b() || i10 > m()) {
            return null;
        }
        return Long.valueOf(this.f9726a.h(n(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(k5.i.f14562w, viewGroup, false);
        }
        int iB = i10 - b();
        if (iB >= 0) {
            Month month = this.f9726a;
            if (iB >= month.f9631i) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iB + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i11 = -1;
        }
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        o(textView, item.longValue(), i11);
        return textView;
    }

    boolean g(long j10) {
        Iterator it = this.f9727c.y().iterator();
        while (it.hasNext()) {
            Object obj = ((p0.c) it.next()).f16549b;
            if (obj != null && ((Long) obj).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f9725l;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f9726a.f9630h;
    }

    boolean h(int i10) {
        return i10 % this.f9726a.f9630h == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    boolean i(int i10) {
        return (i10 + 1) % this.f9726a.f9630h == 0;
    }

    boolean k(long j10) {
        Iterator it = this.f9727c.y().iterator();
        while (it.hasNext()) {
            Object obj = ((p0.c) it.next()).f16548a;
            if (obj != null && ((Long) obj).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    int m() {
        return (b() + this.f9726a.f9631i) - 1;
    }

    int n(int i10) {
        return (i10 - b()) + 1;
    }

    public void q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f9728e.iterator();
        while (it.hasNext()) {
            p(materialCalendarGridView, ((Long) it.next()).longValue());
        }
        DateSelector dateSelector = this.f9727c;
        if (dateSelector != null) {
            Iterator it2 = dateSelector.s0().iterator();
            while (it2.hasNext()) {
                p(materialCalendarGridView, ((Long) it2.next()).longValue());
            }
            this.f9728e = this.f9727c.s0();
        }
    }

    boolean r(int i10) {
        return i10 >= b() && i10 <= m();
    }
}
