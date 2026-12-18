package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f10697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f10699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f10700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f10701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f10702j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PendingIntent f10703k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PendingIntent f10704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final PendingIntent f10705m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final PendingIntent f10706n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map f10707o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f10708p = false;

    private a(String str, int i10, int i11, int i12, Integer num, int i13, long j10, long j11, long j12, long j13, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        this.f10693a = str;
        this.f10694b = i10;
        this.f10695c = i11;
        this.f10696d = i12;
        this.f10697e = num;
        this.f10698f = i13;
        this.f10699g = j10;
        this.f10700h = j11;
        this.f10701i = j12;
        this.f10702j = j13;
        this.f10703k = pendingIntent;
        this.f10704l = pendingIntent2;
        this.f10705m = pendingIntent3;
        this.f10706n = pendingIntent4;
        this.f10707o = map;
    }

    public static a f(String str, int i10, int i11, int i12, Integer num, int i13, long j10, long j11, long j12, long j13, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        return new a(str, i10, i11, i12, num, i13, j10, j11, j12, j13, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    private final boolean i(d dVar) {
        return dVar.a() && this.f10701i <= this.f10702j;
    }

    public int a() {
        return this.f10696d;
    }

    public boolean b(int i10) {
        return e(d.c(i10)) != null;
    }

    public boolean c(d dVar) {
        return e(dVar) != null;
    }

    public int d() {
        return this.f10695c;
    }

    final PendingIntent e(d dVar) {
        if (dVar.b() == 0) {
            PendingIntent pendingIntent = this.f10704l;
            if (pendingIntent != null) {
                return pendingIntent;
            }
            if (i(dVar)) {
                return this.f10706n;
            }
            return null;
        }
        if (dVar.b() == 1) {
            PendingIntent pendingIntent2 = this.f10703k;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            if (i(dVar)) {
                return this.f10705m;
            }
        }
        return null;
    }

    final void g() {
        this.f10708p = true;
    }

    final boolean h() {
        return this.f10708p;
    }
}
