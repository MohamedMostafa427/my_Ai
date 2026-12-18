package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import k5.g;
import k5.i;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Chip f10658a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Chip f10659c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ClockHandView f10660e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ClockFaceView f10661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MaterialButtonToggleGroup f10662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnClickListener f10663j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.c(TimePickerView.this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.d(TimePickerView.this);
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GestureDetector f10666a;

        c(GestureDetector gestureDetector) {
            this.f10666a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f10666a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface d {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface e {
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    static /* synthetic */ e c(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    static /* synthetic */ d d(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    private void e() {
        Chip chip = this.f10658a;
        int i10 = g.f14527l0;
        chip.setTag(i10, 12);
        this.f10659c.setTag(i10, 10);
        this.f10658a.setOnClickListener(this.f10663j);
        this.f10659c.setOnClickListener(this.f10663j);
        this.f10658a.setAccessibilityClassName("android.view.View");
        this.f10659c.setAccessibilityClassName("android.view.View");
    }

    private void f() {
        c cVar = new c(new GestureDetector(getContext(), new b()));
        this.f10658a.setOnTouchListener(cVar);
        this.f10659c.setOnTouchListener(cVar);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            this.f10659c.sendAccessibilityEvent(8);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10663j = new a();
        LayoutInflater.from(context).inflate(i.f14577u, this);
        this.f10661h = (ClockFaceView) findViewById(g.f14520i);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(g.f14526l);
        this.f10662i = materialButtonToggleGroup;
        materialButtonToggleGroup.addOnButtonCheckedListener(new MaterialButtonToggleGroup.b() { // from class: com.google.android.material.timepicker.e
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.b
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i11, boolean z10) {
                this.f10674a.getClass();
            }
        });
        this.f10658a = (Chip) findViewById(g.f14532o);
        this.f10659c = (Chip) findViewById(g.f14528m);
        this.f10660e = (ClockHandView) findViewById(g.f14522j);
        f();
        e();
    }
}
