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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class p extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CalendarConstraints f9746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DateSelector f9747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final DayViewDecorator f9748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MaterialCalendar.l f9749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f9750h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f9751a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f9751a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            if (this.f9751a.getAdapter().r(i10)) {
                p.this.f9749g.a(this.f9751a.getAdapter().getItem(i10).longValue());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f9753u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final MaterialCalendarGridView f9754v;

        b(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(k5.g.f14544u);
            this.f9753u = textView;
            y0.k0(textView, true);
            this.f9754v = (MaterialCalendarGridView) linearLayout.findViewById(k5.g.f14536q);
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
        this.f9750h = (o.f9738k * MaterialCalendar.z(context)) + (m.x(context) ? MaterialCalendar.z(context) : 0);
        this.f9746d = calendarConstraints;
        this.f9747e = dateSelector;
        this.f9748f = dayViewDecorator;
        this.f9749g = lVar;
        v(true);
    }

    int A(Month month) {
        return this.f9746d.l().m(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void m(b bVar, int i10) {
        Month monthL = this.f9746d.l().l(i10);
        bVar.f9753u.setText(monthL.j());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f9754v.findViewById(k5.g.f14536q);
        if (materialCalendarGridView.getAdapter() == null || !monthL.equals(materialCalendarGridView.getAdapter().f9740a)) {
            o oVar = new o(monthL, this.f9747e, this.f9746d, this.f9748f);
            materialCalendarGridView.setNumColumns(monthL.f9644h);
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
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(k5.i.f14582z, viewGroup, false);
        if (!m.x(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.p(-1, this.f9750h));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int d() {
        return this.f9746d.j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long e(int i10) {
        return this.f9746d.l().l(i10).k();
    }

    Month y(int i10) {
        return this.f9746d.l().l(i10);
    }

    CharSequence z(int i10) {
        return y(i10).j();
    }
}
