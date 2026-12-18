package com.bumptech.glide;

import a3.o;
import a3.p;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class Registry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f6619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k3.a f6620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k3.e f6621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k3.f f6622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.data.f f6623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h3.f f6624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final k3.b f6625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final k3.d f6626h = new k3.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final k3.c f6627i = new k3.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p0.d f6628j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public NoModelLoaderAvailableException(Object obj, List list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + obj);
        }

        public NoModelLoaderAvailableException(Class cls, Class cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(Class cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(Class cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        p0.d dVarE = q3.a.e();
        this.f6628j = dVarE;
        this.f6619a = new p(dVarE);
        this.f6620b = new k3.a();
        this.f6621c = new k3.e();
        this.f6622d = new k3.f();
        this.f6623e = new com.bumptech.glide.load.data.f();
        this.f6624f = new h3.f();
        this.f6625g = new k3.b();
        r(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    private List f(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f6621c.d(cls, cls2)) {
            for (Class cls5 : this.f6624f.b(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.engine.g(cls, cls4, cls5, this.f6621c.b(cls, cls4), this.f6624f.a(cls4, cls5), this.f6628j));
            }
        }
        return arrayList;
    }

    public Registry a(Class cls, Class cls2, o oVar) {
        this.f6619a.a(cls, cls2, oVar);
        return this;
    }

    public Registry b(Class cls, Class cls2, u2.e eVar) {
        e("legacy_append", cls, cls2, eVar);
        return this;
    }

    public Registry c(Class cls, u2.a aVar) {
        this.f6620b.a(cls, aVar);
        return this;
    }

    public Registry d(Class cls, u2.f fVar) {
        this.f6622d.a(cls, fVar);
        return this;
    }

    public Registry e(String str, Class cls, Class cls2, u2.e eVar) {
        this.f6621c.a(str, eVar, cls, cls2);
        return this;
    }

    public List g() {
        List listB = this.f6625g.b();
        if (listB.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listB;
    }

    public com.bumptech.glide.load.engine.o h(Class cls, Class cls2, Class cls3) {
        Class cls4;
        Class cls5;
        Class cls6;
        com.bumptech.glide.load.engine.o oVarA = this.f6627i.a(cls, cls2, cls3);
        com.bumptech.glide.load.engine.o oVar = null;
        if (this.f6627i.c(oVarA)) {
            return null;
        }
        if (oVarA != null) {
            return oVarA;
        }
        List listF = f(cls, cls2, cls3);
        if (listF.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            oVar = new com.bumptech.glide.load.engine.o(cls4, cls5, cls6, listF, this.f6628j);
        }
        this.f6627i.d(cls4, cls5, cls6, oVar);
        return oVar;
    }

    public List i(Object obj) {
        return this.f6619a.d(obj);
    }

    public List j(Class cls, Class cls2, Class cls3) {
        List listA = this.f6626h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList();
            Iterator it = this.f6619a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : this.f6621c.d((Class) it.next(), cls2)) {
                    if (!this.f6624f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.f6626h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public u2.f k(w2.c cVar) {
        u2.f fVarB = this.f6622d.b(cVar.d());
        if (fVarB != null) {
            return fVarB;
        }
        throw new NoResultEncoderAvailableException(cVar.d());
    }

    public com.bumptech.glide.load.data.e l(Object obj) {
        return this.f6623e.a(obj);
    }

    public u2.a m(Object obj) {
        u2.a aVarB = this.f6620b.b(obj.getClass());
        if (aVarB != null) {
            return aVarB;
        }
        throw new NoSourceEncoderAvailableException(obj.getClass());
    }

    public boolean n(w2.c cVar) {
        return this.f6622d.b(cVar.d()) != null;
    }

    public Registry o(ImageHeaderParser imageHeaderParser) {
        this.f6625g.a(imageHeaderParser);
        return this;
    }

    public Registry p(com.bumptech.glide.load.data.e.a aVar) {
        this.f6623e.b(aVar);
        return this;
    }

    public Registry q(Class cls, Class cls2, h3.e eVar) {
        this.f6624f.c(cls, cls2, eVar);
        return this;
    }

    public final Registry r(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        this.f6621c.e(arrayList);
        return this;
    }
}
