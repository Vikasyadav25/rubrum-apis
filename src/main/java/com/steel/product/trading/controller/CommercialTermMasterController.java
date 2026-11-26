package com.steel.product.trading.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.steel.product.trading.request.CommercialTermSearchRequest;
import com.steel.product.trading.request.DeleteRequest;
import com.steel.product.trading.service.CommercialTermMasterService;

@RestController
@CrossOrigin
@Tag(name = "Commercial Term Master", description = "Commercial term master")
public class CommercialTermMasterController {
    @Autowired
    private CommercialTermMasterService service;

    @PostMapping("/commercial-term/list")
    public ResponseEntity<Object> list(@RequestBody CommercialTermSearchRequest request) {
        return ResponseEntity.ok(service.list(request));
    }

    // Options (payment type, tax type, weight restriction, other condition) are maintained in the
    // database only; the save / update endpoints were removed so no screen can add new ones.

    @PostMapping("/commercial-term/delete")
    public ResponseEntity<Object> delete(@RequestBody DeleteRequest request) {
        return service.delete(request);
    }
}
