package org.sistema.graduados.graduados_backend.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.sistema.graduados.graduados_backend.dto.linkedIn.LinkedInLoginDTO;
import org.sistema.graduados.graduados_backend.dto.linkedIn.UserLinkedInResponseDTO;
import org.sistema.graduados.graduados_backend.service.interfaces.UserLinkedInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@Slf4j
@RestController
@RequestMapping(
        path = "/api/linkedInUsers"
)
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
        log.info("Request to add linkedIn user");
        var userProfile = userLinkedInService.getLinkedInUser(linkedInLoginDTO.getCode());
        log.info("LinkedIn user added successfully");
        return ResponseEntity.ok(userProfile);
    }
}
