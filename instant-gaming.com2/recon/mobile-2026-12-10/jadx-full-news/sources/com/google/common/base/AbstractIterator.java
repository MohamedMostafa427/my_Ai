package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractIterator implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private State f11241a = State.NOT_READY;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f11242c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11248a;

        static {
            int[] iArr = new int[State.values().length];
            f11248a = iArr;
            try {
                iArr[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11248a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    protected AbstractIterator() {
    }

    private boolean d() {
        this.f11241a = State.FAILED;
        this.f11242c = b();
        if (this.f11241a == State.DONE) {
            return false;
        }
        this.f11241a = State.READY;
        return true;
    }

    protected abstract Object b();

    protected final Object c() {
        this.f11241a = State.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        j.p(this.f11241a != State.FAILED);
        int i10 = a.f11248a[this.f11241a.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            return d();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f11241a = State.NOT_READY;
        Object objA = f.a(this.f11242c);
        this.f11242c = null;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
