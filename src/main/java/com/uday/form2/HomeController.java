package com.uday.form2;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    private List<Student> students = new ArrayList<>();

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String home(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("students", students);
        return "home";
    }

    // @RequestMapping(value = "/", method = RequestMethod.POST)
    // public String submitForm(@ModelAttribute("student") Student student, Model
    // model) {
    // students.add(student);
    // model.addAttribute("student", new Student());
    // model.addAttribute("students", students);
    // return "home";
    // }

    @RequestMapping(value = "/", method = RequestMethod.POST)
    public ModelAndView submitForm(@ModelAttribute("student") Student student) {
        students.add(student);
        ModelAndView modelAndView = new ModelAndView("home");
        modelAndView.addObject("student", new Student());
        modelAndView.addObject("students", students);
        return modelAndView;
    }
}
