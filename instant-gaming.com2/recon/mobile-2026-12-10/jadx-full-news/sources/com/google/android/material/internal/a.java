package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f9869a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f9870b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f9871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9873e;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0129a implements MaterialCheckable.a {
        C0129a() {
        }

        @Override // com.google.android.material.internal.MaterialCheckable.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MaterialCheckable materialCheckable, boolean z10) {
            if (!z10) {
                a aVar = a.this;
                if (!aVar.s(materialCheckable, aVar.f9873e)) {
                    return;
                }
            } else if (!a.this.g(materialCheckable)) {
                return;
            }
            a.this.n();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        void a(Set set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(MaterialCheckable materialCheckable) {
        int id = materialCheckable.getId();
        if (this.f9870b.contains(Integer.valueOf(id))) {
            return false;
        }
        MaterialCheckable materialCheckable2 = (MaterialCheckable) this.f9869a.get(Integer.valueOf(k()));
        if (materialCheckable2 != null) {
            s(materialCheckable2, false);
        }
        boolean zAdd = this.f9870b.add(Integer.valueOf(id));
        if (!materialCheckable.isChecked()) {
            materialCheckable.setChecked(true);
        }
        return zAdd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        b bVar = this.f9871c;
        if (bVar != null) {
            bVar.a(i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s(MaterialCheckable materialCheckable, boolean z10) {
        int id = materialCheckable.getId();
        if (!this.f9870b.contains(Integer.valueOf(id))) {
            return false;
        }
        if (z10 && this.f9870b.size() == 1 && this.f9870b.contains(Integer.valueOf(id))) {
            materialCheckable.setChecked(true);
            return false;
        }
        boolean zRemove = this.f9870b.remove(Integer.valueOf(id));
        if (materialCheckable.isChecked()) {
            materialCheckable.setChecked(false);
        }
        return zRemove;
    }

    public void e(MaterialCheckable materialCheckable) {
        this.f9869a.put(Integer.valueOf(materialCheckable.getId()), materialCheckable);
        if (materialCheckable.isChecked()) {
            g(materialCheckable);
        }
        materialCheckable.setInternalOnCheckedChangeListener(new C0129a());
    }

    public void f(int i10) {
        MaterialCheckable materialCheckable = (MaterialCheckable) this.f9869a.get(Integer.valueOf(i10));
        if (materialCheckable != null && g(materialCheckable)) {
            n();
        }
    }

    public void h() {
        boolean zIsEmpty = this.f9870b.isEmpty();
        Iterator it = this.f9869a.values().iterator();
        while (it.hasNext()) {
            s((MaterialCheckable) it.next(), false);
        }
        if (zIsEmpty) {
            return;
        }
        n();
    }

    public Set i() {
        return new HashSet(this.f9870b);
    }

    public List j(ViewGroup viewGroup) {
        Set setI = i();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof MaterialCheckable) && setI.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public int k() {
        if (!this.f9872d || this.f9870b.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f9870b.iterator().next()).intValue();
    }

    public boolean l() {
        return this.f9873e;
    }

    public boolean m() {
        return this.f9872d;
    }

    public void o(MaterialCheckable materialCheckable) {
        materialCheckable.setInternalOnCheckedChangeListener(null);
        this.f9869a.remove(Integer.valueOf(materialCheckable.getId()));
        this.f9870b.remove(Integer.valueOf(materialCheckable.getId()));
    }

    public void p(b bVar) {
        this.f9871c = bVar;
    }

    public void q(boolean z10) {
        this.f9873e = z10;
    }

    public void r(boolean z10) {
        if (this.f9872d != z10) {
            this.f9872d = z10;
            h();
        }
    }
}
