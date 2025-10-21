package com.muratcelik.designpatterns.builder;

public class BuilderRun {
    public static void main(String[] args) {
        Product p = new Product();
        p.setId(12L);
        p.setDescription("Description");

        Product p2 = new Product.ProductBuilder()
                .id(12L)
                .description("Description")
                .build();

        System.out.println(p);
        System.out.println(p2);
    }
}
