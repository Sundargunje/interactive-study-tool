package com.studytool.service;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class YouTubeService {

    private String videoText = "";

    public YouTubeService() {
        try {
            InputStream is = getClass()
                    .getClassLoader()
                    .getResourceAsStream("youtube.txt");

            if (is != null) {
                videoText = new BufferedReader(new InputStreamReader(is))
                        .lines()
                        .collect(Collectors.joining(" "));
                System.out.println("YOUTUBE TEXT LOADED SUCCESSFULLY");
            } else {
                System.out.println("YOUTUBE TEXT NOT FOUND");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getVideoText() {
        return videoText;
    }
}
