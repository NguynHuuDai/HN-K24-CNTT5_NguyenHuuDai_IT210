package re.session10_it210.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import re.session10_it210.Model.TaskItem;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    @GetMapping("/add");

    public List<TaskItem> taskItem = new ArrayList<>();

    public String addTask(Model model) {
        model.addAttribute("task", new TaskItem());
        return "task_form";
    }





}
