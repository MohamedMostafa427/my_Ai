package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class o extends BaseAdapter {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f9738k = u.m().getMaximum(4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f9739l = (u.m().getMaximum(5) + u.m().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Month f9740a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final DateSelector f9741c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Collection f9742e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    b f9743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final CalendarConstraints f9744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final DayViewDecorator f9745j;

    o(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.f9740a = month;
        this.f9741c = dateSelector;
        this.f9744i = calendarConstraints;
        this.f9745j = dayViewDecorator;
        this.f9742e = dateSelector.s0();
    }

    private String c(Context context, long j10) {
        return h.e(context, j10, l(j10), k(j10), g(j10));
    }

    private void f(Context context) {
        if (this.f9743h == null) {
            this.f9743h = new b(context);
        }
    }

    private boolean j(long j10) {
        Iterator it = this.f9741c.s0().iterator();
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
        boolean zI0 = this.f9744i.g().i0(j10);
        if (zI0) {
            textView.setEnabled(true);
            zJ = j(j10);
            textView.setSelected(zJ);
            if (zJ) {
                aVar = this.f9743h.f9677b;
            } else {
                aVar = l(j10) ? this.f9743h.f9678c : this.f9743h.f9676a;
            }
        } else {
            zJ = false;
            textView.setEnabled(false);
            aVar = this.f9743h.f9682g;
        }
        boolean z10 = zJ;
        DayViewDecorator dayViewDecorator = this.f9745j;
        if (dayViewDecorator == null || i10 == -1) {
            aVar.d(textView);
            return;
        }
        Month month = this.f9740a;
        int i11 = month.f9643e;
        int i12 = month.f9642c;
        aVar.e(textView, dayViewDecorator.a(context, i11, i12, i10, zI0, z10), this.f9745j.g(context, i11, i12, i10, zI0, z10));
        textView.setCompoundDrawables(this.f9745j.c(context, i11, i12, i10, zI0, z10), this.f9745j.e(context, i11, i12, i10, zI0, z10), this.f9745j.d(context, i11, i12, i10, zI0, z10), this.f9745j.b(context, i11, i12, i10, zI0, z10));
        textView.setContentDescription(this.f9745j.f(context, i11, i12, i10, zI0, z10, strC));
    }

    private void p(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (Month.c(j10).equals(this.f9740a)) {
            int i10 = this.f9740a.i(j10);
            o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(i10) - materialCalendarGridView.getFirstVisiblePosition()), j10, i10);
        }
    }

    int a(int i10) {
        return b() + (i10 - 1);
    }

    int b() {
        return this.f9740a.g(this.f9744i.i());
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < b() || i10 > m()) {
            return null;
        }
        return Long.valueOf(this.f9740a.h(n(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(k5.i.f14579w, viewGroup, false);
        }
        int iB = i10 - b();
        if (iB >= 0) {
            Month month = this.f9740a;
            if (iB >= month.f9645i) {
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
        Iterator it = this.f9741c.y().iterator();
        while (it.hasNext()) {
            Object obj = ((p0.c) it.next()).f16565b;
            if (obj != null && ((Long) obj).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f9739l;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f9740a.f9644h;
    }

    boolean h(int i10) {
        return i10 % this.f9740a.f9644h == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    boolean i(int i10) {
        return (i10 + 1) % this.f9740a.f9644h == 0;
    }

    boolean k(long j10) {
        Iterator it = this.f9741c.y().iterator();
        while (it.hasNext()) {
            Object obj = ((p0.c) it.next()).f16564a;
            if (obj != null && ((Long) obj).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    int m() {
        return (b() + this.f9740a.f9645i) - 1;
    }

    int n(int i10) {
        return (i10 - b()) + 1;
    }

    public void q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f9742e.iterator();
        while (it.hasNext()) {
            p(materialCalendarGridView, ((Long) it.next()).longValue());
        }
        DateSelector dateSelector = this.f9741c;
        if (dateSelector != null) {
            Iterator it2 = dateSelector.s0().iterator();
            while (it2.hasNext()) {
                p(materialCalendarGridView, ((Long) it2.next()).longValue());
            }
            this.f9742e = this.f9741c.s0();
        }
    }

    boolean r(int i10) {
        return i10 >= b() && i10 <= m();
    }
}
