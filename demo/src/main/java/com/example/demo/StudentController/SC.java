package com.example.demo.StudentController;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping ("/Student")
public class SC {
  @GetMapping("/details")
  public String getMethodName() {
      return "Name:Sana, RollNo:3084, Department: AI&Ds";
  }

  @GetMapping("/name")
  public String getMethodName1() {
      return "Sana Khanam";
  }

  @GetMapping("/department")
  public String getMethodName2() {
      return "AI&DS";
  }

  @GetMapping("/")
  public String getMethodName3() {
      return "Sana, 3084, AI&Ds";
  }
    
}
