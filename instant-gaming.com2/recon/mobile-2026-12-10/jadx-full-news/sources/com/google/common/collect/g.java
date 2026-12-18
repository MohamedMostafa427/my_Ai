package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f11350a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f11351c;

        a(Object obj) {
            this.f11351c = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f11350a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f11350a) {
                throw new NoSuchElementException();
            }
            this.f11350a = true;
            return this.f11351c;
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
