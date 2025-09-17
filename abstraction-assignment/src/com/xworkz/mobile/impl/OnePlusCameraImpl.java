// File: OnePlusCameraImpl.java
package com.xworkz.camera.impl;

import com.xworkz.camera.MobileCamera;

public class OnePlusCameraImpl implements MobileCamera {

    @Override
    public void takePhoto() {
        System.out.println("Taking a photo using OnePlus camera...");
    }

    @Override
    public void recordVideo() {
        System.out.println("Recording a video using OnePlus camera...");
    }

    @Override
    public void zoomIn() {
        System.out.println("Zooming in with OnePlus camera...");
    }
}
