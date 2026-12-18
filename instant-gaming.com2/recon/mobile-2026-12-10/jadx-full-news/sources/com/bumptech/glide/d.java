package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final i f6646k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x2.b f6647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p3.f.b f6648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m3.b f6649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.a f6650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f6651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f6652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.h f6653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f6654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f6655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l3.e f6656j;

    public d(Context context, x2.b bVar, p3.f.b bVar2, m3.b bVar3, b.a aVar, Map map, List list, com.bumptech.glide.load.engine.h hVar, e eVar, int i10) {
        super(context.getApplicationContext());
        this.f6647a = bVar;
        this.f6649c = bVar3;
        this.f6650d = aVar;
        this.f6651e = list;
        this.f6652f = map;
        this.f6653g = hVar;
        this.f6654h = eVar;
        this.f6655i = i10;
        this.f6648b = p3.f.a(bVar2);
    }

    public x2.b a() {
        return this.f6647a;
    }

    public List b() {
        return this.f6651e;
    }

    public synchronized l3.e c() {
        try {
            if (this.f6656j == null) {
                this.f6656j = (l3.e) this.f6650d.build().K();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f6656j;
    }

    public i d(Class cls) {
        i iVar = (i) this.f6652f.get(cls);
        if (iVar == null) {
            for (Map.Entry entry : this.f6652f.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    iVar = (i) entry.getValue();
                }
            }
        }
        return iVar == null ? f6646k : iVar;
    }

    public com.bumptech.glide.load.engine.h e() {
        return this.f6653g;
    }

    public e f() {
        return this.f6654h;
    }

    public int g() {
        return this.f6655i;
    }

    public Registry h() {
        return (Registry) this.f6648b.get();
    }
}
