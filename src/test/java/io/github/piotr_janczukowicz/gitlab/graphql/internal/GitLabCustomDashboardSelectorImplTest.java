package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomDashboardSelectorImplTest {

    private static final String RESPONSE = "{" + "\"config\":\"text\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"createdBy\":{\"active\": true}" + "," + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"lockVersion\":1" + "," + "\"name\":\"x\"" + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"organization\":{\"avatarUrl\": \"x\"}" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"slug\":\"x\"" + "," + "\"system\":true" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"updatedBy\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabCustomDashboardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.config());
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.lockVersion());
        values.add(selector.name());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.organization(GitLabOrganizationSelector::avatarUrl));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.slug());
        values.add(selector.system());
        values.add(selector.updatedAt());
        values.add(selector.updatedBy(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomDashboardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomDashboardSelectorImpl::new,
                GitLabCustomDashboardSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabJson.of("text"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        "x",
                        1,
                        "x",
                        "x",
                        "x",
                        1.5,
                        "x",
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true);
    }
}
