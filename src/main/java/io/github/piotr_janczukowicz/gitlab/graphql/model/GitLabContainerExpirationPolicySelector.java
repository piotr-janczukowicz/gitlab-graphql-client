package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabContainerExpirationPolicySelector {

    GitLabContainerExpirationPolicyCadenceEnum cadence();

    Instant createdAt();

    boolean enabled();

    @Nullable GitLabContainerExpirationPolicyKeepEnum keepN();

    @Nullable String nameRegex();

    @Nullable String nameRegexKeep();

    @Nullable Instant nextRunAt();

    @Nullable GitLabContainerExpirationPolicyOlderThanEnum olderThan();

    Instant updatedAt();
}
