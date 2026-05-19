package com.employee.controller;

import com.employee.common.CommonResponseBean;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/admin/test")
    @PreAuthorize("hasRole('ADMIN')")
    public CommonResponseBean adminApi() {

        return new CommonResponseBean(
                true,
                HttpStatus.OK.value(),
                null,
                "Admin API Accessed Successfully"
        );
    }

    @GetMapping("/employee/test")
    @PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')"
    )
    public CommonResponseBean employeeApi() {

        return new CommonResponseBean(
                true,
                HttpStatus.OK.value(),
                null,
                "Employee API Accessed Successfully"
        );
    }
}
