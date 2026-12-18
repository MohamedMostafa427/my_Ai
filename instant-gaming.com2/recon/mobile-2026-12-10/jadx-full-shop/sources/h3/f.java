package h3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f13585a = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class f13586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f13587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f13588c;

        a(Class cls, Class cls2, e eVar) {
            this.f13586a = cls;
            this.f13587b = cls2;
            this.f13588c = eVar;
        }

        public boolean a(Class cls, Class cls2) {
            return this.f13586a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f13587b);
        }
    }

    public synchronized e a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return g.b();
        }
        for (a aVar : this.f13585a) {
            if (aVar.a(cls, cls2)) {
                return aVar.f13588c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f13585a) {
            if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f13587b)) {
                arrayList.add(aVar.f13587b);
            }
        }
        return arrayList;
    }

    public synchronized void c(Class cls, Class cls2, e eVar) {
        this.f13585a.add(new a(cls, cls2, eVar));
    }
}
