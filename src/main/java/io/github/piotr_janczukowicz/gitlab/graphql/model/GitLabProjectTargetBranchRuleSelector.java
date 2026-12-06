package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;

public interface GitLabProjectTargetBranchRuleSelector {

    Instant createdAt();

    String id();

    String name();

    String targetBranch();
}
