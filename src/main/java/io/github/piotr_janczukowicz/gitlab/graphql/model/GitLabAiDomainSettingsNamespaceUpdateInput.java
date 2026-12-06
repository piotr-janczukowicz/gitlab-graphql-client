package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiDomainSettingsNamespaceUpdateInput(
        @Nullable String clientMutationId,
        GitLabAiDomainSettingAction action,
        GitLabAiDomainSettingType domainSettingType,
        List<String> domains,
        String namespaceId) {
    public GitLabAiDomainSettingsNamespaceUpdateInput {
        requireNonNull(action, "action");
        requireNonNull(domainSettingType, "domainSettingType");
        domains = ListUtils.copyOf(domains, "domains");
        requireNonNull(namespaceId, "namespaceId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("action", action, GitLabAiDomainSettingAction::value)
                .value("domainSettingType", domainSettingType, GitLabAiDomainSettingType::value)
                .value("domains", domains)
                .value("namespaceId", namespaceId)
                .build();
    }
}
