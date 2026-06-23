package com.luv2code.springboot.cruddemo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.luv2code.springboot.cruddemo.entity.Employee;
import com.luv2code.springboot.cruddemo.service.EmployeeService;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private EmployeeService theEmployeeService;

    public EmployeeController(EmployeeService theEmployeeService) {
        this.theEmployeeService = theEmployeeService;
    }



    @GetMapping("/list")
    public String listEmployees(Model theModel) {
        // Get employees from database
        List<Employee> theEmployees = theEmployeeService.findAll();

        // Add to model
        theModel.addAttribute("employees", theEmployees);

        return "employees/list-employees";
    }


    @GetMapping("/showFormForAdd")
    public String showForm(Model theModel) {
        Employee theEmployee = new Employee();
        theModel.addAttribute("employee", theEmployee);
        return "employees/employee-form";
    }


    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee theEmployee) {
        theEmployeeService.save(theEmployee);

        // to prevent duplicate submission by user refresh or something use redirect
        return "redirect:/employees/list";
    }


    @GetMapping("/showFormForUpdate")
    public String updateEmployee(@RequestParam("employeeId") int theId, Model theModel) {
        Employee theEmployee = theEmployeeService.findById(theId);
        theModel.addAttribute("employee", theEmployee);
        return "employees/employee-form";
    }


    @GetMapping("/delete") 
    public String deleteEmployee(@RequestParam("employeeId") int theId) {
        theEmployeeService.deleteById(theId);
        return "redirect:/employees/list";
    }
}
