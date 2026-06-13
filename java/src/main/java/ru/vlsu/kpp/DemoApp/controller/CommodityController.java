package ru.vlsu.kpp.DemoApp.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.service.*;
import ru.vlsu.kpp.DemoApp.model.*;

@RestController
@RequestMapping("/commodity")
@CrossOrigin(origins = "http://localhost:3000")
public class CommodityController {
    @Autowired
    private CommodityService commodityService;

    @GetMapping("/findAll")
    public List<Commodity> findAll (){
        return  (List<Commodity>)commodityService.findAll();
    }

    @GetMapping("/findByM")
    public List<Commodity> findByM(HttpSession session){
        return commodityService.findByM(session);
    }

    @GetMapping("/find")
    public Commodity find(int id){
        return commodityService.find(id);
    }

    @GetMapping("/buy")
    public String buy (HttpSession session,@RequestParam int commodityId,@RequestParam int price,@RequestParam int quantity){
      return commodityService.buy(session, commodityId, price, quantity);
    }

    @GetMapping("/search")
    public List<Commodity> search (@RequestParam  String name){
        return  (List<Commodity>)commodityService.search(name);
    }


    @GetMapping("/deleteById/{id}")
    public void deleteById (@PathVariable int id){
        commodityService.deleteById(id);
    }

    @PostMapping("/img")
    public ResponseEntity<String> img(@RequestParam("file") MultipartFile file) {
       return commodityService.img(file);
    }

    @GetMapping("/dImg")
    public void dImg(@RequestParam int id) {
       commodityService.dImg(id);
    }

    @PostMapping("/create")
    public void save (@RequestBody Commodity commodity,HttpSession session){
        commodityService.save(commodity,session);
    }
 
    @PostMapping("/update")
    public void update (@RequestBody Commodity commodity){
        commodityService.update(commodity);
    }

}
