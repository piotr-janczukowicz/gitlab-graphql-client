package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.List;

public interface GitLabSuggestedReviewersTypeSelector {

    List<String> accepted();

    Instant createdAt();

    List<String> suggested();

    Instant updatedAt();
}
