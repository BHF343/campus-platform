package edu.campus.shared.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Controller
public class HomePageController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("moduleCards", List.of(
                Map.of("name", "announcement", "goal", "教师完整示范域：对象+可见性+展示页", "status", "已实现"),
                Map.of("name", "request", "goal", "学生继续完成申请提交/评审建模与流程骨架", "status", "流程版骨架已提供"),
                Map.of("name", "student/scenario", "goal", "在申请域基础上扩展一个校园事项场景", "status", "待小组实现")
        ));
        return "index";
    }

    @GetMapping("/demo/model")
    public String modelOverview() {
        return "model-overview";
    }
}
