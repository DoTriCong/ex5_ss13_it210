package com.restaurant.ex5.controller;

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
import com.restaurant.ex5.dto.PrescriptionForm;
import com.restaurant.ex5.service.PrescriptionService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String patientCode, Model model) {
        model.addAttribute("prescriptions", prescriptionService.findAll(patientCode));
        model.addAttribute("patientCode", patientCode == null ? "" : patientCode);
        return "prescriptions/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        populateFormModel(model, prescriptionService.buildCreateForm(), false);
        return "prescriptions/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("form") PrescriptionForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        return handleSave(form, bindingResult, model, redirectAttributes, false);
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        populateFormModel(model, prescriptionService.buildEditForm(id), true);
        return "prescriptions/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
            @Valid @ModelAttribute("form") PrescriptionForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        form.setId(id);
        return handleSave(form, bindingResult, model, redirectAttributes, true);
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        prescriptionService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Da xoa don thuoc thanh cong");
        return "redirect:/prescriptions";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("prescription", prescriptionService.getById(id));
        return "prescriptions/detail";
    }

    private String handleSave(PrescriptionForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes,
            boolean editMode) {
        if (bindingResult.hasErrors()) {
            populateFormModel(model, form, editMode);
            return "prescriptions/form";
        }

        try {
            prescriptionService.save(form);
            redirectAttributes.addFlashAttribute("successMessage",
                    editMode ? "Cap nhat don thuoc thanh cong" : "Them don thuoc moi thanh cong");
            return "redirect:/prescriptions";
        } catch (IllegalArgumentException exception) {
            if ("Ma don thuoc da ton tai".equals(exception.getMessage())) {
                bindingResult.rejectValue("prescriptionCode", "error.form", exception.getMessage());
            } else {
                bindingResult.reject("error.form", exception.getMessage());
            }
            populateFormModel(model, form, editMode);
            return "prescriptions/form";
        }
    }

    private void populateFormModel(Model model, PrescriptionForm form, boolean editMode) {
        model.addAttribute("form", form);
        model.addAttribute("patients", prescriptionService.getPatients());
        model.addAttribute("medicines", prescriptionService.getMedicines());
        model.addAttribute("editMode", editMode);
    }
}
