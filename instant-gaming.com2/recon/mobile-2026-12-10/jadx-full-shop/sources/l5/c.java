package l5;

import android.animation.TypeEvaluator;
import com.google.firebase.perf.util.Constants;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f15495a = new c();

    public static c b() {
        return f15495a;
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer evaluate(float f10, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        float f11 = ((iIntValue >> 24) & Constants.MAX_HOST_LENGTH) / 255.0f;
        float f12 = ((iIntValue >> 16) & Constants.MAX_HOST_LENGTH) / 255.0f;
        float f13 = ((iIntValue >> 8) & Constants.MAX_HOST_LENGTH) / 255.0f;
        float f14 = (iIntValue & Constants.MAX_HOST_LENGTH) / 255.0f;
        int iIntValue2 = num2.intValue();
        float f15 = ((iIntValue2 >> 24) & Constants.MAX_HOST_LENGTH) / 255.0f;
        float f16 = ((iIntValue2 >> 16) & Constants.MAX_HOST_LENGTH) / 255.0f;
        float f17 = ((iIntValue2 >> 8) & Constants.MAX_HOST_LENGTH) / 255.0f;
        float f18 = (iIntValue2 & Constants.MAX_HOST_LENGTH) / 255.0f;
        float fPow = (float) Math.pow(f12, 2.2d);
        float fPow2 = (float) Math.pow(f13, 2.2d);
        float fPow3 = (float) Math.pow(f14, 2.2d);
        float fPow4 = (float) Math.pow(f16, 2.2d);
        float f19 = f11 + ((f15 - f11) * f10);
        float fPow5 = fPow2 + ((((float) Math.pow(f17, 2.2d)) - fPow2) * f10);
        float fPow6 = fPow3 + (f10 * (((float) Math.pow(f18, 2.2d)) - fPow3));
        return Integer.valueOf((Math.round(((float) Math.pow(fPow + ((fPow4 - fPow) * f10), 0.45454545454545453d)) * 255.0f) << 16) | (Math.round(f19 * 255.0f) << 24) | (Math.round(((float) Math.pow(fPow5, 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(fPow6, 0.45454545454545453d)) * 255.0f));
    }
}
