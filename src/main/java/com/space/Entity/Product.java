package com.space.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    private String id; //상품 번호 또는 상품 식별자
    private String name; //상품 이름
    private int price; //가격
    private String desc; //상품 설명
    private String img; //상품 이미지 파일명 또는 경로
}
