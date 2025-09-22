package ra.boot.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.boot.model.dto.ExamDTO;
import ra.boot.model.entity.Exam;
import ra.boot.service.ExamService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/exams")
public class ExamController {
    @Autowired
    ExamService examService;

    @GetMapping
    public String findAll(@RequestParam(name = "page",defaultValue = "0") int page,
                          @RequestParam(name = "size",defaultValue = "4") int size,
                          @RequestParam(name = "search", defaultValue = "") String search, Model model){
Pageable pageable = PageRequest.of(page,size);
        Page<Exam> examPage = examService.findAllAndSearch(pageable, search);
        List<Integer> pages = new ArrayList<>();
    for (int i = 0; i < examPage.getTotalPages(); i++) {
    pages.add(i);
    }
    model.addAttribute("page", page);
    model.addAttribute("size", size);
    model.addAttribute("search", search == null ? "" : search);
    model.addAttribute("pages", pages);
    model.addAttribute("exams", examPage.getContent());
    model.addAttribute("totalPages", examPage.getTotalPages());
        if(!model.containsAttribute("exam")){
            model.addAttribute("exam", new ExamDTO());
        }
    return "examList";
    }

    @PostMapping("/addExam")
    public String addExam(@Valid @ModelAttribute("exam") ExamDTO examDTO, BindingResult bindingResult,
                          RedirectAttributes ra){
        if (bindingResult.hasErrors()) {
            ra.addFlashAttribute("org.springframework.validation.BindingResult.exam", bindingResult);
            ra.addFlashAttribute("exam", examDTO);
            ra.addFlashAttribute("messageType", "error");
            return "redirect:/exams";
        }
        Exam exams = examService.addExam(examDTO);
        if (exams == null) {
            ra.addFlashAttribute("exam", examDTO);
            ra.addFlashAttribute("message", "Thêm Bài thi thất bại");
            ra.addFlashAttribute("messageType", "error");
            return "redirect:/exams";
        }else{
            ra.addFlashAttribute("message", "Thêm bài thi thành công");
            ra.addFlashAttribute("messageType", "success");
        }
        return "redirect:/exams";
    }
}
