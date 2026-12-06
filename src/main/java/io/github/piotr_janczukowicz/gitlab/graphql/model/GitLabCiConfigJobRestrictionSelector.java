package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;

public interface GitLabCiConfigJobRestrictionSelector {

    List<String> refs();
}
