package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSecurityFindingExternalIssueLinkCreatePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> @Nullable R externalIssueLink(
            Function<GitLabVulnerabilityExternalIssueLinkSelector, R> selection);
}
