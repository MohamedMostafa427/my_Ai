package androidx.room;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class RoomDatabase$closeBarrier$1 extends FunctionReferenceImpl implements m8.a {
    RoomDatabase$closeBarrier$1(Object obj) {
        super(0, obj, RoomDatabase.class, "onClosed", "onClosed()V", 0);
    }

    public final void d() {
        ((RoomDatabase) this.receiver).M();
    }

    @Override // m8.a
    public /* bridge */ /* synthetic */ Object invoke() {
        d();
        return z7.m.f18828a;
    }
}
