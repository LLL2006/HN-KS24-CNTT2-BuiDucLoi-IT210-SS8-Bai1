package com.re.ss8bai1;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {
    @NotBlank(message = "Tên người nhận ko đc thiếu")
    private String receiverName;

    @NotBlank(message = "Địa chỉ ko đc thiếu")
    private String detailedAdress;
}
