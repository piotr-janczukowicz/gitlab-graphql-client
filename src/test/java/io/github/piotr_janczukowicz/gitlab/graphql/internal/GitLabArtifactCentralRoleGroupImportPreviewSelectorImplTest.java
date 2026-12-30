package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleGroupImportPreviewRowSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRoleGroupImportPreviewSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"assignmentCount\":1" + "," + "\"limitExceeded\":true" + "," + "\"maxAssignments\":1" + ","
                    + "\"message\":\"x\"" + "," + "\"rows\":[{\"accessLevel\": \"NO_ACCESS\"}]" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactCentralRoleGroupImportPreviewSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignmentCount());
        values.add(selector.limitExceeded());
        values.add(selector.maxAssignments());
        values.add(selector.message());
        values.add(selector.rows(GitLabArtifactCentralRoleGroupImportPreviewRowSelector::accessLevel));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralRoleGroupImportPreviewSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralRoleGroupImportPreviewSelectorImpl::new,
                GitLabArtifactCentralRoleGroupImportPreviewSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, true, 1, "x", List.of(GitLabAccessLevelEnum.NO_ACCESS));
    }
}
