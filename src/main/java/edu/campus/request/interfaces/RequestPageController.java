package edu.campus.request.interfaces;

import edu.campus.request.application.RequestFlowService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class RequestPageController {

    private final RequestFlowService flowService;

    public RequestPageController(RequestFlowService flowService) {
        this.flowService = flowService;
    }

    @GetMapping("/demo/request")
    public String demo(Model model) {
        model.addAttribute("requests", flowService.findAll());
        model.addAttribute("studentTodo", List.of(
                "沿用当前状态机，补全你们小组场景中的申请对象字段与处理记录。",
                "将 submit / startProcessing / returnForMoreInfo / resubmit / approve 等动作替换为更贴近本组业务语义的方法名或封装方式。",
                "在 docs/architecture.md 中说明哪些转换合法、哪些转换必须由领域层拦截。"
        ));
        return "request-demo";
    }

    @PostMapping("/demo/request/{id}/submit")
    public String submit(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            flowService.submit(id);
            redirectAttributes.addFlashAttribute("message", "已执行提交动作：DRAFT -> SUBMITTED");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("message", ex.getMessage());
        }
        return "redirect:/demo/request";
    }

    @PostMapping("/demo/request/{id}/start-processing")
    public String startProcessing(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            flowService.startProcessing(id);
            redirectAttributes.addFlashAttribute("message", "已执行开始处理动作：SUBMITTED -> PROCESSING");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("message", ex.getMessage());
        }
        return "redirect:/demo/request";
    }

    @PostMapping("/demo/request/{id}/return")
    public String returnForMoreInfo(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            flowService.returnForMoreInfo(id);
            redirectAttributes.addFlashAttribute("message", "已执行退回补充动作：PROCESSING -> RETURNED");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("message", ex.getMessage());
        }
        return "redirect:/demo/request";
    }

    @PostMapping("/demo/request/{id}/resubmit")
    public String resubmit(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            flowService.resubmit(id);
            redirectAttributes.addFlashAttribute("message", "已执行再次提交动作：RETURNED -> SUBMITTED");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("message", ex.getMessage());
        }
        return "redirect:/demo/request";
    }

    @PostMapping("/demo/request/{id}/approve")
    public String approve(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            flowService.approve(id);
            redirectAttributes.addFlashAttribute("message", "已执行通过动作：PROCESSING -> APPROVED");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("message", ex.getMessage());
        }
        return "redirect:/demo/request";
    }
}
