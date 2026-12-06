package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVerificationLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSkillEffectiveVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSkillLatestVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabAiCatalogSkillSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"authorName\":\"x\"" + "," + "\"blobSha\":\"x\"" + ","
            + "\"commitSha\":\"x\"" + "," + "\"configurationForGroup\":{\"consumerKind\": \"DIRECT\"}" + ","
            + "\"configurationForProject\":{\"consumerKind\": \"DIRECT\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHtml\":\"x\"" + "," + "\"directory\":\"x\"" + ","
            + "\"effectiveVersion\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"foundational\":true" + ","
            + "\"foundationalFlowReference\":\"x\"" + "," + "\"gitRef\":\"x\"" + ","
            + "\"hasDirectProjectConfigurationsInGroup\":true" + "," + "\"id\":\"x\"" + ","
            + "\"isEnabledInManagedByProject\":true" + "," + "\"itemType\":\"AGENT\"" + ","
            + "\"last30DayUsageCount\":1" + "," + "\"latestVersion\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"name\":\"x\"" + "," + "\"path\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"public\":true" + "," + "\"softDeleted\":true" + "," + "\"softDeletedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"starCount\":1" + "," + "\"starred\":true" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"userPermissions\":{\"adminAiCatalogItem\": true}" + "," + "\"verificationLevel\":\"GITLAB_MAINTAINED\""
            + ","
            + "\"versions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"visibility\":\"PRIVATE\"" + "," + "\"webPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogSkillSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.authorName());
        values.add(selector.blobSha());
        values.add(selector.commitSha());
        values.add(selector.configurationForGroup("x", GitLabAiCatalogItemConsumerSelector::consumerKind));
        values.add(selector.configurationForProject("x", GitLabAiCatalogItemConsumerSelector::consumerKind));
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.directory());
        values.add(selector.effectiveVersion(
                GitLabAiCatalogSkillEffectiveVersionFilterBuilder.builder()
                        .projectId("x")
                        .groupId("x")
                        .build(),
                GitLabAiCatalogItemVersionSelector::createdAt));
        values.add(selector.foundational());
        values.add(selector.foundationalFlowReference());
        values.add(selector.gitRef());
        values.add(selector.hasDirectProjectConfigurationsInGroup("x"));
        values.add(selector.id());
        values.add(selector.isEnabledInManagedByProject());
        values.add(selector.itemType());
        values.add(selector.last30DayUsageCount());
        values.add(selector.latestVersion(
                GitLabAiCatalogSkillLatestVersionFilterBuilder.builder()
                        .released(true)
                        .build(),
                GitLabAiCatalogItemVersionSelector::createdAt));
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.isPublic());
        values.add(selector.softDeleted());
        values.add(selector.softDeletedAt());
        values.add(selector.starCount());
        values.add(selector.starred());
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabAiCatalogItemPermissionsSelector::adminAiCatalogItem));
        values.add(selector.verificationLevel());
        values.add(selector.versions(Paging.first(1), GitLabAiCatalogItemVersionSelector::createdAt));
        values.add(selector.visibility());
        values.add(selector.webPath());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabAiCatalogSkillSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.effectiveVersion(GitLabAiCatalogItemVersionSelector::createdAt));
        values.add(selector.latestVersion(GitLabAiCatalogItemVersionSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogSkillSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogSkillSelectorImpl::new,
                GitLabAiCatalogSkillSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        GitLabAiCatalogItemConsumerKind.DIRECT,
                        GitLabAiCatalogItemConsumerKind.DIRECT,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        "x",
                        true,
                        "x",
                        true,
                        GitLabAiCatalogItemType.AGENT,
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        1.5,
                        true,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        GitLabAiCatalogItemVerificationLevel.GITLAB_MAINTAINED,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitLabAiCatalogItemVisibility.PRIVATE,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAiCatalogSkillSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogSkillSelectorImpl::new,
                GitLabAiCatalogSkillSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z), Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
