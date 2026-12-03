
package SRM.toDo_List.controller;

import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import SRM.toDo_List.model.TaskModel;
import SRM.toDo_List.service.toDo_List_Service;

@Controller
public class toDo_List_Controller {

    @Autowired
    private toDo_List_Service service;
    
    @GetMapping("/mainpage")
    public String mainpage() {
        return "mainpage";
    }

    
    @GetMapping("/addtask")
    public String addtask() {
        return "addtask";
    }

  
    @PostMapping("/addtask")
    public String addtask(TaskModel task) throws SQLException {

        int result = service.addtask(task);

        if (result > 0) {
            return "redirect:/mainpage";
        }

        return "redirect:/addtask";
    }

 
    @GetMapping("/modifytask")
    public String updatetask() {
        return "updatetask";
    }
    @PostMapping("/modifytask")
    public String updatetask(TaskModel task) throws SQLException {

        int result = service.updatetask(task);

        if (result > 0) {
            return "redirect:/mainpage";
        }

        return "redirect:/modifytask";
    }

    @GetMapping("/deletetask")
    public String deletetask() {
        return "deletetask";
    }


    @PostMapping("/deletetask")
    public String deletetask(@RequestParam int task_id,
                             @RequestParam int user_id) throws SQLException {

        int result = service.deletetask(task_id, user_id);

        if (result > 0) {
            return "redirect:/mainpage";
        }

        return "redirect:/deletetask";
    }
}
