package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabPagesMarkOnboardingCompletePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    boolean onboardingComplete();
}
