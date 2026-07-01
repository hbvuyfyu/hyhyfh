package com.xiaomi.vlive.ui.controller;

import C.o;
import D0.i;
import L.C0006g;
import U.t;
import U.v;
import Y.AbstractComponentCallbacksC0051x;
import Y.C0045q;
import Y.M;
import android.content.Intent;
import android.graphics.Color;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.A;
import androidx.lifecycle.B;
import androidx.lifecycle.T;
import androidx.lifecycle.V;
import c0.e;
import com.kusu.loadingbutton.LoadingButton;
import com.xiaomi.vlive.App;
import com.xiaomi.vlive.ui.controller.ControllerFragment;
import com.xver.app.R;
import e1.a;
import f1.d;
import f1.h;
import f1.j;
import f1.k;
import f1.l;
import g.AbstractActivityC0141i;
import java.nio.ByteBuffer;
import l.AbstractC0266z;
import q1.b;

/* JADX INFO: loaded from: classes.dex */
public class ControllerFragment extends AbstractComponentCallbacksC0051x {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public a f2123W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public App f2124X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public AbstractActivityC0141i f2125Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public C0045q f2126Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public C0045q f2127a0;
    public CameraDevice b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public CameraCaptureSession f2128c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public CameraManager f2129d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Handler f2130e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public HandlerThread f2131f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f2132g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public d f2133h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public C0045q f2134i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public MediaProjectionManager f2135j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public MediaProjection f2136k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public VirtualDisplay f2137l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public ImageReader f2138m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Handler f2139n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f2140o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f2141p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f2142q0;
    public int r0 = 160;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f2143s0 = 160;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f2144t0 = 0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f2145u0 = 0;
    public Handler v0 = null;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public i f2146w0 = null;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final k f2147x0 = new k(this);

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final C0045q f2148y0 = F(new M(3), new f1.a(this, 0));

    public static int L(Image image, int i, int i2) {
        int width = image.getWidth();
        int height = image.getHeight();
        if (i >= 0 && i < width && i2 >= 0 && i2 < height) {
            Image.Plane plane = image.getPlanes()[0];
            ByteBuffer buffer = plane.getBuffer();
            int pixelStride = (i * plane.getPixelStride()) + (plane.getRowStride() * i2);
            if (pixelStride + 4 <= buffer.capacity()) {
                byte[] bArr = new byte[4];
                buffer.position(pixelStride);
                buffer.get(bArr, 0, 4);
                int i3 = bArr[0] & 255;
                int i4 = bArr[1] & 255;
                int i5 = bArr[2] & 255;
                int i6 = bArr[3] & 255;
                float[] fArr = new float[3];
                Color.RGBToHSV(i3, i4, i5, fArr);
                float f2 = fArr[1];
                boolean z2 = fArr[2] > 0.7f;
                boolean z3 = f2 > 0.6f;
                if (z2 && z3) {
                    return (i3 << 16) | (i6 << 24) | (i4 << 8) | i5;
                }
            }
        }
        return 0;
    }

    public final void M() {
        t.T();
        try {
            String[] cameraIdList = this.f2129d0.getCameraIdList();
            int length = cameraIdList.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str = cameraIdList[i];
                Integer num = (Integer) this.f2129d0.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
                if (num != null && num.intValue() == 0) {
                    this.f2132g0 = str;
                    break;
                }
                i++;
            }
            if (this.f2132g0 != null) {
                if (this.f2123W.d.isAvailable()) {
                    N();
                } else {
                    this.f2123W.d.setSurfaceTextureListener(this.f2147x0);
                }
            }
        } catch (CameraAccessException e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        try {
            this.f2129d0.openCamera(this.f2132g0, new j(this), this.f2130e0);
        } catch (CameraAccessException | SecurityException e2) {
            e2.printStackTrace();
        }
    }

