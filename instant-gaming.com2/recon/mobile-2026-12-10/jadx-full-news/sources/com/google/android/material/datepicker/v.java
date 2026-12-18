package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class v extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MaterialCalendar f9747d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9748a;

        a(int i10) {
            this.f9748a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v.this.f9747d.F(v.this.f9747d.v().f(Month.b(this.f9748a, v.this.f9747d.x().f9628c)));
            v.this.f9747d.G(MaterialCalendar.CalendarSelector.DAY);
            v.this.f9747d.E();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f9750u;

        b(TextView textView) {
            super(textView);
            this.f9750u = textView;
        }
    }

    v(MaterialCalendar materialCalendar) {
        this.f9747d = materialCalendar;
    }

    private View.OnClickListener y(int i10) {
        return new a(i10);
    }

    int A(int i10) {
        return this.f9747d.v().l().f9629e + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void m(b bVar, int i10) {
        int iA = A(i10);
        bVar.f9750u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iA)));
        TextView textView = bVar.f9750u;
        textView.setContentDescription(h.k(textView.getContext(), iA));
        com.google.android.material.datepicker.b bVarW = this.f9747d.w();
        Calendar calendarK = u.k();
        com.google.android.material.datepicker.a aVar = calendarK.get(1) == iA ? bVarW.f9667f : bVarW.f9665d;
        Iterator it = this.f9747d.y().s0().iterator();
        while (it.hasNext()) {
            calendarK.setTimeInMillis(((Long) it.next()).longValue());
            if (calendarK.get(1) == iA) {
                aVar = bVarW.f9666e;
            }
        }
        aVar.d(bVar.f9750u);
        bVar.f9750u.setSelected(aVar == bVarW.f9666e);
        bVar.f9750u.setOnClickListener(y(iA));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b o(ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(k5.i.B, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int d() {
        return this.f9747d.v().m();
    }

    int z(int i10) {
        return i10 - this.f9747d.v().l().f9629e;
    }
}
