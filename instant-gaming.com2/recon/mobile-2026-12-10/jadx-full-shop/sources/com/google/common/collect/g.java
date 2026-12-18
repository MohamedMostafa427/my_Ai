package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f11364a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f11365c;

        a(Object obj) {
            this.f11365c = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f11364a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f11364a) {
                throw new NoSuchElementException();
            }
            this.f11364a = true;
            return this.f11365c;
        }
    }

    public static boolean a(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !com.google.common.base.g.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static Object b(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static q c(Object obj) {
        return new a(obj);
    }
}
