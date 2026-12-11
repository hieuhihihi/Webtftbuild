package com.example.webtft.wrapper;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "DTO yêu cầu tạo/cập nhật đội hình")
public class TeamCompRequest {

    @NotBlank(message = "Tên đội hình không được để trống")
    @ApiModelProperty(value = "Tên đội hình", example = "K/DA Ahri", required = true)
    private String name;

    @ApiModelProperty(value = "Bậc sức mạnh (S, A, B, C)", example = "S")
    private String tier;

    @ApiModelProperty(value = "Lối chơi (Fast 8, Fast 9, Reroll)", example = "Fast 8")
    private String playstyle;

    @ApiModelProperty(value = "Độ khó (Easy, Medium, Hard)", example = "Medium")
    private String difficulty;

    @ApiModelProperty(value = "Hướng dẫn cách chơi")
    private String description;

    @Valid
    @ApiModelProperty(value = "Danh sách các tướng trong đội hình")
    private List<CompUnitRequest> units;
}
