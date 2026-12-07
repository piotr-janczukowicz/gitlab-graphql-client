package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryAssignedRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRoleAssignmentPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryRoleAssignmentSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"assignedRole\":{\"key\": \"x\"}" + "," + "\"assignee\":{\"active\": true}" + ","
                    + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"grantedBy\":{\"active\": true}" + ","
                    + "\"inheritedRole\":\"ARTIFACT_VIEWER\"" + "," + "\"resourceId\":\"x\"" + ","
                    + "\"role\":\"ARTIFACT_VIEWER\"" + "," + "\"userPermissions\":{\"leave\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryRoleAssignmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignedRole(GitLabArtifactRegistryAssignedRoleSelector::key));
        values.add(selector.assignee(GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.grantedBy(GitLabUserCoreSelector::active));
        values.add(selector.inheritedRole());
        values.add(selector.resourceId());
        values.add(selector.role());
        values.add(selector.userPermissions(GitLabArtifactRegistryRoleAssignmentPermissionsSelector::leave));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryRoleAssignmentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryRoleAssignmentSelectorImpl::new,
                GitLabArtifactRegistryRoleAssignmentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        GitLabArtifactRegistryRole.ARTIFACT_VIEWER,
                        "x",
                        GitLabArtifactRegistryRole.ARTIFACT_VIEWER,
                        true);
    }
}
