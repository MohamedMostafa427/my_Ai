package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final i f6659k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x2.b f6660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p3.f.b f6661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m3.b f6662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.a f6663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f6664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f6665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.h f6666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f6667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f6668i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l3.e f6669j;

    public d(Context context, x2.b bVar, p3.f.b bVar2, m3.b bVar3, b.a aVar, Map map, List list, com.bumptech.glide.load.engine.h hVar, e eVar, int i10) {
        super(context.getApplicationContext());
        this.f6660a = bVar;
        this.f6662c = bVar3;
        this.f6663d = aVar;
        this.f6664e = list;
        this.f6665f = map;
        this.f6666g = hVar;
        this.f6667h = eVar;
        this.f6668i = i10;
        this.f6661b = p3.f.a(bVar2);
    }

    public x2.b a() {
        return this.f6660a;
    }

    public List b() {
        return this.f6664e;
    }

    public synchronized l3.e c() {
        try {
            if (this.f6669j == null) {
                this.f6669j = (l3.e) this.f6663d.build().K();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f6669j;
    }

    public i d(Class cls) {
        i iVar = (i) this.f6665f.get(cls);
        if (iVar == null) {
            for (Map.Entry entry : this.f6665f.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    iVar = (i) entry.getValue();
                }
            }
        }
        return iVar == null ? f6659k : iVar;
    }

    public com.bumptech.glide.load.engine.h e() {
        return this.f6666g;
    }

    public e f() {
        return this.f6667h;
    }

    public int g() {
        return this.f6668i;
    }

    public Registry h() {
        return (Registry) this.f6661b.get();
    }
}
