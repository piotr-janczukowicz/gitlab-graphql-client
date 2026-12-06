package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;

public interface GitLabUserGroupCalloutSelector {

    Instant dismissedAt();

    GitLabUserGroupCalloutFeatureName featureName();

    String groupId();
}
