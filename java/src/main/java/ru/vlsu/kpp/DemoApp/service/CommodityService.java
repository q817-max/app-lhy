package ru.vlsu.kpp.DemoApp.service;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import ru.vlsu.kpp.DemoApp.service.Imp.*;
import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.*;
import ru.vlsu.kpp.DemoApp.repository.*;

@Service
public class CommodityService implements CommodityServiceImp{
    @Autowired
    private CommodityRepository commodityRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private ApplyRepository applyRepository;

    private static final String UPLOAD_DIR = "data/img";

    public List<Commodity> findAll (){
        return  (List<Commodity>)commodityRepository.findAll();
    }
  
    public List<Commodity> findByM(HttpSession session){
        List<Commodity> merchants=new ArrayList<Commodity>();
        Object loginObj = session.getAttribute("loginUserId");
        int merchantsId = 0; 
        if (loginObj instanceof Integer) { 
            merchantsId = (Integer) loginObj;
            merchants=commodityRepository.findByM(merchantsId);
        return merchants;
        }
    else {
        return merchants;
    }
    }

    public Commodity find(int id){
        return commodityRepository.findById(id);
    }

    public String buy (HttpSession session,int commodityId,int price,int quantity){
        String str=null;
        User user = new User();
        Object loginUserIdObj = session.getAttribute("loginUserId");
        int loginUserId = 0; 
        if (loginUserIdObj instanceof Integer) { 
            loginUserId = (Integer) loginUserIdObj;
                user = userRepository.findById(loginUserId); 
                if(user.getBalance()>=price*quantity){
                    if (addressRepository.findByUser(loginUserId)!=null) {
                        int addressId=addressRepository.findByUser(loginUserId);
                        userRepository.buy(user.getId(),price*quantity);
                        orderRepository.create(commodityId,"Unfinished",quantity,user.getId(),addressId);
                        str="Purchase successful!";
                    }
                    else{
                        str="Please set the address";
                    }
                }
                else{
                    str="Insufficient balance";
                }
        }
        else{
             str="Please login";
        }
        return str;
    }

    public List<Commodity> search (String name){
        return  (List<Commodity>)commodityRepository.search(name);
    }


    public void deleteById (int id){
        dImg(id);
       commodityRepository.deleteById(id);
    }

public ResponseEntity<String> img(MultipartFile file) {
    try {
        System.out.println("开始上传图片...");
        
        // ✅ 确保目录存在
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
            System.out.println("创建目录: " + uploadPath.toAbsolutePath());
        }

        // ✅ 验证文件
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("文件为空");
        }

        // ✅ 生成唯一文件名
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename != null && originalFilename.contains(".") 
            ? originalFilename.substring(originalFilename.lastIndexOf("."))
            : "";
        String filename = UUID.randomUUID() + extension;
        
        // ✅ 保存文件
        Path filePath = uploadPath.resolve(filename);
        Files.write(filePath, file.getBytes());
        
        System.out.println("图片保存成功: " + filePath.toAbsolutePath());
        
        // ✅ 返回相对路径（供前端访问）
        return ResponseEntity.ok(filename);
        
    } catch (FileAlreadyExistsException e) {
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.CONFLICT).body("文件已存在");
    } catch (IOException e) {
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body("上传失败: " + e.getMessage());
    }
}


    public void save (Commodity commodity,HttpSession session){
       commodityRepository.create(commodity,applyRepository.findMerchants(commodity.getId()));
    }
  public void dImg(int id) {
    try {
        // ✅ 如果 Repository 返回的是 Commodity（不是 Optional）
        Commodity commodity = commodityRepository.findById(id);
        
        // 手动检查 null
        if (commodity == null) {
            System.out.println("❌ 商品不存在: ID = " + id);
            return;
        }
        
        String imageUrl = commodity.getImage_url();
        
        if (imageUrl == null || imageUrl.isEmpty()) {
            System.out.println("⚠️ 商品没有关联图片");
            return;
        }
        
        // 删除文件
        String filename = imageUrl.startsWith("/img/") 
            ? imageUrl.substring(5) 
            : imageUrl;
        
        Path imagePath = Paths.get(UPLOAD_DIR, filename);
        Files.deleteIfExists(imagePath);
        System.out.println("✅ 图片删除成功");
        
    } catch (IOException e) {
        e.printStackTrace();
    }
}


    public void update (Commodity commodity){
        commodity.setId(applyRepository.findCommodity(commodity.getId()));
       commodityRepository.update(commodity);
    }


    public String findIdentity (HttpSession session){
        String identity=(String)session.getAttribute("identity");
        if (identity==null) {
            session.setAttribute("identity", "user");
                identity="user";
        }
       return identity;
    }

    public String identity (HttpSession session){
        String identity=(String)session.getAttribute("identity");
        System.out.println("identity:"+identity);
        if (identity==null) {
            session.setAttribute("identity", "merchants");
            identity="merchants";
        }
        else if ( identity.equals("merchants")) {
            session.setAttribute("identity", "user");
            identity="user";
        }
        else  {
            session.setAttribute("identity", "merchants");
            identity="merchants";
        }
       return identity;
    }
}
