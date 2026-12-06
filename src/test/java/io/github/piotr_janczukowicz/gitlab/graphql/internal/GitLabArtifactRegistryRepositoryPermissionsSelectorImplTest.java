package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryRepositoryPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createArtifact\":true" + "," + "\"createRepositoryUpstream\":true"
            + "," + "\"createRoleAssignment\":true" + "," + "\"deleteArtifact\":true" + ","
            + "\"deleteRepository\":true" + "," + "\"deleteRepositoryUpstream\":true" + ","
            + "\"deleteRoleAssignment\":true" + "," + "\"readArtifact\":true" + "," + "\"readRepository\":true" + ","
            + "\"readRoleAssignment\":true" + "," + "\"updateRepository\":true" + ","
            + "\"updateRepositoryUpstream\":true" + "," + "\"updateRoleAssignment\":true" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactRegistryRepositoryPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createArtifact());
        values.add(selector.createRepositoryUpstream());
        values.add(selector.createRoleAssignment());
        values.add(selector.deleteArtifact());
        values.add(selector.deleteRepository());
        values.add(selector.deleteRepositoryUpstream());
        values.add(selector.deleteRoleAssignment());
        values.add(selector.readArtifact());
        values.add(selector.readRepository());
        values.add(selector.readRoleAssignment());
        values.add(selector.updateRepository());
        values.add(selector.updateRepositoryUpstream());
        values.add(selector.updateRoleAssignment());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryRepositoryPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryRepositoryPermissionsSelectorImpl::new,
                GitLabArtifactRegistryRepositoryPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, true, true, true, true, true, true, true, true, true, true, true, true);
    }
}
