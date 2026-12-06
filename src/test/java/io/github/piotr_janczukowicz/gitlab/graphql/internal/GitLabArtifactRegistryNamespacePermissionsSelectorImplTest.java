package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryNamespacePermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createRepository\":true" + "," + "\"createRepositoryUpstream\":true"
            + "," + "\"createRoleAssignment\":true" + "," + "\"deleteRepository\":true" + ","
            + "\"deleteRepositoryUpstream\":true" + "," + "\"deleteRoleAssignment\":true" + ","
            + "\"readRepository\":true" + "," + "\"readRoleAssignment\":true" + "," + "\"updateRepository\":true" + ","
            + "\"updateRepositoryUpstream\":true" + "," + "\"updateRoleAssignment\":true" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactRegistryNamespacePermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createRepository());
        values.add(selector.createRepositoryUpstream());
        values.add(selector.createRoleAssignment());
        values.add(selector.deleteRepository());
        values.add(selector.deleteRepositoryUpstream());
        values.add(selector.deleteRoleAssignment());
        values.add(selector.readRepository());
        values.add(selector.readRoleAssignment());
        values.add(selector.updateRepository());
        values.add(selector.updateRepositoryUpstream());
        values.add(selector.updateRoleAssignment());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryNamespacePermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryNamespacePermissionsSelectorImpl::new,
                GitLabArtifactRegistryNamespacePermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, true, true, true, true, true, true);
    }
}
