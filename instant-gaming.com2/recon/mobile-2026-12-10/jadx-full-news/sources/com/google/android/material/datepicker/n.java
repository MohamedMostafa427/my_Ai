package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class n<S> extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9720c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DateSelector f9721e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CalendarConstraints f9722h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends q {
        a() {
        }

        @Override // com.google.android.material.datepicker.q
        public void a() {
            Iterator it = n.this.f9741a.iterator();
            while (it.hasNext()) {
                ((q) it.next()).a();
            }
        }

        @Override // com.google.android.material.datepicker.q
        public void b(Object obj) {
            Iterator it = n.this.f9741a.iterator();
            while (it.hasNext()) {
                ((q) it.next()).b(obj);
            }
        }
    }

    static n k(DateSelector dateSelector, int i10, CalendarConstraints calendarConstraints) {
        n nVar = new n();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        nVar.setArguments(bundle);
        return nVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f9720c = bundle.getInt("THEME_RES_ID_KEY");
        this.f9721e = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f9722h = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f9721e.V(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f9720c)), viewGroup, bundle, this.f9722h, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f9720c);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f9721e);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f9722h);
    }
}
