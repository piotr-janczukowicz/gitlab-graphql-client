package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryCleanupStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryDetailsTagsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagSort;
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
class GitLabContainerRepositoryDetailsSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"expirationPolicyCleanupStatus\":\"UNSCHEDULED\"" + ","
            + "\"expirationPolicyStartedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"lastCleanupDeletedTagsCount\":1" + "," + "\"lastPublishedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"location\":\"x\"" + "," + "\"manifest\":\"x\"" + "," + "\"migrationState\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"path\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"protectionRuleExists\":true" + "," + "\"size\":1.5" + "," + "\"status\":\"DELETE_SCHEDULED\"" + ","
            + "\"tagDetails\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"tags\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"tagsCount\":1" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"userPermissions\":{\"destroyContainerRepository\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabContainerRepositoryDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.expirationPolicyCleanupStatus());
        values.add(selector.expirationPolicyStartedAt());
        values.add(selector.id());
        values.add(selector.lastCleanupDeletedTagsCount());
        values.add(selector.lastPublishedAt());
        values.add(selector.location());
        values.add(selector.manifest("x"));
        values.add(selector.migrationState());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.protectionRuleExists());
        values.add(selector.size());
        values.add(selector.status());
        values.add(selector.tagDetails("x", GitLabContainerRepositoryTagDetailsSelector::createdAt));
        values.add(selector.tags(
                Paging.first(1),
                GitLabContainerRepositoryDetailsTagsFilterBuilder.builder()
                        .sort(GitLabContainerRepositoryTagSort.NAME_ASC)
                        .name("x")
                        .referrers(true)
                        .referrerType("x")
                        .build(),
                GitLabContainerRepositoryTagSelector::createdAt));
        values.add(selector.tagsCount());
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabContainerRepositoryPermissionsSelector::destroyContainerRepository));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabContainerRepositoryDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.tags(Paging.first(1), GitLabContainerRepositoryTagSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerRepositoryDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRepositoryDetailsSelectorImpl::new,
                GitLabContainerRepositoryDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabContainerRepositoryCleanupStatus.UNSCHEDULED,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        1.5,
                        true,
                        1.5,
                        GitLabContainerRepositoryStatus.DELETE_SCHEDULED,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabContainerRepositoryDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRepositoryDetailsSelectorImpl::new,
                GitLabContainerRepositoryDetailsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
