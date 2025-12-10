package com.space.Repository;

import com.space.Entity.Product;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ProductRepository {

    private final Map<String, Product> products = new HashMap<>();

    public ProductRepository() {
        products.put("item1", new Product("item1", "숏코트", 62800, "여성 카라넥 클래식 숏코트", "item1.png"));
        products.put("item2", new Product("item2", "무스탕 조끼", 54000, "밍크 퍼 베스트 포켓 무스탕 조끼", "item2.png"));
        products.put("item3", new Product("item3", "후드 집업", 125000, "여자 겨울 양털 리버시블 양털 후드 집업", "item3.png"));
        products.put("item4", new Product("item4", "트위드 원피스", 61500, "트위드 플레어 하객룩 미니 드레스", "item4.png"));
    }

    public Product getProduct(String id) {
        return products.get(id); //상품 ID로 Product 객체를 가져옴
    }
}
