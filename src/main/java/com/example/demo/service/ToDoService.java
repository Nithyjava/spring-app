package com.example.demo.service;

import com.example.demo.models.ToDo;
import com.example.demo.repository.ToDoRep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ToDoService {
     @Autowired
     private ToDoRep todorep;

     public ToDo create(ToDo data){
         return todorep.save(data);
     }
     public  ToDo getToDos(int id){
         return  todorep.getReferenceById(id);
     }
}
