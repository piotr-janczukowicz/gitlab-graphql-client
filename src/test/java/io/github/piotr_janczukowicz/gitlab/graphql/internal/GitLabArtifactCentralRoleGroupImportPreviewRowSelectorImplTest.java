package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleGroupImportSkipReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRoleGroupImportPreviewRowSelectorImplTest {

    private static final String RESPONSE = "{" + "\"accessLevel\":\"NO_ACCESS\"" + ","
            + "\"existingRole\":\"ARTIFACT_VIEWER\"" + "," + "\"proposedRole\":\"ARTIFACT_VIEWER\"" + ","
            + "\"resourceId\":\"x\"" + "," + "\"skipReason\":\"INVITE\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactCentralRoleGroupImportPreviewRowSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.accessLevel());
        values.add(selector.existingRole());
        values.add(selector.proposedRole());
        values.add(selector.resourceId());
        values.add(selector.skipReason());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralRoleGroupImportPreviewRowSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralRoleGroupImportPreviewRowSelectorImpl::new,
                GitLabArtifactCentralRoleGroupImportPreviewRowSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAccessLevelEnum.NO_ACCESS,
                        GitLabArtifactCentralRole.ARTIFACT_VIEWER,
                        GitLabArtifactCentralRole.ARTIFACT_VIEWER,
                        "x",
                        GitLabArtifactCentralRoleGroupImportSkipReason.INVITE,
                        true);
    }
}
