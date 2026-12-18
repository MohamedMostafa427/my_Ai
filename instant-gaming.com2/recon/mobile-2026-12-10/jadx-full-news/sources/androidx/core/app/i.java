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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f2735a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static HandlerThread f2736e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Handler f2737f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        SparseIntArray[] f2739b = new SparseIntArray[9];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList f2740c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Window.OnFrameMetricsAvailableListener f2741d = new WindowOnFrameMetricsAvailableListenerC0032a();

        /* JADX INFO: renamed from: androidx.core.app.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class WindowOnFrameMetricsAvailableListenerC0032a implements Window.OnFrameMetricsAvailableListener {
            WindowOnFrameMetricsAvailableListenerC0032a() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
                a aVar = a.this;
                if ((aVar.f2738a & 1) != 0) {
                    aVar.e(aVar.f2739b[0], frameMetrics.getMetric(8));
                }
                a aVar2 = a.this;
                if ((aVar2.f2738a & 2) != 0) {
                    aVar2.e(aVar2.f2739b[1], frameMetrics.getMetric(1));
                }
                a aVar3 = a.this;
                if ((aVar3.f2738a & 4) != 0) {
                    aVar3.e(aVar3.f2739b[2], frameMetrics.getMetric(3));
                }
                a aVar4 = a.this;
                if ((aVar4.f2738a & 8) != 0) {
                    aVar4.e(aVar4.f2739b[3], frameMetrics.getMetric(4));
                }
                a aVar5 = a.this;
                if ((aVar5.f2738a & 16) != 0) {
                    aVar5.e(aVar5.f2739b[4], frameMetrics.getMetric(5));
                }
                a aVar6 = a.this;
                if ((aVar6.f2738a & 64) != 0) {
                    aVar6.e(aVar6.f2739b[6], frameMetrics.getMetric(7));
                }
                a aVar7 = a.this;
                if ((aVar7.f2738a & 32) != 0) {
                    aVar7.e(aVar7.f2739b[5], frameMetrics.getMetric(6));
                }
                a aVar8 = a.this;
                if ((aVar8.f2738a & 128) != 0) {
                    aVar8.e(aVar8.f2739b[7], frameMetrics.getMetric(0));
                }
                a aVar9 = a.this;
                if ((aVar9.f2738a & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0) {
                    aVar9.e(aVar9.f2739b[8], frameMetrics.getMetric(2));
                }
            }
        }

        a(int i10) {
            this.f2738a = i10;
        }

        @Override // androidx.core.app.i.b
        public void a(Activity activity) {
            if (f2736e == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f2736e = handlerThread;
                handlerThread.start();
                f2737f = new Handler(f2736e.getLooper());
            }
            for (int i10 = 0; i10 <= 8; i10++) {
                SparseIntArray[] sparseIntArrayArr = this.f2739b;
                if (sparseIntArrayArr[i10] == null && (this.f2738a & (1 << i10)) != 0) {
                    sparseIntArrayArr[i10] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f2741d, f2737f);
            this.f2740c.add(new WeakReference(activity));
        }

        @Override // androidx.core.app.i.b
        public SparseIntArray[] b() {
            return this.f2739b;
        }

        @Override // androidx.core.app.i.b
        public SparseIntArray[] c(Activity activity) {
            ArrayList arrayList = this.f2740c;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() == activity) {
                    this.f2740c.remove(weakReference);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f2741d);
            return this.f2739b;
        }

        @Override // androidx.core.app.i.b
        public SparseIntArray[] d() {
            SparseIntArray[] sparseIntArrayArr = this.f2739b;
            this.f2739b = new SparseIntArray[9];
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        this.f2735a.a(activity);
    }

    public SparseIntArray[] b() {
        return this.f2735a.b();
    }

    public SparseIntArray[] c(Activity activity) {
        return this.f2735a.c(activity);
    }

    public SparseIntArray[] d() {
        return this.f2735a.d();
    }

    public i(int i10) {
        this.f2735a = new a(i10);
    }
}
