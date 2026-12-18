package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class q extends androidx.appcompat.view.menu.e {
    public q(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) a(i10, i11, i12, charSequence);
        s sVar = new s(w(), this, gVar);
        gVar.x(sVar);
        return sVar;
    }
}
