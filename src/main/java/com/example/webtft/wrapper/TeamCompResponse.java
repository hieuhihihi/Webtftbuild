package com.example.webtft.wrapper;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@ApiModel(description = "DTO phản hồi thông tin đội hình")
public class TeamCompResponse {

    @ApiModelProperty(value = "ID đội hình", example = "1")
    private Long id;

    @ApiModelProperty(value = "Tên đội hình", example = "K/DA Ahri")
    private String name;

    @ApiModelProperty(value = "Bậc sức mạnh", example = "S")
    private String tier;

    @ApiModelProperty(value = "Lối chơi", example = "Fast 8")
    private String playstyle;

    @ApiModelProperty(value = "Độ khó", example = "Medium")
    private String difficulty;

    @ApiModelProperty(value = "Hướng dẫn cách chơi")
    private String description;

    @ApiModelProperty(value = "Danh sách các tướng trong đội hình")
    private List<CompUnitResponse> units;
}
