package com.example.webtft.rest;

import com.example.webtft.entity.Champion;
import com.example.webtft.entity.Item;
import com.example.webtft.entity.Trait;
import io.swagger.annotations.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Api(tags = {"GameDataRest"})
@SwaggerDefinition(tags = {@Tag(name = "GameDataRest", description = "REST APIs for TFT Game Data (Champions, Items, Traits)")})
public interface GameDataRest {

    @GetMapping("/champions")
    @ApiOperation(value = "get all Champions", tags = {"champions"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Success|OK", response = List.class),
            @ApiResponse(code = 500, message = "Internal Server Error")
    })
    ResponseEntity<List<Champion>> getAllChampions();

    @GetMapping("/items")
    @ApiOperation(value = "get all Items", tags = {"items"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Success|OK", response = List.class),
            @ApiResponse(code = 500, message = "Internal Server Error")
    })
    ResponseEntity<List<Item>> getAllItems();

    @GetMapping("/traits")
    @ApiOperation(value = "get all Traits", tags = {"traits"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Success|OK", response = List.class),
            @ApiResponse(code = 500, message = "Internal Server Error")
    })
    ResponseEntity<List<Trait>> getAllTraits();
}
