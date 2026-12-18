package com.google.android.material.floatingactionbutton;

import android.animation.Animator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animator f9793a;

    a() {
    }

    public void a() {
        Animator animator = this.f9793a;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void b() {
        this.f9793a = null;
    }

    public void c(Animator animator) {
        a();
        this.f9793a = animator;
    }
}
