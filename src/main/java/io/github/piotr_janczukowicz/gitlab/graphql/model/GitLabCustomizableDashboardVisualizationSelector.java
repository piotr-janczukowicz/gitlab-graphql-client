package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;

public interface GitLabCustomizableDashboardVisualizationSelector {

    GitLabJson data();

    List<String> errors();

    GitLabJson options();

    String slug();

    String type();
}
