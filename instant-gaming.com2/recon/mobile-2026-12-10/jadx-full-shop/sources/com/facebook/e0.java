package com.facebook;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends AbstractList {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f7845k = new b(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AtomicInteger f7846l = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f7847a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7848c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7849e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f7850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f7851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f7852j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void a(e0 e0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    public e0(Collection requests) {
        kotlin.jvm.internal.j.f(requests, "requests");
        this.f7849e = String.valueOf(Integer.valueOf(f7846l.incrementAndGet()));
        this.f7851i = new ArrayList();
        this.f7850h = new ArrayList(requests);
    }

    private final List i() {
        return GraphRequest.f7260n.i(this);
    }

    private final d0 l() {
        return GraphRequest.f7260n.l(this);
    }

    public /* bridge */ boolean A(GraphRequest graphRequest) {
        return super.remove(graphRequest);
    }

    public GraphRequest B(int i10) {
        return (GraphRequest) this.f7850h.remove(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public GraphRequest set(int i10, GraphRequest element) {
        kotlin.jvm.internal.j.f(element, "element");
        return (GraphRequest) this.f7850h.set(i10, element);
    }

    public final void D(Handler handler) {
        this.f7847a = handler;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i10, GraphRequest element) {
        kotlin.jvm.internal.j.f(element, "element");
        this.f7850h.add(i10, element);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f7850h.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return g((GraphRequest) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(GraphRequest element) {
        kotlin.jvm.internal.j.f(element, "element");
        return this.f7850h.add(element);
    }

    public final void f(a callback) {
        kotlin.jvm.internal.j.f(callback, "callback");
        if (this.f7851i.contains(callback)) {
            return;
        }
        this.f7851i.add(callback);
    }

    public /* bridge */ boolean g(GraphRequest graphRequest) {
        return super.contains(graphRequest);
    }

    public final List h() {
        return i();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return w((GraphRequest) obj);
        }
        return -1;
    }

    public final d0 j() {
        return l();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return x((GraphRequest) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public GraphRequest get(int i10) {
        return (GraphRequest) this.f7850h.get(i10);
    }

    public final String p() {
        return this.f7852j;
    }

    public final Handler q() {
        return this.f7847a;
    }

    public final List r() {
        return this.f7851i;
    }

    public final String s() {
        return this.f7849e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return u();
    }

    public final List t() {
        return this.f7850h;
    }

    public int u() {
        return this.f7850h.size();
    }

    public final int v() {
        return this.f7848c;
    }

    public /* bridge */ int w(GraphRequest graphRequest) {
        return super.indexOf(graphRequest);
    }

    public /* bridge */ int x(GraphRequest graphRequest) {
        return super.lastIndexOf(graphRequest);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final /* bridge */ GraphRequest remove(int i10) {
        return B(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return A((GraphRequest) obj);
        }
        return false;
    }

    public e0(GraphRequest... requests) {
        kotlin.jvm.internal.j.f(requests, "requests");
        this.f7849e = String.valueOf(Integer.valueOf(f7846l.incrementAndGet()));
        this.f7851i = new ArrayList();
        this.f7850h = new ArrayList(kotlin.collections.e.e(requests));
    }
}
