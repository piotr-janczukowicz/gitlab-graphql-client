package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserMergeRequestInteractionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMemberSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"accessLevel\":{\"humanAccess\": \"x\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdBy\":{\"active\": true}" + ","
            + "\"expiresAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"mergeRequestInteraction\":{\"approved\": true}" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"user\":{\"active\": true}" + "," + "\"userPermissions\":{\"adminAiCatalogItem\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabProjectMemberSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.accessLevel(GitLabAccessLevelSelector::humanAccess));
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.expiresAt());
        values.add(selector.id());
        values.add(selector.mergeRequestInteraction("x", GitLabUserMergeRequestInteractionSelector::approved));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.updatedAt());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userPermissions(GitLabProjectPermissionsSelector::adminAiCatalogItem));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectMemberSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabProjectMemberSelectorImpl::new, GitLabProjectMemberSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        1.5,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true);
    }
}
