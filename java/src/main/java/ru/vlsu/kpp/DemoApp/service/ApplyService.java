package ru.vlsu.kpp.DemoApp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import ru.vlsu.kpp.DemoApp.model.Apply;
import ru.vlsu.kpp.DemoApp.model.Commodity;
import ru.vlsu.kpp.DemoApp.repository.ApplyRepository;
import ru.vlsu.kpp.DemoApp.repository.CommodityRepository;
import ru.vlsu.kpp.DemoApp.service.Imp.ApplyServiceImp;
@Service
public class ApplyService implements ApplyServiceImp{
     @Autowired
    private ApplyRepository applyRepository;
     @Autowired
    private CommodityRepository commodityRepository;

    public List<Apply> findAllByApply (String state,HttpSession session){
        Object loginObj = session.getAttribute("loginUserId");
        int merchantsId = 0; 
        if (loginObj instanceof Integer) { 
            merchantsId = (Integer) loginObj;
            if (state.equals("All")) {
                return applyRepository.findApplyAll(merchantsId);
            }
       else{ 
              return applyRepository.findAllByApply(state,merchantsId);
       }
        }
        else{
            return new ArrayList<Apply>();
        }
    }

        public List<Apply> findAll (String state,HttpSession session){
        Object loginObj = session.getAttribute("adminId");
        int id = 0; 
        if (loginObj instanceof Integer) { 
            id = (Integer) loginObj;
            if (state.equals("All")) {
                return applyRepository.findApplyAll2();
            }
       else{ 
              return applyRepository.findAllByApply2(state);
       }
        }
        else{
            return new ArrayList<Apply>();
        }
    }

    public void add (Apply apply,HttpSession session){
        Object loginObj = session.getAttribute("loginUserId");
        int merchantsId = 0; 
        if (loginObj instanceof Integer) { 
            merchantsId = (Integer) loginObj;
            if (apply.getId()==0) {
                applyRepository.create(apply, merchantsId);
            }
            else{
                if (applyRepository.findByCommodity(apply.getId())!=null) {
                applyRepository.deleteByC_id(apply.getId());    
                }
                applyRepository.update(apply, merchantsId);
            }
        }
    }
     public void reject(int id){
                  applyRepository.reject(id);
            }
             public void pass(int id){
                  Apply apply = applyRepository.findById(id);
                  if (apply == null) return;
                  int merchantsId = applyRepository.findMerchants(id);

                  if ("add".equals(apply.getType())) {
                      // 新增商品
                      Commodity c = new Commodity();
                      c.setName(apply.getName());
                      c.setPrice(apply.getPrice());
                      c.setImge_url(apply.getImage_url());
                      commodityRepository.create(c, merchantsId);
                  } else if ("update".equals(apply.getType()) && applyRepository.findCommodity(id) != null) {
                      // 修改商品
                      int commodityId = applyRepository.findCommodity(id);
                      Commodity c = commodityRepository.findById(commodityId);
                      if (c != null) {
                          c.setName(apply.getName());
                          c.setPrice(apply.getPrice());
                          c.setImge_url(apply.getImage_url());
                          commodityRepository.update(c);
                      }
                  }
                  applyRepository.pass(id);
            }
            public void deleteById(int id){
                  applyRepository.deleteById(id);
            }
            public void Completed(int id){
                  applyRepository.Completed(id);
            }

}
