package f1;

import U.t;
import android.content.Intent;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.Settings;
import android.widget.Toast;
import c.C0097a;
import c.InterfaceC0098b;
import com.xiaomi.vlive.App;
import com.xiaomi.vlive.license.ImageConverter;
import com.xiaomi.vlive.ui.controller.ControllerFragment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements InterfaceC0098b {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f2361f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ControllerFragment f2362g;

    public /* synthetic */ a(ControllerFragment controllerFragment, int i) {
        this.f2361f = i;
        this.f2362g = controllerFragment;
    }

    @Override // c.InterfaceC0098b
    public final void b(Object obj) {
        Intent intent;
        Intent intent2;
        switch (this.f2361f) {
            case 0:
                ControllerFragment controllerFragment = this.f2362g;
                if (!Settings.canDrawOverlays(controllerFragment.H())) {
                    t.g("No overlay permission");
                } else {
                    App.h();
                    controllerFragment.f2123W.f2200w.setChecked(true);
                    controllerFragment.f2124X.f2109a.edit().putBoolean("FloatingTool", true).apply();
                }
                break;
            case 1:
                C0097a c0097a = (C0097a) obj;
                ControllerFragment controllerFragment2 = this.f2362g;
                if (c0097a.f1713a == -1 && (intent = c0097a.f1714b) != null) {
                    String absolutePath = null;
                    try {
                        InputStream inputStreamOpenInputStream = controllerFragment2.f2125Y.getContentResolver().openInputStream(intent.getData());
                        if (inputStreamOpenInputStream != null) {
                            File file = new File(controllerFragment2.f2125Y.getCacheDir(), "play.mp4");
                            if (!file.exists() || file.delete()) {
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                byte[] bArr = new byte[8192];
                                while (true) {
                                    int i = inputStreamOpenInputStream.read(bArr);
                                    if (i != -1) {
                                        fileOutputStream.write(bArr, 0, i);
                                    } else {
                                        inputStreamOpenInputStream.close();
                                        fileOutputStream.close();
                                        absolutePath = file.getAbsolutePath();
                                        if (absolutePath != null) {
                                            try {
                                                if (ImageConverter.needsConversion(absolutePath)) {
                                                    String str = absolutePath + ".jpg";
                                                    if (ImageConverter.convertToJpeg(absolutePath, str)) {
                                                        new File(str).renameTo(new File(absolutePath));
                                                    }
                                                }
                                                break;
                                            } catch (Exception unused) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (absolutePath != null) {
                        controllerFragment2.f2123W.f2188k.setText(!absolutePath.isEmpty() ? "File loaded" : absolutePath);
                        controllerFragment2.f2124X.f2109a.edit().putInt("PlayFileType", 1).apply();
                        controllerFragment2.f2124X.f2109a.edit().putString("PlayFileMp4", absolutePath).apply();
                        if (!t.a0(absolutePath, 1).booleanValue()) {
                            t.g("File loaded");
                        } else {
                            t.g("File replaced successfully");
                        }
                    } else {
                        t.f(1, App.f2107k.getApplicationContext(), "Save error");
                    }
                    break;
                }
                break;
            case 2:
                C0097a c0097a2 = (C0097a) obj;
                final ControllerFragment controllerFragment3 = this.f2362g;
                int i2 = c0097a2.f1713a;
                if (i2 == -1 && (intent2 = c0097a2.f1714b) != null) {
                    controllerFragment3.f2136k0 = controllerFragment3.f2135j0.getMediaProjection(i2, intent2);
                    HandlerThread handlerThread = new HandlerThread("ScreenCaptureThread");
                    handlerThread.start();
                    controllerFragment3.f2139n0 = new Handler(handlerThread.getLooper());
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(controllerFragment3.f2140o0, controllerFragment3.f2141p0, 1, 2);
                    controllerFragment3.f2138m0 = imageReaderNewInstance;
                    controllerFragment3.f2137l0 = controllerFragment3.f2136k0.createVirtualDisplay("ScreenCapture", controllerFragment3.f2140o0, controllerFragment3.f2141p0, controllerFragment3.f2142q0, 16, imageReaderNewInstance.getSurface(), null, controllerFragment3.f2139n0);
                    controllerFragment3.f2138m0.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: f1.e
                        @Override // android.media.ImageReader.OnImageAvailableListener
                        public final void onImageAvailable(ImageReader imageReader) {
                            int iL;
                            ControllerFragment controllerFragment4 = controllerFragment3;
                            Image imageAcquireLatestImage = null;
                            try {
                                try {
                                    imageAcquireLatestImage = imageReader.acquireLatestImage();
                                    if (imageAcquireLatestImage != null && controllerFragment4.f2144t0 != (iL = ControllerFragment.L(imageAcquireLatestImage, controllerFragment4.r0, controllerFragment4.f2143s0)) && t.Y(iL).booleanValue()) {
                                        controllerFragment4.f2144t0 = iL;
                                    }
                                    if (imageAcquireLatestImage != null) {
                                        imageAcquireLatestImage.close();
                                    }
                                } catch (Exception e3) {
                                    e3.toString();
                                    if (imageAcquireLatestImage != null) {
                                        imageAcquireLatestImage.close();
                                    }
                                }
                            } catch (Throwable th) {
                                if (imageAcquireLatestImage != null) {
                                    imageAcquireLatestImage.close();
                                }
                                throw th;
                            }
                        }
                    }, controllerFragment3.f2139n0);
                } else {
                    Toast.makeText(controllerFragment3.H(), "No color permission", 1).show();
                }
                break;
            default:
                ControllerFragment controllerFragment4 = this.f2362g;
                controllerFragment4.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    t.g("Camera not permitted");
                } else {
                    controllerFragment4.M();
                }
                break;
        }
    }
}
