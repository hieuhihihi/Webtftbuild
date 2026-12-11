package com.example.webtft.rest;

import com.example.webtft.wrapper.TeamCompRequest;
import com.example.webtft.wrapper.TeamCompResponse;
import io.swagger.annotations.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = {"TeamCompRest"})
@SwaggerDefinition(tags = {@Tag(name = "TeamCompRest", description = "REST APIs for Team Comp module")})
public interface TeamCompRest {

    @GetMapping
    @ApiOperation(value = "get all Team Comps", tags = {"list"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Success|OK", response = List.class)
    })
    ResponseEntity<List<TeamCompResponse>> getAllComps(
            @ApiParam(value = "Keyword filter") @RequestParam(required = false) String keyword);

    @GetMapping("/{id}")
    @ApiOperation(value = "get Team Comp by ID", tags = {"getById"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Success|OK"),
            @ApiResponse(code = 400, message = "Not Found / Invalid ID")
    })
    ResponseEntity<TeamCompResponse> getCompById(
            @ApiParam(value = "Team Comp ID", required = true) @PathVariable Long id);

    @PostMapping
    @ApiOperation(value = "create new Team Comp", tags = {"create"})
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Created"),
            @ApiResponse(code = 400, message = "Validation Error")
    })
    ResponseEntity<TeamCompResponse> createComp(@Valid @RequestBody TeamCompRequest request);

    @PutMapping("/{id}")
    @ApiOperation(value = "update existing Team Comp", tags = {"update"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Success|OK"),
            @ApiResponse(code = 400, message = "Validation Error / Not Found")
    })
    ResponseEntity<TeamCompResponse> updateComp(
            @ApiParam(value = "Team Comp ID", required = true) @PathVariable Long id,
            @Valid @RequestBody TeamCompRequest request);

    @DeleteMapping("/{id}")
    @ApiOperation(value = "delete Team Comp by ID", tags = {"delete"})
    @ApiResponses(value = {
            @ApiResponse(code = 204, message = "No Content"),
            @ApiResponse(code = 400, message = "Not Found")
    })
    ResponseEntity<Void> deleteComp(
            @ApiParam(value = "Team Comp ID", required = true) @PathVariable Long id);

    @GetMapping("/search")
    @ApiOperation(value = "search Team Comps with pagination and sorting", tags = {"search"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Success|OK", response = List.class)
    })
    ResponseEntity<List<TeamCompResponse>> searchComps(
            @ApiParam(value = "Query filter") @RequestParam(required = false) String query,
            @ApiParam(value = "Lower limit") @RequestParam(required = false) Integer lowerLimit,
            @ApiParam(value = "Upper limit") @RequestParam(required = false) Integer upperLimit,
            @ApiParam(value = "Order by field") @RequestParam(required = false) String orderBy,
            @ApiParam(value = "Order type (ASC/DESC)") @RequestParam(required = false) String orderType);

    @GetMapping("/count")
    @ApiOperation(value = "get Team Comp count", tags = {"count"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Success|OK")
    })
    ResponseEntity<Integer> getCompCount(
            @ApiParam(value = "Query filter") @RequestParam(required = false) String query);
}
