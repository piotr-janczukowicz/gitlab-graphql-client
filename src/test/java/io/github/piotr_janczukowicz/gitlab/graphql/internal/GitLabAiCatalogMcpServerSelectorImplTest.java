package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerAuthType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerBlockStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerBlockStatusFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerTransport;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogMcpServerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"authType\":\"OAUTH\"" + "," + "\"blockStatus\":\"ACTIVE\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"currentUserConnected\":true" + ","
            + "\"description\":\"x\"" + "," + "\"homepageUrl\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"oauthClientId\":\"x\"" + "," + "\"organization\":{\"avatarUrl\": \"x\"}" + ","
            + "\"transport\":\"HTTP\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogMcpServerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.authType());
        values.add(selector.blockStatus(GitLabAiCatalogMcpServerBlockStatusFilterBuilder.builder()
                .groupFullPath("x")
                .projectFullPath("x")
                .build()));
        values.add(selector.createdAt());
        values.add(selector.currentUserConnected());
        values.add(selector.description());
        values.add(selector.homepageUrl());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.oauthClientId());
        values.add(selector.organization(GitLabOrganizationSelector::avatarUrl));
        values.add(selector.transport());
        values.add(selector.updatedAt());
        values.add(selector.url());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabAiCatalogMcpServerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blockStatus());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogMcpServerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogMcpServerSelectorImpl::new,
                GitLabAiCatalogMcpServerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAiCatalogMcpServerAuthType.OAUTH,
                        GitLabAiCatalogMcpServerBlockStatus.ACTIVE,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        GitLabAiCatalogMcpServerTransport.HTTP,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAiCatalogMcpServerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogMcpServerSelectorImpl::new,
                GitLabAiCatalogMcpServerSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(GitLabAiCatalogMcpServerBlockStatus.ACTIVE);
    }
}
