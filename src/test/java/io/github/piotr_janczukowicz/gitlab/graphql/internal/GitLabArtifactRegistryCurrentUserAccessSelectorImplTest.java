package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRole;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryCurrentUserAccessSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"canReadInheritedRoles\":true" + "," + "\"inheritedRole\":\"ARTIFACT_VIEWER\"" + ","
                    + "\"remainsAdmin\":true" + "," + "\"retainsAccess\":true" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryCurrentUserAccessSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.canReadInheritedRoles());
        values.add(selector.inheritedRole());
        values.add(selector.remainsAdmin());
        values.add(selector.retainsAccess());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryCurrentUserAccessSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryCurrentUserAccessSelectorImpl::new,
                GitLabArtifactRegistryCurrentUserAccessSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, GitLabArtifactRegistryRole.ARTIFACT_VIEWER, true, true);
    }
}
