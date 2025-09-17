// File: CameraRunner.java
package com.xworkz.mobile;

import com.xworkz.camera.impl.OnePlusCameraImpl;

public class CameraRunner {
    public static void main(String[] args) {
        com.xworkz.camera.MobileCamera camera = new OnePlusCameraImpl();
        camera.takePhoto();
        camera.recordVideo();
        camera.zoomIn();
    }
}
