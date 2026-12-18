package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.R;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f15161a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ m8.q f15162c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.d(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {R.styleable.AppCompatTheme_textColorAlertDialogListItem, R.styleable.AppCompatTheme_windowActionBar, R.styleable.AppCompatTheme_windowMinWidthMajor}, m = "collect")
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(e8.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= RecyclerView.UNDEFINED_DURATION;
            return FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.this.a(null, this);
        }
    }

    public FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(b bVar, m8.q qVar) {
        this.f15161a = bVar;
        this.f15162c = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.b
    public Object a(c cVar, e8.c cVar2) throws Throwable {
        AnonymousClass1 anonymousClass1;
        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
        t tVar;
        m8.q qVar;
        SafeCollector safeCollector;
        Throwable th;
        SafeCollector safeCollector2;
        Object objInvoke;
        if (cVar2 instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar2;
            int i10 = anonymousClass1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                anonymousClass1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar2);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar2);
        }
        Object obj = anonymousClass1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            try {
                b bVar = this.f15161a;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = cVar;
                anonymousClass1.label = 1;
                if (bVar.a(cVar, anonymousClass1) != objF) {
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                    safeCollector = new SafeCollector(cVar, anonymousClass1.getContext());
                    m8.q qVar2 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f15162c;
                    anonymousClass1.L$0 = safeCollector;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    kotlin.jvm.internal.i.c(6);
                    objInvoke = qVar2.invoke(safeCollector, null, anonymousClass1);
                    kotlin.jvm.internal.i.c(7);
                    if (objInvoke != objF) {
                        safeCollector2 = safeCollector;
                        safeCollector2.releaseIntercepted();
                        return z7.m.f18828a;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                tVar = new t(th);
                qVar = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f15162c;
                anonymousClass1.L$0 = th;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                if (FlowKt__EmittersKt.c(tVar, qVar, th, anonymousClass1) == objF) {
                    throw th;
                }
            }
            return objF;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                Throwable th3 = (Throwable) anonymousClass1.L$0;
                kotlin.d.b(obj);
                throw th3;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            safeCollector2 = (SafeCollector) anonymousClass1.L$0;
            try {
                kotlin.d.b(obj);
                safeCollector2.releaseIntercepted();
                return z7.m.f18828a;
            } catch (Throwable th4) {
                th = th4;
                safeCollector2.releaseIntercepted();
                throw th;
            }
        }
        cVar = (c) anonymousClass1.L$1;
        flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) anonymousClass1.L$0;
        try {
            kotlin.d.b(obj);
            safeCollector = new SafeCollector(cVar, anonymousClass1.getContext());
            try {
                m8.q qVar3 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f15162c;
                anonymousClass1.L$0 = safeCollector;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                kotlin.jvm.internal.i.c(6);
                objInvoke = qVar3.invoke(safeCollector, null, anonymousClass1);
                kotlin.jvm.internal.i.c(7);
                if (objInvoke != objF) {
                    safeCollector2 = safeCollector;
                    safeCollector2.releaseIntercepted();
                    return z7.m.f18828a;
                }
                return objF;
            } catch (Throwable th5) {
                th = th5;
                safeCollector2 = safeCollector;
                safeCollector2.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            tVar = new t(th);
            qVar = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f15162c;
            anonymousClass1.L$0 = th;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 2;
            if (FlowKt__EmittersKt.c(tVar, qVar, th, anonymousClass1) == objF) {
                throw th;
            }
        }
    }
}
