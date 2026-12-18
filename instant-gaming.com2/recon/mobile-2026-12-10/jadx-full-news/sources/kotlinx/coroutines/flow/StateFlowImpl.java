package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.channels.BufferOverflow;
import x8.a0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class StateFlowImpl extends kotlinx.coroutines.flow.internal.a implements l, b, kotlinx.coroutines.flow.internal.j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15199i = AtomicReferenceFieldUpdater.newUpdater(StateFlowImpl.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15200h;

    public StateFlowImpl(Object obj) {
        this._state$volatile = obj;
    }

    private final boolean o(Object obj, Object obj2) {
        int i10;
        kotlinx.coroutines.flow.internal.c[] cVarArrK;
        synchronized (this) {
            Object obj3 = f15199i.get(this);
            if (obj != null && !kotlin.jvm.internal.k.a(obj3, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.k.a(obj3, obj2)) {
                return true;
            }
            f15199i.set(this, obj2);
            int i11 = this.f15200h;
            if ((i11 & 1) != 0) {
                this.f15200h = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f15200h = i12;
            kotlinx.coroutines.flow.internal.c[] cVarArrK2 = k();
            z7.m mVar = z7.m.f18828a;
            while (true) {
                s[] sVarArr = (s[]) cVarArrK2;
                if (sVarArr != null) {
                    for (s sVar : sVarArr) {
                        if (sVar != null) {
                            sVar.g();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f15200h;
                    if (i10 == i12) {
                        this.f15200h = i12 + 1;
                        return true;
                    }
                    cVarArrK = k();
                    z7.m mVar2 = z7.m.f18828a;
                }
                cVarArrK2 = cVarArrK;
                i12 = i10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[Catch: all -> 0x0042, PHI: r2 r6 r7 r8 r11
      0x008f: PHI (r2v4 kotlinx.coroutines.u1) = (r2v2 kotlinx.coroutines.u1), (r2v3 kotlinx.coroutines.u1), (r2v3 kotlinx.coroutines.u1), (r2v9 kotlinx.coroutines.u1) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r6v4 kotlinx.coroutines.flow.s) = 
      (r6v2 kotlinx.coroutines.flow.s)
      (r6v3 kotlinx.coroutines.flow.s)
      (r6v3 kotlinx.coroutines.flow.s)
      (r6v10 kotlinx.coroutines.flow.s)
     binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r7v2 kotlinx.coroutines.flow.c) = 
      (r7v0 kotlinx.coroutines.flow.c)
      (r7v1 kotlinx.coroutines.flow.c)
      (r7v1 kotlinx.coroutines.flow.c)
      (r7v6 kotlinx.coroutines.flow.c)
     binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r8v4 kotlinx.coroutines.flow.StateFlowImpl) = 
      (r8v2 kotlinx.coroutines.flow.StateFlowImpl)
      (r8v3 kotlinx.coroutines.flow.StateFlowImpl)
      (r8v3 kotlinx.coroutines.flow.StateFlowImpl)
      (r8v10 kotlinx.coroutines.flow.StateFlowImpl)
     binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r11v5 java.lang.Object) = (r11v3 java.lang.Object), (r11v4 java.lang.Object), (r11v4 java.lang.Object), (r11v18 java.lang.Object) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0099 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x009e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c3 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d5 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.coroutines.flow.n, kotlinx.coroutines.flow.b
    public java.lang.Object a(kotlinx.coroutines.flow.c r11, e8.c r12) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StateFlowImpl.a(kotlinx.coroutines.flow.c, e8.c):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.l
    public boolean b(Object obj, Object obj2) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.m.f15226a;
        }
        if (obj2 == null) {
            obj2 = kotlinx.coroutines.flow.internal.m.f15226a;
        }
        return o(obj, obj2);
    }

    @Override // kotlinx.coroutines.flow.internal.j
    public b c(kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        return r.d(this, dVar, i10, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.k, kotlinx.coroutines.flow.c
    public Object emit(Object obj, e8.c cVar) {
        setValue(obj);
        return z7.m.f18828a;
    }

    @Override // kotlinx.coroutines.flow.l
    public Object getValue() {
        a0 a0Var = kotlinx.coroutines.flow.internal.m.f15226a;
        Object obj = f15199i.get(this);
        if (obj == a0Var) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public s g() {
        return new s();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.a
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public s[] h(int i10) {
        return new s[i10];
    }

    @Override // kotlinx.coroutines.flow.l
    public void setValue(Object obj) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.m.f15226a;
        }
        o(null, obj);
    }
}