    @Override // Y.AbstractComponentCallbacksC0051x
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        this.f2124X = (App) G().getApplication();
        this.f2125Y = G();
        V vC = c();
        T tI = i();
        e eVarA = a();
        q1.d.e(tI, "factory");
        v vVar = new v(vC, tI, eVarA);
        b bVarA = q1.i.a(l.class);
        String strS = t.s(bVarA);
        if (strS == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        View viewInflate = layoutInflater.inflate(R.layout.fragment_controller, viewGroup, false);
        int i = R.id.auto_color;
        Switch r7 = (Switch) AbstractC0266z.i(viewInflate, R.id.auto_color);
        if (r7 != null) {
            i = R.id.auto_rotate;
            Switch r8 = (Switch) AbstractC0266z.i(viewInflate, R.id.auto_rotate);
            if (r8 != null) {
                i = R.id.camera_preview;
                Button button = (Button) AbstractC0266z.i(viewInflate, R.id.camera_preview);
                if (button != null) {
                    i = R.id.cameraTextureView;
                    TextureView textureView = (TextureView) AbstractC0266z.i(viewInflate, R.id.cameraTextureView);
                    if (textureView != null) {
                        i = R.id.controls;
                        LinearLayout linearLayout = (LinearLayout) AbstractC0266z.i(viewInflate, R.id.controls);
                        if (linearLayout != null) {
                            i = R.id.controls1;
                            if (((LinearLayout) AbstractC0266z.i(viewInflate, R.id.controls1)) != null) {
                                i = R.id.expiration_time;
                                if (((TextView) AbstractC0266z.i(viewInflate, R.id.expiration_time)) != null) {
                                    i = R.id.file_type_mp4;
                                    RadioButton radioButton = (RadioButton) AbstractC0266z.i(viewInflate, R.id.file_type_mp4);
                                    if (radioButton != null) {
                                        i = R.id.file_type_rtmp;
                                        RadioButton radioButton2 = (RadioButton) AbstractC0266z.i(viewInflate, R.id.file_type_rtmp);
                                        if (radioButton2 != null) {
                                            i = R.id.filetypetxt;
                                            TextView textView = (TextView) AbstractC0266z.i(viewInflate, R.id.filetypetxt);
                                            if (textView != null) {
                                                i = R.id.logmsg;
                                                TextView textView2 = (TextView) AbstractC0266z.i(viewInflate, R.id.logmsg);
                                                if (textView2 != null) {
                                                    i = R.id.play_loop;
                                                    Switch r16 = (Switch) AbstractC0266z.i(viewInflate, R.id.play_loop);
                                                    if (r16 != null) {
                                                        i = R.id.playfile;
                                                        EditText editText = (EditText) AbstractC0266z.i(viewInflate, R.id.playfile);
                                                        if (editText != null) {
                                                            i = R.id.preview_overlay;
                                                            FrameLayout frameLayout = (FrameLayout) AbstractC0266z.i(viewInflate, R.id.preview_overlay);
                                                            if (frameLayout != null) {
                                                                i = R.id.radioGroup_file_type;
                                                                RadioGroup radioGroup = (RadioGroup) AbstractC0266z.i(viewInflate, R.id.radioGroup_file_type);
                                                                if (radioGroup != null) {
                                                                    i = R.id.seekBar;
                                                                    SeekBar seekBar = (SeekBar) AbstractC0266z.i(viewInflate, R.id.seekBar);
                                                                    if (seekBar != null) {
                                                                        i = R.id.seekBar2;
                                                                        SeekBar seekBar2 = (SeekBar) AbstractC0266z.i(viewInflate, R.id.seekBar2);
                                                                        if (seekBar2 != null) {
                                                                            i = R.id.seekBar3;
                                                                            SeekBar seekBar3 = (SeekBar) AbstractC0266z.i(viewInflate, R.id.seekBar3);
                                                                            if (seekBar3 != null) {
                                                                                i = R.id.seekBar4;
                                                                                SeekBar seekBar4 = (SeekBar) AbstractC0266z.i(viewInflate, R.id.seekBar4);
                                                                                if (seekBar4 != null) {
                                                                                    i = R.id.selectsave;
                                                                                    LoadingButton loadingButton = (LoadingButton) AbstractC0266z.i(viewInflate, R.id.selectsave);
                                                                                    if (loadingButton != null) {
                                                                                        i = R.id.ssmode;
                                                                                        RadioGroup radioGroup2 = (RadioGroup) AbstractC0266z.i(viewInflate, R.id.ssmode);
                                                                                        if (radioGroup2 != null) {
                                                                                            i = R.id.ssmode1;
                                                                                            RadioButton radioButton3 = (RadioButton) AbstractC0266z.i(viewInflate, R.id.ssmode1);
                                                                                            if (radioButton3 != null) {
                                                                                                RadioButton radioButton4 = (RadioButton) AbstractC0266z.i(viewInflate, R.id.ssmode2);
                                                                                                if (radioButton4 != null) {
                                                                                                    int i2 = R.id.start_hook;
                                                                                                    LoadingButton loadingButton2 = (LoadingButton) AbstractC0266z.i(viewInflate, R.id.start_hook);
                                                                                                    if (loadingButton2 != null) {
                                                                                                        i2 = R.id.switchfloatingwindow;
                                                                                                        Switch r29 = (Switch) AbstractC0266z.i(viewInflate, R.id.switchfloatingwindow);
                                                                                                        if (r29 != null) {
                                                                                                            i2 = R.id.test_color;
                                                                                                            Button button2 = (Button) AbstractC0266z.i(viewInflate, R.id.test_color);
                                                                                                            if (button2 != null) {
                                                                                                                i2 = R.id.valueText;
                                                                                                                TextView textView3 = (TextView) AbstractC0266z.i(viewInflate, R.id.valueText);
                                                                                                                if (textView3 != null) {
                                                                                                                    i2 = R.id.valueText2;
                                                                                                                    TextView textView4 = (TextView) AbstractC0266z.i(viewInflate, R.id.valueText2);
                                                                                                                    if (textView4 != null) {
                                                                                                                        i2 = R.id.valueText3;
                                                                                                                        TextView textView5 = (TextView) AbstractC0266z.i(viewInflate, R.id.valueText3);
                                                                                                                        if (textView5 != null) {
                                                                                                                            i2 = R.id.valueText4;
                                                                                                                            TextView textView6 = (TextView) AbstractC0266z.i(viewInflate, R.id.valueText4);
                                                                                                                            if (textView6 != null) {
                                                                                                                                i2 = R.id.valueTextmode;
                                                                                                                                if (((TextView) AbstractC0266z.i(viewInflate, R.id.valueTextmode)) != null) {
                                                                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                                                                                                                    this.f2123W = new a(constraintLayout, r7, r8, button, textureView, linearLayout, radioButton, radioButton2, textView, textView2, r16, editText, frameLayout, radioGroup, seekBar, seekBar2, seekBar3, seekBar4, loadingButton, radioGroup2, radioButton3, radioButton4, loadingButton2, r29, button2, textView3, textView4, textView5, textView6);
                                                                                                                                    this.f2126Z = F(new M(2), new C0006g(3));
                                                                                                                                    F(new M(2), new f1.a(this, 3));
                                                                                                                                    this.f2127a0 = F(new M(3), new f1.a(this, 1));
                                                                                                                                    int i3 = this.f2124X.f2109a.getInt("PlayFileType", 1);
                                                                                                                                    if (i3 == 1) {
                                                                                                                                        this.f2123W.h.setText("File path:");
                                                                                                                                        this.f2123W.f2195r.setButtonText("SELECT FILE");
                                                                                                                                        String string = this.f2124X.f2109a.getString("PlayFileMp4", "");
                                                                                                                                        if (!string.isEmpty()) {
                                                                                                                                            string = "File loaded";
                                                                                                                                        }
                                                                                                                                        this.f2123W.f2188k.setText(string);
                                                                                                                                        a aVar = this.f2123W;
                                                                                                                                        aVar.f2190m.check(aVar.f2185f.getId());
                                                                                                                                    } else if (i3 == 2) {
                                                                                                                                        this.f2123W.h.setText("RTMP URL:");
                                                                                                                                        this.f2123W.f2195r.setButtonText("Save");
                                                                                                                                        this.f2123W.f2188k.setText(this.f2124X.f2109a.getString("PlayRtmpUrl", "rtmp://"));
                                                                                                                                        a aVar2 = this.f2123W;
                                                                                                                                        aVar2.f2190m.check(aVar2.f2186g.getId());
                                                                                                                                    }
                                                                                                                                    final int i4 = 0;
                                                                                                                                    this.f2123W.f2190m.setOnCheckedChangeListener(new f1.b(i4, this));
                                                                                                                                    this.f2123W.f2195r.setOnClickListener(new View.OnClickListener(this) { // from class: f1.c

                                                                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                                                                        public final /* synthetic */ ControllerFragment f2366b;

                                                                                                                                        {
                                                                                                                                            this.f2366b = this;
                                                                                                                                        }

                                                                                                                                        @Override // android.view.View.OnClickListener
                                                                                                                                        public final void onClick(View view) {
                                                                                                                                            switch (i4) {
                                                                                                                                                case 0:
                                                                                                                                                    ControllerFragment controllerFragment = this.f2366b;
                                                                                                                                                    if (!controllerFragment.f2123W.f2195r.getButtonText().equals("Save")) {
                                                                                                                                                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                                                                                                                                                        intent.setType("*/*");
                                                                                                                                                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"video/*", "image/*"});
                                                                                                                                                        intent.addCategory("android.intent.category.OPENABLE");
                                                                                                                                                        controllerFragment.f2127a0.a(intent);
                                                                                                                                                    } else {
                                                                                                                                                        String strTrim = controllerFragment.f2123W.f2188k.getText().toString().trim();
                                                                                                                                                        controllerFragment.f2124X.f2109a.edit().putString("PlayRtmpUrl", strTrim).apply();
                                                                                                                                                        Object obj = controllerFragment.f2124X.f2113f.f1531e;
                                                                                                                                                        if (obj == A.f1527j) {
                                                                                                                                                            obj = null;
                                                                                                                                                        }
                                                                                                                                                        if (((Integer) obj).intValue() != 1) {
                                                                                                                                                            t.g("Saved");
                                                                                                                                                        } else {
                                                                                                                                                            controllerFragment.f2123W.f2195r.setEnabled(false);
                                                                                                                                                            controllerFragment.f2123W.f2195r.e();
                                                                                                                                                            new Thread(new o(controllerFragment, 1, strTrim)).start();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 1:
                                                                                                                                                    ControllerFragment controllerFragment2 = this.f2366b;
                                                                                                                                                    Object obj2 = controllerFragment2.f2124X.f2113f.f1531e;
                                                                                                                                                    if (obj2 == A.f1527j) {
                                                                                                                                                        obj2 = null;
                                                                                                                                                    }
                                                                                                                                                    if (((Integer) obj2).intValue() == 0) {
                                                                                                                                                        App app = controllerFragment2.f2124X;
                                                                                                                                                        if (!(app.f2109a.getInt("PlayFileType", 1) == 1 ? app.f2109a.getString("PlayFileMp4", "") : app.f2109a.getString("PlayRtmpUrl", "rtmp://")).isEmpty()) {
                                                                                                                                                            controllerFragment2.f2123W.f2199v.setEnabled(false);
                                                                                                                                                            controllerFragment2.f2123W.f2199v.e();
                                                                                                                                                            new Thread(new F0.b(14, controllerFragment2)).start();
                                                                                                                                                        } else {
                                                                                                                                                            t.g("Select a file or RTMP");
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        try {
                                                                                                                                                            ((d1.f) t.E()).k();
                                                                                                                                                        } catch (RemoteException | Exception unused) {
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 2:
                                                                                                                                                    ControllerFragment controllerFragment3 = this.f2366b;
                                                                                                                                                    controllerFragment3.f2123W.f2189l.setVisibility(0);
                                                                                                                                                    HandlerThread handlerThread = new HandlerThread("CameraBackground");
                                                                                                                                                    controllerFragment3.f2131f0 = handlerThread;
                                                                                                                                                    handlerThread.start();
                                                                                                                                                    controllerFragment3.f2130e0 = new Handler(controllerFragment3.f2131f0.getLooper());
                                                                                                                                                    if (Z0.i.j(controllerFragment3.H(), "android.permission.CAMERA") == 0) {
                                                                                                                                                        controllerFragment3.M();
                                                                                                                                                    } else {
                                                                                                                                                        controllerFragment3.f2126Z.a("android.permission.CAMERA");
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 3:
                                                                                                                                                    ControllerFragment controllerFragment4 = this.f2366b;
                                                                                                                                                    CameraCaptureSession cameraCaptureSession = controllerFragment4.f2128c0;
                                                                                                                                                    if (cameraCaptureSession != null) {
                                                                                                                                                        cameraCaptureSession.close();
                                                                                                                                                        controllerFragment4.f2128c0 = null;
                                                                                                                                                    }
                                                                                                                                                    CameraDevice cameraDevice = controllerFragment4.b0;
                                                                                                                                                    if (cameraDevice != null) {
                                                                                                                                                        cameraDevice.close();
                                                                                                                                                        controllerFragment4.b0 = null;
                                                                                                                                                    }
                                                                                                                                                    HandlerThread handlerThread2 = controllerFragment4.f2131f0;
                                                                                                                                                    if (handlerThread2 != null) {
                                                                                                                                                        handlerThread2.quitSafely();
                                                                                                                                                        try {
                                                                                                                                                            controllerFragment4.f2131f0.join();
                                                                                                                                                            controllerFragment4.f2131f0 = null;
                                                                                                                                                            controllerFragment4.f2130e0 = null;
                                                                                                                                                        } catch (InterruptedException e2) {
                                                                                                                                                            e2.printStackTrace();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    controllerFragment4.f2123W.f2189l.setVisibility(8);
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    ControllerFragment controllerFragment5 = this.f2366b;
                                                                                                                                                    if (controllerFragment5.v0 == null) {
                                                                                                                                                        t.g("Start");
                                                                                                                                                        Handler handler = new Handler(Looper.getMainLooper());
                                                                                                                                                        controllerFragment5.v0 = handler;
                                                                                                                                                        D0.i iVar = new D0.i(10, controllerFragment5);
                                                                                                                                                        controllerFragment5.f2146w0 = iVar;
                                                                                                                                                        handler.post(iVar);
                                                                                                                                                    } else if (controllerFragment5.f2146w0 != null) {
                                                                                                                                                        t.g("Stop");
                                                                                                                                                        controllerFragment5.v0.removeCallbacks(controllerFragment5.f2146w0);
                                                                                                                                                        controllerFragment5.v0 = null;
                                                                                                                                                        controllerFragment5.f2146w0 = null;
                                                                                                                                                        if (t.Y(0).booleanValue()) {
                                                                                                                                                            controllerFragment5.f2144t0 = 0;
                                                                                                                                                        }
                                                                                                                                                        controllerFragment5.f2123W.f2189l.setBackgroundColor(-2013265920);
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    });
                                                                                                                                    final int i5 = 1;
                                                                                                                                    this.f2123W.f2199v.setOnClickListener(new View.OnClickListener(this) { // from class: f1.c

                                                                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                                                                        public final /* synthetic */ ControllerFragment f2366b;

                                                                                                                                        {
                                                                                                                                            this.f2366b = this;
                                                                                                                                        }

                                                                                                                                        @Override // android.view.View.OnClickListener
                                                                                                                                        public final void onClick(View view) {
                                                                                                                                            switch (i5) {
                                                                                                                                                case 0:
                                                                                                                                                    ControllerFragment controllerFragment = this.f2366b;
                                                                                                                                                    if (!controllerFragment.f2123W.f2195r.getButtonText().equals("Save")) {
                                                                                                                                                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                                                                                                                                                        intent.setType("*/*");
                                                                                                                                                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"video/*", "image/*"});
                                                                                                                                                        intent.addCategory("android.intent.category.OPENABLE");
                                                                                                                                                        controllerFragment.f2127a0.a(intent);
                                                                                                                                                    } else {
                                                                                                                                                        String strTrim = controllerFragment.f2123W.f2188k.getText().toString().trim();
                                                                                                                                                        controllerFragment.f2124X.f2109a.edit().putString("PlayRtmpUrl", strTrim).apply();
                                                                                                                                                        Object obj = controllerFragment.f2124X.f2113f.f1531e;
                                                                                                                                                        if (obj == A.f1527j) {
                                                                                                                                                            obj = null;
                                                                                                                                                        }
                                                                                                                                                        if (((Integer) obj).intValue() != 1) {
                                                                                                                                                            t.g("Saved");
                                                                                                                                                        } else {
                                                                                                                                                            controllerFragment.f2123W.f2195r.setEnabled(false);
                                                                                                                                                            controllerFragment.f2123W.f2195r.e();
                                                                                                                                                            new Thread(new o(controllerFragment, 1, strTrim)).start();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 1:
                                                                                                                                                    ControllerFragment controllerFragment2 = this.f2366b;
                                                                                                                                                    Object obj2 = controllerFragment2.f2124X.f2113f.f1531e;
                                                                                                                                                    if (obj2 == A.f1527j) {
                                                                                                                                                        obj2 = null;
                                                                                                                                                    }
                                                                                                                                                    if (((Integer) obj2).intValue() == 0) {
                                                                                                                                                        App app = controllerFragment2.f2124X;
                                                                                                                                                        if (!(app.f2109a.getInt("PlayFileType", 1) == 1 ? app.f2109a.getString("PlayFileMp4", "") : app.f2109a.getString("PlayRtmpUrl", "rtmp://")).isEmpty()) {
                                                                                                                                                            controllerFragment2.f2123W.f2199v.setEnabled(false);
                                                                                                                                                            controllerFragment2.f2123W.f2199v.e();
                                                                                                                                                            new Thread(new F0.b(14, controllerFragment2)).start();
                                                                                                                                                        } else {
                                                                                                                                                            t.g("Select a file or RTMP");
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        try {
                                                                                                                                                            ((d1.f) t.E()).k();
                                                                                                                                                        } catch (RemoteException | Exception unused) {
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 2:
                                                                                                                                                    ControllerFragment controllerFragment3 = this.f2366b;
                                                                                                                                                    controllerFragment3.f2123W.f2189l.setVisibility(0);
                                                                                                                                                    HandlerThread handlerThread = new HandlerThread("CameraBackground");
                                                                                                                                                    controllerFragment3.f2131f0 = handlerThread;
                                                                                                                                                    handlerThread.start();
                                                                                                                                                    controllerFragment3.f2130e0 = new Handler(controllerFragment3.f2131f0.getLooper());
                                                                                                                                                    if (Z0.i.j(controllerFragment3.H(), "android.permission.CAMERA") == 0) {
                                                                                                                                                        controllerFragment3.M();
                                                                                                                                                    } else {
                                                                                                                                                        controllerFragment3.f2126Z.a("android.permission.CAMERA");
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 3:
                                                                                                                                                    ControllerFragment controllerFragment4 = this.f2366b;
                                                                                                                                                    CameraCaptureSession cameraCaptureSession = controllerFragment4.f2128c0;
                                                                                                                                                    if (cameraCaptureSession != null) {
                                                                                                                                                        cameraCaptureSession.close();
                                                                                                                                                        controllerFragment4.f2128c0 = null;
                                                                                                                                                    }
                                                                                                                                                    CameraDevice cameraDevice = controllerFragment4.b0;
                                                                                                                                                    if (cameraDevice != null) {
                                                                                                                                                        cameraDevice.close();
                                                                                                                                                        controllerFragment4.b0 = null;
                                                                                                                                                    }
                                                                                                                                                    HandlerThread handlerThread2 = controllerFragment4.f2131f0;
                                                                                                                                                    if (handlerThread2 != null) {
                                                                                                                                                        handlerThread2.quitSafely();
                                                                                                                                                        try {
                                                                                                                                                            controllerFragment4.f2131f0.join();
                                                                                                                                                            controllerFragment4.f2131f0 = null;
                                                                                                                                                            controllerFragment4.f2130e0 = null;
                                                                                                                                                        } catch (InterruptedException e2) {
                                                                                                                                                            e2.printStackTrace();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    controllerFragment4.f2123W.f2189l.setVisibility(8);
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    ControllerFragment controllerFragment5 = this.f2366b;
                                                                                                                                                    if (controllerFragment5.v0 == null) {
                                                                                                                                                        t.g("Start");
                                                                                                                                                        Handler handler = new Handler(Looper.getMainLooper());
                                                                                                                                                        controllerFragment5.v0 = handler;
                                                                                                                                                        D0.i iVar = new D0.i(10, controllerFragment5);
                                                                                                                                                        controllerFragment5.f2146w0 = iVar;
                                                                                                                                                        handler.post(iVar);
                                                                                                                                                    } else if (controllerFragment5.f2146w0 != null) {
                                                                                                                                                        t.g("Stop");
                                                                                                                                                        controllerFragment5.v0.removeCallbacks(controllerFragment5.f2146w0);
                                                                                                                                                        controllerFragment5.v0 = null;
                                                                                                                                                        controllerFragment5.f2146w0 = null;
                                                                                                                                                        if (t.Y(0).booleanValue()) {
                                                                                                                                                            controllerFragment5.f2144t0 = 0;
                                                                                                                                                        }
                                                                                                                                                        controllerFragment5.f2123W.f2189l.setBackgroundColor(-2013265920);
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    });
                                                                                                                                    this.f2123W.f2182b.setChecked(this.f2124X.f2109a.getBoolean("PlayAutoRotate", false));
                                                                                                                                    this.f2123W.f2187j.setChecked(this.f2124X.c());
                                                                                                                                    d dVar = new d(0, this);
                                                                                                                                    this.f2133h0 = dVar;
                                                                                                                                    this.f2123W.f2200w.setOnCheckedChangeListener(dVar);
                                                                                                                                    this.f2123W.f2182b.setOnCheckedChangeListener(new d(1, this));
                                                                                                                                    this.f2123W.f2187j.setOnCheckedChangeListener(new d(2, this));
                                                                                                                                    this.f2134i0 = F(new M(3), new f1.a(this, 2));
                                                                                                                                    this.f2123W.f2181a.setOnCheckedChangeListener(new d(3, this));
                                                                                                                                    this.f2129d0 = (CameraManager) this.f2125Y.getSystemService("camera");
                                                                                                                                    final int i6 = 2;
                                                                                                                                    this.f2123W.f2183c.setOnClickListener(new View.OnClickListener(this) { // from class: f1.c

                                                                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                                                                        public final /* synthetic */ ControllerFragment f2366b;

                                                                                                                                        {
                                                                                                                                            this.f2366b = this;
                                                                                                                                        }

                                                                                                                                        @Override // android.view.View.OnClickListener
                                                                                                                                        public final void onClick(View view) {
                                                                                                                                            switch (i6) {
                                                                                                                                                case 0:
                                                                                                                                                    ControllerFragment controllerFragment = this.f2366b;
                                                                                                                                                    if (!controllerFragment.f2123W.f2195r.getButtonText().equals("Save")) {
                                                                                                                                                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                                                                                                                                                        intent.setType("*/*");
                                                                                                                                                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"video/*", "image/*"});
                                                                                                                                                        intent.addCategory("android.intent.category.OPENABLE");
                                                                                                                                                        controllerFragment.f2127a0.a(intent);
                                                                                                                                                    } else {
                                                                                                                                                        String strTrim = controllerFragment.f2123W.f2188k.getText().toString().trim();
                                                                                                                                                        controllerFragment.f2124X.f2109a.edit().putString("PlayRtmpUrl", strTrim).apply();
                                                                                                                                                        Object obj = controllerFragment.f2124X.f2113f.f1531e;
                                                                                                                                                        if (obj == A.f1527j) {
                                                                                                                                                            obj = null;
                                                                                                                                                        }
                                                                                                                                                        if (((Integer) obj).intValue() != 1) {
                                                                                                                                                            t.g("Saved");
                                                                                                                                                        } else {
                                                                                                                                                            controllerFragment.f2123W.f2195r.setEnabled(false);
                                                                                                                                                            controllerFragment.f2123W.f2195r.e();
                                                                                                                                                            new Thread(new o(controllerFragment, 1, strTrim)).start();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 1:
                                                                                                                                                    ControllerFragment controllerFragment2 = this.f2366b;
                                                                                                                                                    Object obj2 = controllerFragment2.f2124X.f2113f.f1531e;
                                                                                                                                                    if (obj2 == A.f1527j) {
                                                                                                                                                        obj2 = null;
                                                                                                                                                    }
                                                                                                                                                    if (((Integer) obj2).intValue() == 0) {
                                                                                                                                                        App app = controllerFragment2.f2124X;
                                                                                                                                                        if (!(app.f2109a.getInt("PlayFileType", 1) == 1 ? app.f2109a.getString("PlayFileMp4", "") : app.f2109a.getString("PlayRtmpUrl", "rtmp://")).isEmpty()) {
                                                                                                                                                            controllerFragment2.f2123W.f2199v.setEnabled(false);
                                                                                                                                                            controllerFragment2.f2123W.f2199v.e();
                                                                                                                                                            new Thread(new F0.b(14, controllerFragment2)).start();
                                                                                                                                                        } else {
                                                                                                                                                            t.g("Select a file or RTMP");
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        try {
                                                                                                                                                            ((d1.f) t.E()).k();
                                                                                                                                                        } catch (RemoteException | Exception unused) {
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 2:
                                                                                                                                                    ControllerFragment controllerFragment3 = this.f2366b;
                                                                                                                                                    controllerFragment3.f2123W.f2189l.setVisibility(0);
                                                                                                                                                    HandlerThread handlerThread = new HandlerThread("CameraBackground");
                                                                                                                                                    controllerFragment3.f2131f0 = handlerThread;
                                                                                                                                                    handlerThread.start();
                                                                                                                                                    controllerFragment3.f2130e0 = new Handler(controllerFragment3.f2131f0.getLooper());
                                                                                                                                                    if (Z0.i.j(controllerFragment3.H(), "android.permission.CAMERA") == 0) {
                                                                                                                                                        controllerFragment3.M();
                                                                                                                                                    } else {
                                                                                                                                                        controllerFragment3.f2126Z.a("android.permission.CAMERA");
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 3:
                                                                                                                                                    ControllerFragment controllerFragment4 = this.f2366b;
                                                                                                                                                    CameraCaptureSession cameraCaptureSession = controllerFragment4.f2128c0;
                                                                                                                                                    if (cameraCaptureSession != null) {
                                                                                                                                                        cameraCaptureSession.close();
                                                                                                                                                        controllerFragment4.f2128c0 = null;
                                                                                                                                                    }
                                                                                                                                                    CameraDevice cameraDevice = controllerFragment4.b0;
                                                                                                                                                    if (cameraDevice != null) {
                                                                                                                                                        cameraDevice.close();
                                                                                                                                                        controllerFragment4.b0 = null;
                                                                                                                                                    }
                                                                                                                                                    HandlerThread handlerThread2 = controllerFragment4.f2131f0;
                                                                                                                                                    if (handlerThread2 != null) {
                                                                                                                                                        handlerThread2.quitSafely();
                                                                                                                                                        try {
                                                                                                                                                            controllerFragment4.f2131f0.join();
                                                                                                                                                            controllerFragment4.f2131f0 = null;
                                                                                                                                                            controllerFragment4.f2130e0 = null;
                                                                                                                                                        } catch (InterruptedException e2) {
                                                                                                                                                            e2.printStackTrace();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    controllerFragment4.f2123W.f2189l.setVisibility(8);
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    ControllerFragment controllerFragment5 = this.f2366b;
                                                                                                                                                    if (controllerFragment5.v0 == null) {
                                                                                                                                                        t.g("Start");
                                                                                                                                                        Handler handler = new Handler(Looper.getMainLooper());
                                                                                                                                                        controllerFragment5.v0 = handler;
                                                                                                                                                        D0.i iVar = new D0.i(10, controllerFragment5);
                                                                                                                                                        controllerFragment5.f2146w0 = iVar;
                                                                                                                                                        handler.post(iVar);
                                                                                                                                                    } else if (controllerFragment5.f2146w0 != null) {
                                                                                                                                                        t.g("Stop");
                                                                                                                                                        controllerFragment5.v0.removeCallbacks(controllerFragment5.f2146w0);
                                                                                                                                                        controllerFragment5.v0 = null;
                                                                                                                                                        controllerFragment5.f2146w0 = null;
                                                                                                                                                        if (t.Y(0).booleanValue()) {
                                                                                                                                                            controllerFragment5.f2144t0 = 0;
                                                                                                                                                        }
                                                                                                                                                        controllerFragment5.f2123W.f2189l.setBackgroundColor(-2013265920);
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    });
                                                                                                                                    final int i7 = 3;
                                                                                                                                    this.f2123W.f2189l.setOnClickListener(new View.OnClickListener(this) { // from class: f1.c

                                                                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                                                                        public final /* synthetic */ ControllerFragment f2366b;

                                                                                                                                        {
                                                                                                                                            this.f2366b = this;
                                                                                                                                        }

                                                                                                                                        @Override // android.view.View.OnClickListener
                                                                                                                                        public final void onClick(View view) {
                                                                                                                                            switch (i7) {
                                                                                                                                                case 0:
                                                                                                                                                    ControllerFragment controllerFragment = this.f2366b;
                                                                                                                                                    if (!controllerFragment.f2123W.f2195r.getButtonText().equals("Save")) {
                                                                                                                                                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                                                                                                                                                        intent.setType("*/*");
                                                                                                                                                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"video/*", "image/*"});
                                                                                                                                                        intent.addCategory("android.intent.category.OPENABLE");
                                                                                                                                                        controllerFragment.f2127a0.a(intent);
                                                                                                                                                    } else {
                                                                                                                                                        String strTrim = controllerFragment.f2123W.f2188k.getText().toString().trim();
                                                                                                                                                        controllerFragment.f2124X.f2109a.edit().putString("PlayRtmpUrl", strTrim).apply();
                                                                                                                                                        Object obj = controllerFragment.f2124X.f2113f.f1531e;
                                                                                                                                                        if (obj == A.f1527j) {
                                                                                                                                                            obj = null;
                                                                                                                                                        }
                                                                                                                                                        if (((Integer) obj).intValue() != 1) {
                                                                                                                                                            t.g("Saved");
                                                                                                                                                        } else {
                                                                                                                                                            controllerFragment.f2123W.f2195r.setEnabled(false);
                                                                                                                                                            controllerFragment.f2123W.f2195r.e();
                                                                                                                                                            new Thread(new o(controllerFragment, 1, strTrim)).start();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 1:
                                                                                                                                                    ControllerFragment controllerFragment2 = this.f2366b;
                                                                                                                                                    Object obj2 = controllerFragment2.f2124X.f2113f.f1531e;
                                                                                                                                                    if (obj2 == A.f1527j) {
                                                                                                                                                        obj2 = null;
                                                                                                                                                    }
                                                                                                                                                    if (((Integer) obj2).intValue() == 0) {
                                                                                                                                                        App app = controllerFragment2.f2124X;
                                                                                                                                                        if (!(app.f2109a.getInt("PlayFileType", 1) == 1 ? app.f2109a.getString("PlayFileMp4", "") : app.f2109a.getString("PlayRtmpUrl", "rtmp://")).isEmpty()) {
                                                                                                                                                            controllerFragment2.f2123W.f2199v.setEnabled(false);
                                                                                                                                                            controllerFragment2.f2123W.f2199v.e();
                                                                                                                                                            new Thread(new F0.b(14, controllerFragment2)).start();
                                                                                                                                                        } else {
                                                                                                                                                            t.g("Select a file or RTMP");
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        try {
                                                                                                                                                            ((d1.f) t.E()).k();
                                                                                                                                                        } catch (RemoteException | Exception unused) {
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 2:
                                                                                                                                                    ControllerFragment controllerFragment3 = this.f2366b;
                                                                                                                                                    controllerFragment3.f2123W.f2189l.setVisibility(0);
                                                                                                                                                    HandlerThread handlerThread = new HandlerThread("CameraBackground");
                                                                                                                                                    controllerFragment3.f2131f0 = handlerThread;
                                                                                                                                                    handlerThread.start();
                                                                                                                                                    controllerFragment3.f2130e0 = new Handler(controllerFragment3.f2131f0.getLooper());
                                                                                                                                                    if (Z0.i.j(controllerFragment3.H(), "android.permission.CAMERA") == 0) {
                                                                                                                                                        controllerFragment3.M();
                                                                                                                                                    } else {
                                                                                                                                                        controllerFragment3.f2126Z.a("android.permission.CAMERA");
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 3:
                                                                                                                                                    ControllerFragment controllerFragment4 = this.f2366b;
                                                                                                                                                    CameraCaptureSession cameraCaptureSession = controllerFragment4.f2128c0;
                                                                                                                                                    if (cameraCaptureSession != null) {
                                                                                                                                                        cameraCaptureSession.close();
                                                                                                                                                        controllerFragment4.f2128c0 = null;
                                                                                                                                                    }
                                                                                                                                                    CameraDevice cameraDevice = controllerFragment4.b0;
                                                                                                                                                    if (cameraDevice != null) {
                                                                                                                                                        cameraDevice.close();
                                                                                                                                                        controllerFragment4.b0 = null;
                                                                                                                                                    }
                                                                                                                                                    HandlerThread handlerThread2 = controllerFragment4.f2131f0;
                                                                                                                                                    if (handlerThread2 != null) {
                                                                                                                                                        handlerThread2.quitSafely();
                                                                                                                                                        try {
                                                                                                                                                            controllerFragment4.f2131f0.join();
                                                                                                                                                            controllerFragment4.f2131f0 = null;
                                                                                                                                                            controllerFragment4.f2130e0 = null;
                                                                                                                                                        } catch (InterruptedException e2) {
                                                                                                                                                            e2.printStackTrace();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    controllerFragment4.f2123W.f2189l.setVisibility(8);
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    ControllerFragment controllerFragment5 = this.f2366b;
                                                                                                                                                    if (controllerFragment5.v0 == null) {
                                                                                                                                                        t.g("Start");
                                                                                                                                                        Handler handler = new Handler(Looper.getMainLooper());
                                                                                                                                                        controllerFragment5.v0 = handler;
                                                                                                                                                        D0.i iVar = new D0.i(10, controllerFragment5);
                                                                                                                                                        controllerFragment5.f2146w0 = iVar;
                                                                                                                                                        handler.post(iVar);
                                                                                                                                                    } else if (controllerFragment5.f2146w0 != null) {
                                                                                                                                                        t.g("Stop");
                                                                                                                                                        controllerFragment5.v0.removeCallbacks(controllerFragment5.f2146w0);
                                                                                                                                                        controllerFragment5.v0 = null;
                                                                                                                                                        controllerFragment5.f2146w0 = null;
                                                                                                                                                        if (t.Y(0).booleanValue()) {
                                                                                                                                                            controllerFragment5.f2144t0 = 0;
                                                                                                                                                        }
                                                                                                                                                        controllerFragment5.f2123W.f2189l.setBackgroundColor(-2013265920);
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    });
                                                                                                                                    final int i8 = 0;
                                                                                                                                    this.f2124X.f2114g.d(this, new B(this) { // from class: f1.g

                                                                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                                                                        public final /* synthetic */ ControllerFragment f2373b;

                                                                                                                                        {
                                                                                                                                            this.f2373b = this;
                                                                                                                                        }

                                                                                                                                        @Override // androidx.lifecycle.B
                                                                                                                                        public final void a(Object obj) {
                                                                                                                                            switch (i8) {
                                                                                                                                                case 0:
                                                                                                                                                    this.f2373b.f2123W.i.setText((String) obj);
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    ControllerFragment controllerFragment = this.f2373b;
                                                                                                                                                    controllerFragment.getClass();
                                                                                                                                                    if (((Integer) obj).intValue() != 0) {
                                                                                                                                                        controllerFragment.f2123W.f2199v.setTextColor(-16711936);
                                                                                                                                                        controllerFragment.f2123W.f2199v.setButtonText("Restore camera");
                                                                                                                                                        controllerFragment.f2123W.f2184e.setVisibility(0);
                                                                                                                                                    } else {
                                                                                                                                                        controllerFragment.f2123W.f2199v.setTextColor(-12954280);
                                                                                                                                                        controllerFragment.f2123W.f2199v.setButtonText("REPLACE CAMERA");
                                                                                                                                                        controllerFragment.f2123W.f2184e.setVisibility(8);
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    });
                                                                                                                                    final int i9 = 1;
                                                                                                                                    this.f2124X.f2113f.d(this, new B(this) { // from class: f1.g

                                                                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                                                                        public final /* synthetic */ ControllerFragment f2373b;

                                                                                                                                        {
                                                                                                                                            this.f2373b = this;
                                                                                                                                        }

                                                                                                                                        @Override // androidx.lifecycle.B
                                                                                                                                        public final void a(Object obj) {
                                                                                                                                            switch (i9) {
                                                                                                                                                case 0:
                                                                                                                                                    this.f2373b.f2123W.i.setText((String) obj);
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    ControllerFragment controllerFragment = this.f2373b;
                                                                                                                                                    controllerFragment.getClass();
                                                                                                                                                    if (((Integer) obj).intValue() != 0) {
                                                                                                                                                        controllerFragment.f2123W.f2199v.setTextColor(-16711936);
                                                                                                                                                        controllerFragment.f2123W.f2199v.setButtonText("Restore camera");
                                                                                                                                                        controllerFragment.f2123W.f2184e.setVisibility(0);
                                                                                                                                                    } else {
                                                                                                                                                        controllerFragment.f2123W.f2199v.setTextColor(-12954280);
                                                                                                                                                        controllerFragment.f2123W.f2199v.setButtonText("REPLACE CAMERA");
                                                                                                                                                        controllerFragment.f2123W.f2184e.setVisibility(8);
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    });
                                                                                                                                    final int i10 = 3;
                                                                                                                                    this.f2123W.f2201x.setOnClickListener(new View.OnClickListener(this) { // from class: f1.c

                                                                                                                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                                                                        public final /* synthetic */ ControllerFragment f2366b;

                                                                                                                                        {
                                                                                                                                            this.f2366b = this;
                                                                                                                                        }

                                                                                                                                        @Override // android.view.View.OnClickListener
                                                                                                                                        public final void onClick(View view) {
                                                                                                                                            switch (i10) {
                                                                                                                                                case 0:
                                                                                                                                                    ControllerFragment controllerFragment = this.f2366b;
                                                                                                                                                    if (!controllerFragment.f2123W.f2195r.getButtonText().equals("Save")) {
                                                                                                                                                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                                                                                                                                                        intent.setType("*/*");
                                                                                                                                                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"video/*", "image/*"});
                                                                                                                                                        intent.addCategory("android.intent.category.OPENABLE");
                                                                                                                                                        controllerFragment.f2127a0.a(intent);
                                                                                                                                                    } else {
                                                                                                                                                        String strTrim = controllerFragment.f2123W.f2188k.getText().toString().trim();
                                                                                                                                                        controllerFragment.f2124X.f2109a.edit().putString("PlayRtmpUrl", strTrim).apply();
                                                                                                                                                        Object obj = controllerFragment.f2124X.f2113f.f1531e;
                                                                                                                                                        if (obj == A.f1527j) {
                                                                                                                                                            obj = null;
                                                                                                                                                        }
                                                                                                                                                        if (((Integer) obj).intValue() != 1) {
                                                                                                                                                            t.g("Saved");
                                                                                                                                                        } else {
                                                                                                                                                            controllerFragment.f2123W.f2195r.setEnabled(false);
                                                                                                                                                            controllerFragment.f2123W.f2195r.e();
                                                                                                                                                            new Thread(new o(controllerFragment, 1, strTrim)).start();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 1:
                                                                                                                                                    ControllerFragment controllerFragment2 = this.f2366b;
                                                                                                                                                    Object obj2 = controllerFragment2.f2124X.f2113f.f1531e;
                                                                                                                                                    if (obj2 == A.f1527j) {
                                                                                                                                                        obj2 = null;
                                                                                                                                                    }
                                                                                                                                                    if (((Integer) obj2).intValue() == 0) {
                                                                                                                                                        App app = controllerFragment2.f2124X;
                                                                                                                                                        if (!(app.f2109a.getInt("PlayFileType", 1) == 1 ? app.f2109a.getString("PlayFileMp4", "") : app.f2109a.getString("PlayRtmpUrl", "rtmp://")).isEmpty()) {
                                                                                                                                                            controllerFragment2.f2123W.f2199v.setEnabled(false);
                                                                                                                                                            controllerFragment2.f2123W.f2199v.e();
                                                                                                                                                            new Thread(new F0.b(14, controllerFragment2)).start();
                                                                                                                                                        } else {
                                                                                                                                                            t.g("Select a file or RTMP");
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        try {
                                                                                                                                                            ((d1.f) t.E()).k();
                                                                                                                                                        } catch (RemoteException | Exception unused) {
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 2:
                                                                                                                                                    ControllerFragment controllerFragment3 = this.f2366b;
                                                                                                                                                    controllerFragment3.f2123W.f2189l.setVisibility(0);
                                                                                                                                                    HandlerThread handlerThread = new HandlerThread("CameraBackground");
                                                                                                                                                    controllerFragment3.f2131f0 = handlerThread;
                                                                                                                                                    handlerThread.start();
                                                                                                                                                    controllerFragment3.f2130e0 = new Handler(controllerFragment3.f2131f0.getLooper());
                                                                                                                                                    if (Z0.i.j(controllerFragment3.H(), "android.permission.CAMERA") == 0) {
                                                                                                                                                        controllerFragment3.M();
                                                                                                                                                    } else {
                                                                                                                                                        controllerFragment3.f2126Z.a("android.permission.CAMERA");
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 3:
                                                                                                                                                    ControllerFragment controllerFragment4 = this.f2366b;
                                                                                                                                                    CameraCaptureSession cameraCaptureSession = controllerFragment4.f2128c0;
                                                                                                                                                    if (cameraCaptureSession != null) {
                                                                                                                                                        cameraCaptureSession.close();
                                                                                                                                                        controllerFragment4.f2128c0 = null;
                                                                                                                                                    }
                                                                                                                                                    CameraDevice cameraDevice = controllerFragment4.b0;
                                                                                                                                                    if (cameraDevice != null) {
                                                                                                                                                        cameraDevice.close();
                                                                                                                                                        controllerFragment4.b0 = null;
                                                                                                                                                    }
                                                                                                                                                    HandlerThread handlerThread2 = controllerFragment4.f2131f0;
                                                                                                                                                    if (handlerThread2 != null) {
                                                                                                                                                        handlerThread2.quitSafely();
                                                                                                                                                        try {
                                                                                                                                                            controllerFragment4.f2131f0.join();
                                                                                                                                                            controllerFragment4.f2131f0 = null;
                                                                                                                                                            controllerFragment4.f2130e0 = null;
                                                                                                                                                        } catch (InterruptedException e2) {
                                                                                                                                                            e2.printStackTrace();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    controllerFragment4.f2123W.f2189l.setVisibility(8);
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    ControllerFragment controllerFragment5 = this.f2366b;
                                                                                                                                                    if (controllerFragment5.v0 == null) {
                                                                                                                                                        t.g("Start");
                                                                                                                                                        Handler handler = new Handler(Looper.getMainLooper());
                                                                                                                                                        controllerFragment5.v0 = handler;
                                                                                                                                                        D0.i iVar = new D0.i(10, controllerFragment5);
                                                                                                                                                        controllerFragment5.f2146w0 = iVar;
                                                                                                                                                        handler.post(iVar);
                                                                                                                                                    } else if (controllerFragment5.f2146w0 != null) {
                                                                                                                                                        t.g("Stop");
                                                                                                                                                        controllerFragment5.v0.removeCallbacks(controllerFragment5.f2146w0);
                                                                                                                                                        controllerFragment5.v0 = null;
                                                                                                                                                        controllerFragment5.f2146w0 = null;
                                                                                                                                                        if (t.Y(0).booleanValue()) {
                                                                                                                                                            controllerFragment5.f2144t0 = 0;
                                                                                                                                                        }
                                                                                                                                                        controllerFragment5.f2123W.f2189l.setBackgroundColor(-2013265920);
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    });
                                                                                                                                    View viewFindViewById = this.f2123W.f2189l.findViewById(R.id.close_preview);
                                                                                                                                    if (viewFindViewById != null) {
                                                                                                                                        final int i11 = 3;
                                                                                                                                        viewFindViewById.setOnClickListener(new View.OnClickListener(this) { // from class: f1.c

                                                                                                                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                                                                            public final /* synthetic */ ControllerFragment f2366b;

                                                                                                                                            {
                                                                                                                                                this.f2366b = this;
                                                                                                                                            }

                                                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                                                            public final void onClick(View view) {
                                                                                                                                                switch (i11) {
                                                                                                                                                    case 0:
                                                                                                                                                        ControllerFragment controllerFragment = this.f2366b;
                                                                                                                                                        if (!controllerFragment.f2123W.f2195r.getButtonText().equals("Save")) {
                                                                                                                                                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                                                                                                                                                            intent.setType("*/*");
                                                                                                                                                            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"video/*", "image/*"});
                                                                                                                                                            intent.addCategory("android.intent.category.OPENABLE");
                                                                                                                                                            controllerFragment.f2127a0.a(intent);
                                                                                                                                                        } else {
                                                                                                                                                            String strTrim = controllerFragment.f2123W.f2188k.getText().toString().trim();
                                                                                                                                                            controllerFragment.f2124X.f2109a.edit().putString("PlayRtmpUrl", strTrim).apply();
                                                                                                                                                            Object obj = controllerFragment.f2124X.f2113f.f1531e;
                                                                                                                                                            if (obj == A.f1527j) {
                                                                                                                                                                obj = null;
                                                                                                                                                            }
                                                                                                                                                            if (((Integer) obj).intValue() != 1) {
                                                                                                                                                                t.g("Saved");
                                                                                                                                                            } else {
                                                                                                                                                                controllerFragment.f2123W.f2195r.setEnabled(false);
                                                                                                                                                                controllerFragment.f2123W.f2195r.e();
                                                                                                                                                                new Thread(new o(controllerFragment, 1, strTrim)).start();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        break;
                                                                                                                                                    case 1:
                                                                                                                                                        ControllerFragment controllerFragment2 = this.f2366b;
                                                                                                                                                        Object obj2 = controllerFragment2.f2124X.f2113f.f1531e;
                                                                                                                                                        if (obj2 == A.f1527j) {
                                                                                                                                                            obj2 = null;
                                                                                                                                                        }
                                                                                                                                                        if (((Integer) obj2).intValue() == 0) {
                                                                                                                                                            App app = controllerFragment2.f2124X;
                                                                                                                                                            if (!(app.f2109a.getInt("PlayFileType", 1) == 1 ? app.f2109a.getString("PlayFileMp4", "") : app.f2109a.getString("PlayRtmpUrl", "rtmp://")).isEmpty()) {
                                                                                                                                                                controllerFragment2.f2123W.f2199v.setEnabled(false);
                                                                                                                                                                controllerFragment2.f2123W.f2199v.e();
                                                                                                                                                                new Thread(new F0.b(14, controllerFragment2)).start();
                                                                                                                                                            } else {
                                                                                                                                                                t.g("Select a file or RTMP");
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            try {
                                                                                                                                                                ((d1.f) t.E()).k();
                                                                                                                                                            } catch (RemoteException | Exception unused) {
                                                                                                                                                                return;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        break;
                                                                                                                                                    case 2:
                                                                                                                                                        ControllerFragment controllerFragment3 = this.f2366b;
                                                                                                                                                        controllerFragment3.f2123W.f2189l.setVisibility(0);
                                                                                                                                                        HandlerThread handlerThread = new HandlerThread("CameraBackground");
                                                                                                                                                        controllerFragment3.f2131f0 = handlerThread;
                                                                                                                                                        handlerThread.start();
                                                                                                                                                        controllerFragment3.f2130e0 = new Handler(controllerFragment3.f2131f0.getLooper());
                                                                                                                                                        if (Z0.i.j(controllerFragment3.H(), "android.permission.CAMERA") == 0) {
                                                                                                                                                            controllerFragment3.M();
                                                                                                                                                        } else {
                                                                                                                                                            controllerFragment3.f2126Z.a("android.permission.CAMERA");
                                                                                                                                                        }
                                                                                                                                                        break;
                                                                                                                                                    case 3:
                                                                                                                                                        ControllerFragment controllerFragment4 = this.f2366b;
                                                                                                                                                        CameraCaptureSession cameraCaptureSession = controllerFragment4.f2128c0;
                                                                                                                                                        if (cameraCaptureSession != null) {
                                                                                                                                                            cameraCaptureSession.close();
                                                                                                                                                            controllerFragment4.f2128c0 = null;
                                                                                                                                                        }
                                                                                                                                                        CameraDevice cameraDevice = controllerFragment4.b0;
                                                                                                                                                        if (cameraDevice != null) {
                                                                                                                                                            cameraDevice.close();
                                                                                                                                                            controllerFragment4.b0 = null;
                                                                                                                                                        }
                                                                                                                                                        HandlerThread handlerThread2 = controllerFragment4.f2131f0;
                                                                                                                                                        if (handlerThread2 != null) {
                                                                                                                                                            handlerThread2.quitSafely();
                                                                                                                                                            try {
                                                                                                                                                                controllerFragment4.f2131f0.join();
                                                                                                                                                                controllerFragment4.f2131f0 = null;
                                                                                                                                                                controllerFragment4.f2130e0 = null;
                                                                                                                                                            } catch (InterruptedException e2) {
                                                                                                                                                                e2.printStackTrace();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        controllerFragment4.f2123W.f2189l.setVisibility(8);
                                                                                                                                                        break;
                                                                                                                                                    default:
                                                                                                                                                        ControllerFragment controllerFragment5 = this.f2366b;
                                                                                                                                                        if (controllerFragment5.v0 == null) {
                                                                                                                                                            t.g("Start");
                                                                                                                                                            Handler handler = new Handler(Looper.getMainLooper());
                                                                                                                                                            controllerFragment5.v0 = handler;
                                                                                                                                                            D0.i iVar = new D0.i(10, controllerFragment5);
                                                                                                                                                            controllerFragment5.f2146w0 = iVar;
                                                                                                                                                            handler.post(iVar);
                                                                                                                                                        } else if (controllerFragment5.f2146w0 != null) {
                                                                                                                                                            t.g("Stop");
                                                                                                                                                            controllerFragment5.v0.removeCallbacks(controllerFragment5.f2146w0);
                                                                                                                                                            controllerFragment5.v0 = null;
                                                                                                                                                            controllerFragment5.f2146w0 = null;
                                                                                                                                                            if (t.Y(0).booleanValue()) {
                                                                                                                                                                controllerFragment5.f2144t0 = 0;
                                                                                                                                                            }
                                                                                                                                                            controllerFragment5.f2123W.f2189l.setBackgroundColor(-2013265920);
                                                                                                                                                        }
                                                                                                                                                        break;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        });
                                                                                                                                    }
                                                                                                                                    if (this.f2124X.f2109a.getInt("PlayAutoColor_mode", 1) == 1) {
                                                                                                                                        this.f2123W.f2196s.check(R.id.ssmode1);
                                                                                                                                    } else {
                                                                                                                                        this.f2123W.f2196s.check(R.id.ssmode2);
                                                                                                                                    }
                                                                                                                                    this.f2123W.f2196s.setOnCheckedChangeListener(new f1.b(1, this));
                                                                                                                                    this.f2123W.f2202y.setText("Brightness:" + ((int) (this.f2124X.f2109a.getFloat("AutoColor_intensity", 0.3f) * 100.0f)) + "%");
                                                                                                                                    this.f2123W.f2191n.setProgress((int) (this.f2124X.f2109a.getFloat("AutoColor_intensity", 0.3f) * 100.0f));
                                                                                                                                    this.f2123W.f2191n.setOnSeekBarChangeListener(new h(this, 0));
                                                                                                                                    this.f2123W.f2203z.setText("Diameter:" + ((int) (this.f2124X.f2109a.getFloat("AutoColor_diameter", 0.6f) * 100.0f)) + "%");
                                                                                                                                    this.f2123W.f2192o.setProgress((int) (this.f2124X.f2109a.getFloat("AutoColor_diameter", 0.6f) * 100.0f));
                                                                                                                                    this.f2123W.f2192o.setOnSeekBarChangeListener(new h(this, 1));
                                                                                                                                    this.f2123W.f2179A.setText("X:" + this.f2124X.f2109a.getFloat("AutoColor_X", 50.0f) + "%");
                                                                                                                                    this.f2123W.f2193p.setProgress((int) this.f2124X.f2109a.getFloat("AutoColor_X", 50.0f));
                                                                                                                                    this.f2123W.f2193p.setOnSeekBarChangeListener(new h(this, 2));
                                                                                                                                    this.f2123W.f2180B.setText("Y:" + this.f2124X.f2109a.getFloat("AutoColor_Y", 50.0f) + "%");
                                                                                                                                    this.f2123W.f2194q.setProgress((int) this.f2124X.f2109a.getFloat("AutoColor_Y", 50.0f));
                                                                                                                                    this.f2123W.f2194q.setOnSeekBarChangeListener(new h(this, 3));
                                                                                                                                    return constraintLayout;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    i = i2;
                                                                                                } else {
                                                                                                    i = R.id.ssmode2;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // Y.AbstractComponentCallbacksC0051x
    public final void v() {
        i iVar;
        this.f1153D = true;
        Handler handler = this.v0;
        if (handler != null && (iVar = this.f2146w0) != null) {
            handler.removeCallbacks(iVar);
            this.v0 = null;
            this.f2146w0 = null;
        }
        VirtualDisplay virtualDisplay = this.f2137l0;
        if (virtualDisplay != null) {
            virtualDisplay.release();
            this.f2137l0 = null;
        }
        MediaProjection mediaProjection = this.f2136k0;
        if (mediaProjection != null) {
            mediaProjection.stop();
            this.f2136k0 = null;
        }
        ImageReader imageReader = this.f2138m0;
        if (imageReader != null) {
            imageReader.close();
            this.f2138m0 = null;
        }
        Handler handler2 = this.f2139n0;
        if (handler2 != null) {
            handler2.getLooper().quitSafely();
            this.f2139n0 = null;
        }
        this.f2123W = null;
    }
}
