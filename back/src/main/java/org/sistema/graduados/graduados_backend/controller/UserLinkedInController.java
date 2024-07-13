package org.sistema.graduados.graduados_backend.controller;

import jakarta.validation.Valid;
import org.sistema.graduados.graduados_backend.model.UserLinkedInProfile;
import org.sistema.graduados.graduados_backend.service.UserLinkedInServiceImpl;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(
        path = "/api/linkedInUsers"
)
@CrossOrigin(origins = "http://localhost:3000")
public class UserLinkedInController {
    private final UserService userService;

    @Autowired
    public UserLinkedInController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping(
            method = RequestMethod.POST,
            consumes = APPLICATION_JSON_VALUE,
            produces = APPLICATION_JSON_VALUE
    )
    ResponseEntity<UserLinkedInProfile> addLinkedInUser(@RequestBody @Valid String code) {
        var userProfile = UserLinkedInServiceImpl.getLinkedinUser(code);
        if(userProfile == null) {
            return ResponseEntity.internalServerError().build();
        }

        return ResponseEntity.ok(userProfile);
    }
}
