package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class p extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CalendarConstraints f9732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DateSelector f9733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final DayViewDecorator f9734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MaterialCalendar.l f9735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f9736h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f9737a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f9737a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            if (this.f9737a.getAdapter().r(i10)) {
                p.this.f9735g.a(this.f9737a.getAdapter().getItem(i10).longValue());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f9739u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final MaterialCalendarGridView f9740v;

        b(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(k5.g.f14527u);
            this.f9739u = textView;
            y0.k0(textView, true);
            this.f9740v = (MaterialCalendarGridView) linearLayout.findViewById(k5.g.f14519q);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    p(Context context, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, MaterialCalendar.l lVar) {
        Month monthL = calendarConstraints.l();
        Month monthH = calendarConstraints.h();
        Month monthK = calendarConstraints.k();
        if (monthL.compareTo(monthK) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (monthK.compareTo(monthH) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f9736h = (o.f9724k * MaterialCalendar.z(context)) + (m.x(context) ? MaterialCalendar.z(context) : 0);
        this.f9732d = calendarConstraints;
        this.f9733e = dateSelector;
        this.f9734f = dayViewDecorator;
        this.f9735g = lVar;
        v(true);
    }

    int A(Month month) {
        return this.f9732d.l().m(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void m(b bVar, int i10) {
        Month monthL = this.f9732d.l().l(i10);
        bVar.f9739u.setText(monthL.j());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f9740v.findViewById(k5.g.f14519q);
        if (materialCalendarGridView.getAdapter() == null || !monthL.equals(materialCalendarGridView.getAdapter().f9726a)) {
            o oVar = new o(monthL, this.f9733e, this.f9732d, this.f9734f);
            materialCalendarGridView.setNumColumns(monthL.f9630h);
            materialCalendarGridView.setAdapter((ListAdapter) oVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b o(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(k5.i.f14565z, viewGroup, false);
        if (!m.x(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.p(-1, this.f9736h));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int d() {
        return this.f9732d.j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long e(int i10) {
        return this.f9732d.l().l(i10).k();
    }

    Month y(int i10) {
        return this.f9732d.l().l(i10);
    }

    CharSequence z(int i10) {
        return y(i10).j();
    }
}
