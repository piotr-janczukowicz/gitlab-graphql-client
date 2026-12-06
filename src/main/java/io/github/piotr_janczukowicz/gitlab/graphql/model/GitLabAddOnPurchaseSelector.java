package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabAddOnPurchaseSelector {

    int assignedQuantity();

    String id();

    String name();

    int purchasedQuantity();
}
