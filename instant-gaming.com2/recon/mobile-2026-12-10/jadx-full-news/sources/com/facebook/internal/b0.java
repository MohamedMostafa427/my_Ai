package com.facebook.internal;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Fragment f8066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private android.app.Fragment f8067b;

    public b0(Fragment fragment) {
        kotlin.jvm.internal.k.f(fragment, "fragment");
        this.f8066a = fragment;
    }

    public final Activity a() {
        Fragment fragment = this.f8066a;
        if (fragment != null) {
            if (fragment != null) {
                return fragment.getActivity();
            }
            return null;
        }
        android.app.Fragment fragment2 = this.f8067b;
        if (fragment2 != null) {
            return fragment2.getActivity();
        }
        return null;
    }

    public final android.app.Fragment b() {
        return this.f8067b;
    }

    public final Fragment c() {
        return this.f8066a;
    }

    public final void d(Intent intent, int i10) {
        Fragment fragment = this.f8066a;
        if (fragment != null) {
            if (fragment != null) {
                fragment.startActivityForResult(intent, i10);
            }
        } else {
            android.app.Fragment fragment2 = this.f8067b;
            if (fragment2 != null) {
                fragment2.startActivityForResult(intent, i10);
            }
        }
    }

    public b0(android.app.Fragment fragment) {
        kotlin.jvm.internal.k.f(fragment, "fragment");
        this.f8067b = fragment;
    }
}
