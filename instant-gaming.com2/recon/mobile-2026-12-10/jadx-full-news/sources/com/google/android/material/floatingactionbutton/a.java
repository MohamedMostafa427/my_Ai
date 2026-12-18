package com.google.android.material.floatingactionbutton;

import android.animation.Animator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animator f9779a;

    a() {
    }

    public void a() {
        Animator animator = this.f9779a;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void b() {
        this.f9779a = null;
    }

    public void c(Animator animator) {
        a();
        this.f9779a = animator;
    }
}
