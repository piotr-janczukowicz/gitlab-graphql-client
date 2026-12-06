package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;

public interface GitLabRepositoryCodeownerErrorSelector {

    String code();

    List<Integer> lines();
}
