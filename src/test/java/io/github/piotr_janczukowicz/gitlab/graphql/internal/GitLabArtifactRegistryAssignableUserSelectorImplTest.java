package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryAssignableUserSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"inheritedRole\":\"ARTIFACT_VIEWER\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryAssignableUserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.inheritedRole());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryAssignableUserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryAssignableUserSelectorImpl::new,
                GitLabArtifactRegistryAssignableUserSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabArtifactRegistryRole.ARTIFACT_VIEWER, true);
    }
}
