package com.example.hn_cntt1_quangduymanh.controller;

import com.example.hn_cntt1_quangduymanh.model.Artword;
import com.example.hn_cntt1_quangduymanh.service.ArtwordService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/gadgets")
public class ArtwordController {

    private final ArtwordService gadgetService;

    public ArtwordController(ArtwordService gadgetService) {
        this.gadgetService = gadgetService;
    }

    @GetMapping({"", "/"})
    public String list(@RequestParam(value = "q", required = false) String keyword, Model model) {
        model.addAttribute("gadgets", gadgetService.search(keyword));
        model.addAttribute("searchKeyword", keyword == null ? "" : keyword.trim());
        return "gadget-list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("gadget", new Artword());
        return "gadget-form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return gadgetService.findById(id)
                .map(gadget -> {
                    model.addAttribute("gadget", gadget);
                    return "gadget-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy thiết bị cần chỉnh sửa");
                    return "redirect:/gadgets";
                });
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("gadget") Artword gadget,
                       BindingResult bindingResult,
                       RedirectAttributes redirectAttributes) {
        if (gadget.getImageFile() != null && !gadget.getImageFile().isEmpty() && !gadgetService.isAllowedImageFile(gadget.getImageFile())) {
            bindingResult.rejectValue("imageFile", "gadget.imageFile.invalid", "Chỉ chấp nhận file ảnh .jpg hoặc .png");
        }

        if (bindingResult.hasErrors()) {
            return "gadget-form";
        }

        boolean isCreate = gadget.getId() == null;
        gadgetService.save(gadget);
        redirectAttributes.addFlashAttribute("successMessage", isCreate ? "Đã thêm thiết bị mới" : "Đã cập nhật thiết bị");
        return "redirect:/gadgets";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = gadgetService.deleteById(id);
        redirectAttributes.addFlashAttribute(deleted ? "successMessage" : "errorMessage",
                deleted ? "Đã xóa thiết bị thành công" : "Không tìm thấy thiết bị để xóa");
        return "redirect:/gadgets";
    }
}

