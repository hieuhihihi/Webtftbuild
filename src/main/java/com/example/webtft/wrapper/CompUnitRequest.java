package com.example.webtft.wrapper;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "DTO yêu cầu thông tin tướng trong đội hình")
public class CompUnitRequest {

    @NotNull(message = "ID tướng không được để trống")
    @ApiModelProperty(value = "ID tướng", example = "1", required = true)
    private Long championId;

    @ApiModelProperty(value = "Tọa độ X trên bàn cờ (0 -> 6)", example = "3")
    private Integer positionX;

    @ApiModelProperty(value = "Tọa độ Y trên bàn cờ (0 -> 3)", example = "0")
    private Integer positionY;

    @ApiModelProperty(value = "Bậc sao (1, 2, 3)", example = "2")
    private Integer starLevel;

    @ApiModelProperty(value = "Có phải tướng chủ lực hay không", example = "true")
    private Boolean isCarry;

    @ApiModelProperty(value = "Danh sách ID trang bị (tối đa 3 món)")
    private List<Long> itemIds;
}
