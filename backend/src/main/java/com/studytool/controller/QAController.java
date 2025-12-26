package com.studytool.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.studytool.model.QARequest;
import com.studytool.service.LLMService;
import com.studytool.service.PDFService;
import com.studytool.service.YouTubeService;

@RestController
@CrossOrigin
public class QAController {

    private final PDFService pdf;
    private final YouTubeService yt;
    private final LLMService llm;

    public QAController(PDFService pdf, YouTubeService yt, LLMService llm) {
        this.pdf = pdf;
        this.yt = yt;
        this.llm = llm;
    }

    @PostMapping("/ask-question")
    public Map<String, String> ask(@RequestBody QARequest req) throws Exception {

        String context = pdf.getPdfText() + "\n" + yt.getVideoText();
        String answer = llm.ask(context, req.question);

        return Map.of("answer", answer);
    }
}
