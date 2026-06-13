package ru.vlsu.kpp.DemoApp.service.Imp;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.Apply;

public interface ApplyServiceImp {
        public List<Apply> findAllByApply (String state,HttpSession session);
            public void add (Apply apply,HttpSession session);
            public List<Apply> findAll (String state,HttpSession session);
            public void deleteById(int id);
            public void Completed(int id);
}
