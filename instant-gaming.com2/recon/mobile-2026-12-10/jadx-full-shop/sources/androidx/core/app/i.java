package androidx.core.app;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f2730a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static HandlerThread f2731e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Handler f2732f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        SparseIntArray[] f2734b = new SparseIntArray[9];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList f2735c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Window.OnFrameMetricsAvailableListener f2736d = new WindowOnFrameMetricsAvailableListenerC0032a();

        /* JADX INFO: renamed from: androidx.core.app.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class WindowOnFrameMetricsAvailableListenerC0032a implements Window.OnFrameMetricsAvailableListener {
            WindowOnFrameMetricsAvailableListenerC0032a() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
                a aVar = a.this;
                if ((aVar.f2733a & 1) != 0) {
                    aVar.e(aVar.f2734b[0], frameMetrics.getMetric(8));
                }
                a aVar2 = a.this;
                if ((aVar2.f2733a & 2) != 0) {
                    aVar2.e(aVar2.f2734b[1], frameMetrics.getMetric(1));
                }
                a aVar3 = a.this;
                if ((aVar3.f2733a & 4) != 0) {
                    aVar3.e(aVar3.f2734b[2], frameMetrics.getMetric(3));
                }
                a aVar4 = a.this;
                if ((aVar4.f2733a & 8) != 0) {
                    aVar4.e(aVar4.f2734b[3], frameMetrics.getMetric(4));
                }
                a aVar5 = a.this;
                if ((aVar5.f2733a & 16) != 0) {
                    aVar5.e(aVar5.f2734b[4], frameMetrics.getMetric(5));
                }
                a aVar6 = a.this;
                if ((aVar6.f2733a & 64) != 0) {
                    aVar6.e(aVar6.f2734b[6], frameMetrics.getMetric(7));
                }
                a aVar7 = a.this;
                if ((aVar7.f2733a & 32) != 0) {
                    aVar7.e(aVar7.f2734b[5], frameMetrics.getMetric(6));
                }
                a aVar8 = a.this;
                if ((aVar8.f2733a & 128) != 0) {
                    aVar8.e(aVar8.f2734b[7], frameMetrics.getMetric(0));
                }
                a aVar9 = a.this;
                if ((aVar9.f2733a & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0) {
                    aVar9.e(aVar9.f2734b[8], frameMetrics.getMetric(2));
                }
            }
        }

        a(int i10) {
            this.f2733a = i10;
        }

        @Override // androidx.core.app.i.b
        public void a(Activity activity) {
            if (f2731e == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f2731e = handlerThread;
                handlerThread.start();
                f2732f = new Handler(f2731e.getLooper());
            }
            for (int i10 = 0; i10 <= 8; i10++) {
                SparseIntArray[] sparseIntArrayArr = this.f2734b;
                if (sparseIntArrayArr[i10] == null && (this.f2733a & (1 << i10)) != 0) {
                    sparseIntArrayArr[i10] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f2736d, f2732f);
            this.f2735c.add(new WeakReference(activity));
        }

        @Override // androidx.core.app.i.b
        public SparseIntArray[] b() {
            return this.f2734b;
        }

        @Override // androidx.core.app.i.b
        public SparseIntArray[] c(Activity activity) {
            ArrayList arrayList = this.f2735c;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() == activity) {
                    this.f2735c.remove(weakReference);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f2736d);
            return this.f2734b;
        }

        @Override // androidx.core.app.i.b
        public SparseIntArray[] d() {
            SparseIntArray[] sparseIntArrayArr = this.f2734b;
            this.f2734b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        void e(SparseIntArray sparseIntArray, long j10) {
            if (sparseIntArray != null) {
                int i10 = (int) ((500000 + j10) / 1000000);
                if (j10 >= 0) {
                    sparseIntArray.put(i10, sparseIntArray.get(i10) + 1);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b {
        b() {
        }

        public abstract void a(Activity activity);

        public abstract SparseIntArray[] b();

        public abstract SparseIntArray[] c(Activity activity);

        public abstract SparseIntArray[] d();
    }

    public i() {
        this(1);
    }

    public void a(Activity activity) {
        this.f2730a.a(activity);
    }

    public SparseIntArray[] b() {
        return this.f2730a.b();
    }

    public SparseIntArray[] c(Activity activity) {
        return this.f2730a.c(activity);
    }

    public SparseIntArray[] d() {
        return this.f2730a.d();
    }

    public i(int i10) {
        this.f2730a = new a(i10);
    }
}
