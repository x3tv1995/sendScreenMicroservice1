package com.github.x3tv1995.demo.service;

import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;
import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import com.github.kwhat.jnativehook.keyboard.NativeKeyListener;
import com.github.x3tv1995.demo.client.GptAnalysisClient;
import jakarta.annotation.PreDestroy;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Service;
import java.awt.*;
import java.awt.image.BufferedImage;


@Service
public class ScreenHotKey implements NativeKeyListener, ApplicationRunner {
    private final GptAnalysisClient gptClient;
    private final static int VC_UP = 57416;

    public ScreenHotKey(GptAnalysisClient gptClient) {
        this.gptClient = gptClient;
    }

    @Override
    public void nativeKeyPressed(NativeKeyEvent nativeEvent) {
           if (nativeEvent.getKeyCode() == VC_UP) {
                System.out.println("Ура стрелка вверх");
               try {
                   Robot robot = new Robot();
                   Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
                   BufferedImage screen = robot.createScreenCapture(screenRect);

                   gptClient.sendForAnalysis(screen);
               } catch (AWTException e) {
                   throw new RuntimeException(e);
               }

           }
    }
   @Override
    public void run(ApplicationArguments args) throws Exception {
        try {
            GlobalScreen.registerNativeHook();
            GlobalScreen.addNativeKeyListener(this);

            System.out.println("Ожидаю...");
        } catch (NativeHookException e) {
            System.err.println("Сломался: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @PreDestroy
    public void cleanup() {
        try {
            GlobalScreen.unregisterNativeHook();
        } catch (NativeHookException e) {
            System.err.println("Сломался: " + e);
        }
    }
}
