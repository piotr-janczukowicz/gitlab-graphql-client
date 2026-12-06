package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabUserDuoStatusSelector {

    boolean disabled();

    @Nullable String disabledReason();

    List<GitLabAiFlowTriggerEventType> flowTriggerEvents();
}
