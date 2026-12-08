package ro.uvt.info.festivalmanager.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyEmitter;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import ro.uvt.info.festivalmanager.observers.FestivalSubject;
import ro.uvt.info.festivalmanager.observers.SseObserver;

@RestController
public class FestivalsSseController {

    private final FestivalSubject festivalSubject;

    @Autowired
    public FestivalsSseController(FestivalSubject festivalSubject) {
        this.festivalSubject = festivalSubject;
    }

    @GetMapping("/festivals-sse")
    public ResponseBodyEmitter getFestivalsSse() {
        final SseEmitter emitter = new SseEmitter(0L);
        SseObserver observer = new SseObserver(emitter);
        festivalSubject.attach(observer);
        emitter.onCompletion(() -> festivalSubject.detach(observer));
        emitter.onTimeout(() -> festivalSubject.detach(observer));
        return emitter;
    }
}