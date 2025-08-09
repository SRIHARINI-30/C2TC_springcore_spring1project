package com.tnsif.PlacementManagement_Admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    @Autowired
    private AdminServices adminServices;

    @PostMapping
    public Admin addAdmin(@RequestBody Admin admin) {
        return adminServices.saveAdmin(admin);
    }

    @GetMapping("/{id}")
    public Admin getAdminById(@PathVariable Long id) {
        return adminServices.getAdminById(id);
    }
}
