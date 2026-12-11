package com.example.webtft.wrapper;

import com.example.webtft.entity.Item;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@ApiModel(description = "DTO phản hồi thông tin tướng trong đội hình")
public class CompUnitResponse {

    @ApiModelProperty(value = "ID bản ghi unit", example = "1")
    private Long id;

    @ApiModelProperty(value = "ID tướng", example = "1")
    private Long championId;

    @ApiModelProperty(value = "Tên tướng", example = "Ahri")
    private String championName;

    @ApiModelProperty(value = "Giá tiền tướng", example = "4")
    private Integer cost;

    @ApiModelProperty(value = "Đường dẫn ảnh đại diện")
    private String avatarUrl;

    @ApiModelProperty(value = "Tọa độ X trên bàn cờ", example = "3")
    private Integer positionX;

    @ApiModelProperty(value = "Tọa độ Y trên bàn cờ", example = "0")
    private Integer positionY;

    @ApiModelProperty(value = "Bậc sao", example = "2")
    private Integer starLevel;

    @ApiModelProperty(value = "Tướng chủ lực", example = "true")
    private Boolean isCarry;

    @ApiModelProperty(value = "Danh sách trang bị")
    private List<Item> items;
}
