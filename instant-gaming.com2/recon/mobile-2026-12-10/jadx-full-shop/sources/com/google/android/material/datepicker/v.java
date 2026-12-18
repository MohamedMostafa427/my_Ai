package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class v extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MaterialCalendar f9761d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9762a;

        a(int i10) {
            this.f9762a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v.this.f9761d.F(v.this.f9761d.v().f(Month.b(this.f9762a, v.this.f9761d.x().f9642c)));
            v.this.f9761d.G(MaterialCalendar.CalendarSelector.DAY);
            v.this.f9761d.E();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f9764u;

        b(TextView textView) {
            super(textView);
            this.f9764u = textView;
        }
    }

    v(MaterialCalendar materialCalendar) {
        this.f9761d = materialCalendar;
    }

    private View.OnClickListener y(int i10) {
        return new a(i10);
    }

    int A(int i10) {
        return this.f9761d.v().l().f9643e + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void m(b bVar, int i10) {
        int iA = A(i10);
        bVar.f9764u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iA)));
        TextView textView = bVar.f9764u;
        textView.setContentDescription(h.k(textView.getContext(), iA));
        com.google.android.material.datepicker.b bVarW = this.f9761d.w();
        Calendar calendarK = u.k();
        com.google.android.material.datepicker.a aVar = calendarK.get(1) == iA ? bVarW.f9681f : bVarW.f9679d;
        Iterator it = this.f9761d.y().s0().iterator();
        while (it.hasNext()) {
            calendarK.setTimeInMillis(((Long) it.next()).longValue());
            if (calendarK.get(1) == iA) {
                aVar = bVarW.f9680e;
            }
        }
        aVar.d(bVar.f9764u);
        bVar.f9764u.setSelected(aVar == bVarW.f9680e);
        bVar.f9764u.setOnClickListener(y(iA));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b o(ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(k5.i.B, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int d() {
        return this.f9761d.v().m();
    }

    int z(int i10) {
        return i10 - this.f9761d.v().l().f9643e;
    }
}
