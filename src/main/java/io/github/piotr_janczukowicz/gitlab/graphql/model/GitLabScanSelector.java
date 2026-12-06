package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;

public interface GitLabScanSelector {

    List<String> errors();

    String name();

    GitLabScanStatus status();

    List<String> warnings();
}
