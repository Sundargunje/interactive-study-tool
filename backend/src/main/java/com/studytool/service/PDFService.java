package com.studytool.service;

import java.io.InputStream;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;

@Service
public class PDFService {

    private String pdfText = "";

    public PDFService() {
        try {
            InputStream is = getClass().getClassLoader()
                    .getResourceAsStream("oligopoly chapter AQA.pdf");

            if (is != null) {
                PDDocument doc = PDDocument.load(is);
                pdfText = new PDFTextStripper().getText(doc);
                doc.close();
                System.out.println("PDF LOADED SUCCESSFULLY");
            } else {
                System.out.println("PDF NOT FOUND");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getPdfText() {
        return pdfText;
    }
}
