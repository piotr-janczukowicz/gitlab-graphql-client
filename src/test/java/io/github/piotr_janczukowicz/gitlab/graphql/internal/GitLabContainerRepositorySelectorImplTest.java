package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryCleanupStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabContainerRepositorySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"expirationPolicyCleanupStatus\":\"UNSCHEDULED\"" + ","
            + "\"expirationPolicyStartedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"lastCleanupDeletedTagsCount\":1" + "," + "\"location\":\"x\"" + "," + "\"migrationState\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"path\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"protectionRuleExists\":true" + "," + "\"status\":\"DELETE_SCHEDULED\"" + "," + "\"tagsCount\":1" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"userPermissions\":{\"destroyContainerRepository\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabContainerRepositorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.expirationPolicyCleanupStatus());
        values.add(selector.expirationPolicyStartedAt());
        values.add(selector.id());
        values.add(selector.lastCleanupDeletedTagsCount());
        values.add(selector.location());
        values.add(selector.migrationState());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.protectionRuleExists());
        values.add(selector.status());
        values.add(selector.tagsCount());
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabContainerRepositoryPermissionsSelector::destroyContainerRepository));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerRepositorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRepositorySelectorImpl::new,
                GitLabContainerRepositorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabContainerRepositoryCleanupStatus.UNSCHEDULED,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1,
                        "x",
                        "x",
                        "x",
                        "x",
                        1.5,
                        true,
                        GitLabContainerRepositoryStatus.DELETE_SCHEDULED,
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true);
    }
}
