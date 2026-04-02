package edu.campus.student.template.application;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SampleScenarioService {

    public List<Map<String, String>> exampleCards() {
        return List.of(
                Map.of("title", "示例对象", "desc", "请替换为你的小组自选场景结果"),
                Map.of("title", "示例状态", "desc", "若你的场景有流程，请展示状态集合与转换规则")
        );
    }
}
