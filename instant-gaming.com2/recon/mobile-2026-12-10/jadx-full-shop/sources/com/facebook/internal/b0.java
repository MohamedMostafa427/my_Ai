package com.facebook.internal;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Fragment f8078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private android.app.Fragment f8079b;

    public b0(Fragment fragment) {
        kotlin.jvm.internal.j.f(fragment, "fragment");
        this.f8078a = fragment;
    }

    public final Activity a() {
        Fragment fragment = this.f8078a;
        if (fragment != null) {
            if (fragment != null) {
                return fragment.getActivity();
            }
            return null;
        }
        android.app.Fragment fragment2 = this.f8079b;
        if (fragment2 != null) {
            return fragment2.getActivity();
        }
        return null;
    }

    public final android.app.Fragment b() {
        return this.f8079b;
    }

    public final Fragment c() {
        return this.f8078a;
    }

    public final void d(Intent intent, int i10) {
        Fragment fragment = this.f8078a;
        if (fragment != null) {
            if (fragment != null) {
                fragment.startActivityForResult(intent, i10);
            }
        } else {
            android.app.Fragment fragment2 = this.f8079b;
            if (fragment2 != null) {
                fragment2.startActivityForResult(intent, i10);
            }
        }
    }

    public b0(android.app.Fragment fragment) {
        kotlin.jvm.internal.j.f(fragment, "fragment");
        this.f8079b = fragment;
    }
}
