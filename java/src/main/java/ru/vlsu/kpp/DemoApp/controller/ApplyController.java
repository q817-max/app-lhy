package ru.vlsu.kpp.DemoApp.controller;
import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.service.*;
import ru.vlsu.kpp.DemoApp.model.*;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/apply")
@CrossOrigin(origins = "http://localhost:3000")
public class ApplyController {
    @Autowired
    private ApplyService applyService;

    @GetMapping("/findAllByApply")
    public List<Apply> findAllByApply (@RequestParam String state,HttpSession session){
        return  (List<Apply>)applyService.findAllByApply(state,session);
    }

    @GetMapping("/findAll")
    public List<Apply> findAll(@RequestParam String state,HttpSession session){
        return  (List<Apply>)applyService.findAll(state,session);
    }

    @PostMapping("/add")
    public void add (@RequestBody Apply apply,HttpSession session){
        applyService.add(apply, session);
    }

    @GetMapping("/delete")
    public void deleteById(@RequestParam int id){
        applyService.deleteById(id);
    }
    @GetMapping("/reject")
    public void reject(@RequestParam int id){
        applyService.reject(id);
        applyService.Completed(id);
    }

    @GetMapping("/pass")
    public void Completed(@RequestParam int id){
        applyService.pass(id);
        applyService.Completed(id);
    }
}
