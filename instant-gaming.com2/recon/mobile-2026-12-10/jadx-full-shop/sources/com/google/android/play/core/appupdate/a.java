package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f10711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f10713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f10714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f10715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f10716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PendingIntent f10717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PendingIntent f10718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final PendingIntent f10719m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final PendingIntent f10720n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map f10721o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f10722p = false;

    private a(String str, int i10, int i11, int i12, Integer num, int i13, long j10, long j11, long j12, long j13, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        this.f10707a = str;
        this.f10708b = i10;
        this.f10709c = i11;
        this.f10710d = i12;
        this.f10711e = num;
        this.f10712f = i13;
        this.f10713g = j10;
        this.f10714h = j11;
        this.f10715i = j12;
        this.f10716j = j13;
        this.f10717k = pendingIntent;
        this.f10718l = pendingIntent2;
        this.f10719m = pendingIntent3;
        this.f10720n = pendingIntent4;
        this.f10721o = map;
    }

    public static a f(String str, int i10, int i11, int i12, Integer num, int i13, long j10, long j11, long j12, long j13, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        return new a(str, i10, i11, i12, num, i13, j10, j11, j12, j13, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    private final boolean i(d dVar) {
        return dVar.a() && this.f10715i <= this.f10716j;
    }

    public int a() {
        return this.f10710d;
    }

    public boolean b(int i10) {
        return e(d.c(i10)) != null;
    }

    public boolean c(d dVar) {
        return e(dVar) != null;
    }

    public int d() {
        return this.f10709c;
    }

    final PendingIntent e(d dVar) {
        if (dVar.b() == 0) {
            PendingIntent pendingIntent = this.f10718l;
            if (pendingIntent != null) {
                return pendingIntent;
            }
            if (i(dVar)) {
                return this.f10720n;
            }
            return null;
        }
        if (dVar.b() == 1) {
            PendingIntent pendingIntent2 = this.f10717k;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            if (i(dVar)) {
                return this.f10719m;
            }
        }
        return null;
    }

    final void g() {
        this.f10722p = true;
    }

    final boolean h() {
        return this.f10722p;
    }
}
