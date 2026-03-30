package com.example.apachekafka.controller;//package com.example.apachekafka.controller;
//
//import com.example.apachekafka.service.KafkaProducer;
//import com.example.apachekafka.service.ResponseConsumer;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//
//
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//@RequestMapping("/kafka")
//public class KafkaController {
//    private final KafkaProducer producer;
//    private final ResponseConsumer responseConsumer;
//
//    public KafkaController(KafkaProducer producer, ResponseConsumer responseConsumer) {
//        this.producer = producer;
//        this.responseConsumer = responseConsumer;
//    }
//


import com.example.apachekafka.service.KafkaProducer;
import com.example.apachekafka.service.ResponseConsumer;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

////    @PostMapping("/send")
////    @ResponseBody
////    public String send(@RequestParam String message) throws InterruptedException {
////        producer.sendMessage(message);
////
////        Thread.sleep(1000);
////
////        return responseConsumer.getLatestMessage();
////    }
//
//    @PostMapping("/send")
//    public String send(@RequestParam String message) {
//        producer.sendMessage(message);
//
//        return "redirect:/index.html";
//    }
//
//    @GetMapping("/response")
//    @ResponseBody
//    public String getResponse() {
//        return responseConsumer.getLatestMessage();
//    }
//
//}

@Controller
@RequestMapping("/kafka")
public class KafkaController {

    private final KafkaProducer producer;
    private final ResponseConsumer responseConsumer;

    public KafkaController(KafkaProducer producer, ResponseConsumer responseConsumer) {
        this.producer = producer;
        this.responseConsumer = responseConsumer;
    }

    @PostMapping("/send")
    public String send(@RequestParam String message, Model model) throws InterruptedException {

        producer.sendMessage(message);

        String response = "";

        // wait max 5 sec
        for (int i = 0; i < 10; i++) {
            Thread.sleep(500);
            response = responseConsumer.getLatestMessage();
            if (response != null && !response.isEmpty()) {
                break;
            }
        }

        model.addAttribute("response", response);

        return "index";
    }
    @GetMapping("/response")
    @ResponseBody
    public String getResponse() {
        return responseConsumer.getLatestMessage();
    }
}