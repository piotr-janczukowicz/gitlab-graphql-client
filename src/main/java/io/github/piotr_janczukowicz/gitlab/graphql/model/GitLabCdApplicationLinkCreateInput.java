package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdApplicationLinkCreateInput(
        @Nullable String clientMutationId,
        String applicationId,
        String name,
        String url,
        GitLabCdApplicationLinkType linkType) {
    public GitLabCdApplicationLinkCreateInput {
        requireNonNull(applicationId, "applicationId");
        requireNonNull(name, "name");
        requireNonNull(url, "url");
        requireNonNull(linkType, "linkType");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("applicationId", applicationId)
                .value("name", name)
                .value("url", url)
                .value("linkType", linkType, GitLabCdApplicationLinkType::value)
                .build();
    }
}
