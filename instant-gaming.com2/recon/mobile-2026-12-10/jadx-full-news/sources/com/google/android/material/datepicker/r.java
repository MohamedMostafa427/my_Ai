package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class r extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final LinkedHashSet f9741a = new LinkedHashSet();

    r() {
    }

    boolean i(q qVar) {
        return this.f9741a.add(qVar);
    }

    void j() {
        this.f9741a.clear();
    }
}
