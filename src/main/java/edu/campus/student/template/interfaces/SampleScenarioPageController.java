package edu.campus.student.template.interfaces;

import edu.campus.student.template.application.SampleScenarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SampleScenarioPageController {

    private final SampleScenarioService service;

    public SampleScenarioPageController(SampleScenarioService service) {
        this.service = service;
    }

    @GetMapping("/student/scenario")
    public String page(Model model) {
        model.addAttribute("scenarioName", "学生自选场景展示区");
        model.addAttribute("cards", service.exampleCards());
        model.addAttribute("tips", java.util.List.of(
                "在 docs/requirements.md 中先写清场景边界。",
                "再把核心对象与状态真正落到代码目录。",
                "最后把至少一个对象实例展示到当前页面。"
        ));
        return "student-scenario";
    }
}
