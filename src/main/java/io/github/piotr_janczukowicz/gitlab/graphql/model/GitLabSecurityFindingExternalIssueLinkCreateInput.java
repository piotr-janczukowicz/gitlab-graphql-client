package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityFindingExternalIssueLinkCreateInput(
        @Nullable String clientMutationId,
        String uuid,
        GitLabVulnerabilityExternalIssueLinkType linkType,
        String project,
        GitLabVulnerabilityExternalIssueLinkExternalTracker externalTracker) {
    public GitLabSecurityFindingExternalIssueLinkCreateInput {
        requireNonNull(uuid, "uuid");
        requireNonNull(linkType, "linkType");
        requireNonNull(project, "project");
        requireNonNull(externalTracker, "externalTracker");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("uuid", uuid)
                .value("linkType", linkType, GitLabVulnerabilityExternalIssueLinkType::value)
                .value("project", project)
                .value("externalTracker", externalTracker, GitLabVulnerabilityExternalIssueLinkExternalTracker::value)
                .build();
    }
}
