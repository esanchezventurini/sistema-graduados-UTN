package org.sistema.graduados.graduados_backend.controller;

import jakarta.validation.Valid;
import org.sistema.graduados.graduados_backend.dto.linkedIn.LinkedInLoginDTO;
import org.sistema.graduados.graduados_backend.dto.linkedIn.UserLinkedInResponseDTO;
import org.sistema.graduados.graduados_backend.service.interfaces.UserLinkedInService;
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
    private final UserLinkedInService userLinkedInService;

    @Autowired
    public UserLinkedInController(UserLinkedInService userLinkedInService) {
        this.userLinkedInService = userLinkedInService;
    }

    @RequestMapping(
            method = RequestMethod.POST,
            consumes = APPLICATION_JSON_VALUE,
            produces = APPLICATION_JSON_VALUE
    )
    ResponseEntity<UserLinkedInResponseDTO> addLinkedInUser(@RequestBody @Valid LinkedInLoginDTO linkedInLoginDTO) {
        var userProfile = userLinkedInService.getLinkedInUser(linkedInLoginDTO.getCode());
        if(userProfile == null) {
            return ResponseEntity.internalServerError().build();
        }

        return ResponseEntity.ok(userProfile);
    }
}
